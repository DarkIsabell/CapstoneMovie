# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in getDefaultProguardFile("proguard-android-optimize.txt").

# Fragments
-keep class * extends androidx.fragment.app.Fragment {
    public <init>();
}

# Dynamic Feature Modules & Koin Modules
-keep class com.example.favorite.** { *; }
-keep class com.example.trailer.** { *; }

# SQLCipher
-keep class net.sqlcipher.** { *; }
-keep class net.sqlcipher.database.** { *; }
-keepclassmembers class net.sqlcipher.** { *; }

# Room
-keep class * extends androidx.room.RoomDatabase
-keep class * extends androidx.room.RoomDatabase$Callback
-dontwarn androidx.room.paging.**
-keep class com.example.core.data.source.local.entity.** { *; }
-keep class com.example.core.data.source.local.room.** { *; }

# Data Models & DTOs
-keep class com.example.capstonemovie.movie.model.** { *; }
-keep class com.example.core.data.source.remote.response.** { *; }
-keep class com.example.core.domain.model.** { *; }

# ViewModels
-keep class * extends androidx.lifecycle.ViewModel { *; }
-keepclassmembers class * extends androidx.lifecycle.ViewModel {
    <init>(...);
}

# ViewBinding
-keep class com.example.capstonemovie.databinding.** { *; }
-keep class com.example.favorite.databinding.** { *; }
-keep class com.example.trailer.databinding.** { *; }

# Parcelable
-keepclassmembers class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}

# Gson & Retrofit
-keepattributes Signature, InnerClasses, EnclosingMethod, *Annotation*
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
}
-keep class com.example.core.data.source.remote.network.** { *; }

# Koin
-keep class io.insert.koin.** { *; }
