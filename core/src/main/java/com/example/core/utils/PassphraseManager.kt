package com.example.core.utils

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import androidx.core.content.edit
import java.security.KeyStore
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

class PassphraseManager(context: Context) {

    private val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun getPassphrase(): ByteArray {
        val encryptedPassphrase = prefs.getString(KEY_ENCRYPTED_PASSPHRASE, null)
        val ivString = prefs.getString(KEY_IV, null)

        return if (encryptedPassphrase != null && ivString != null) {
            try {
                decryptPassphrase(encryptedPassphrase, ivString)
            } catch (_: Exception) {
                generateAndSavePassphrase()
            }
        } else {
            generateAndSavePassphrase()
        }
    }

    private fun generateAndSavePassphrase(): ByteArray {
        val passphrase = ByteArray(32)
        SecureRandom().nextBytes(passphrase)

        val secretKey = getOrCreateSecretKey()
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.ENCRYPT_MODE, secretKey)

        val encryptedBytes = cipher.doFinal(passphrase)
        val ivBytes = cipher.iv

        prefs.edit {
            putString(
                KEY_ENCRYPTED_PASSPHRASE,
                Base64.encodeToString(encryptedBytes, Base64.NO_WRAP)
            )
                .putString(KEY_IV, Base64.encodeToString(ivBytes, Base64.NO_WRAP))
        }

        return passphrase
    }

    private fun decryptPassphrase(encryptedPassphrase: String, ivString: String): ByteArray {
        val encryptedBytes = Base64.decode(encryptedPassphrase, Base64.NO_WRAP)
        val ivBytes = Base64.decode(ivString, Base64.NO_WRAP)

        val secretKey = getOrCreateSecretKey()
        val cipher = Cipher.getInstance(TRANSFORMATION)
        val spec = GCMParameterSpec(128, ivBytes)
        cipher.init(Cipher.DECRYPT_MODE, secretKey, spec)

        return cipher.doFinal(encryptedBytes)
    }

    private fun getOrCreateSecretKey(): SecretKey {
        val keyStore = KeyStore.getInstance(ANDROID_KEYSTORE).apply {
            load(null)
        }

        if (keyStore.containsAlias(KEY_ALIAS)) {
            val entry = keyStore.getEntry(KEY_ALIAS, null) as KeyStore.SecretKeyEntry
            return entry.secretKey
        }

        val keyGenerator = KeyGenerator.getInstance(
            KeyProperties.KEY_ALGORITHM_AES,
            ANDROID_KEYSTORE
        )

        val spec = KeyGenParameterSpec.Builder(
            KEY_ALIAS,
            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
        )
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
            .setKeySize(256)
            .build()

        keyGenerator.init(spec)
        return keyGenerator.generateKey()
    }

    companion object {
        private const val ANDROID_KEYSTORE = "AndroidKeyStore"
        private const val KEY_ALIAS = "db_passphrase_key"
        private const val TRANSFORMATION = "AES/GCM/NoPadding"
        private const val PREF_NAME = "security_db_prefs"
        private const val KEY_ENCRYPTED_PASSPHRASE = "encrypted_passphrase"
        private const val KEY_IV = "passphrase_iv"
    }
}
