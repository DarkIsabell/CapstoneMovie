package com.example.core.utils

import java.text.SimpleDateFormat
import java.util.Locale
import kotlin.math.roundToInt

object ImageUrl {

    private const val BASE = "https://image.tmdb.org/t/p/"
    private const val SIZE_BIG = "w500"
    private const val ADULT = "D"
    private const val CHILD = "SU"

    fun poster(path: String?): String =
        BASE + SIZE_BIG + path

    fun isAdult(adult: Boolean): String = if (adult) ADULT else CHILD


}

object DateHelper {

    fun getMonth(date: String): String {
        if (date.isBlank()) return ""
        return try {
            val inputFormat = SimpleDateFormat("MMMM dd yyyy", Locale.US)
            val outputFormat = SimpleDateFormat("MMM", Locale.US)
            val parsedDate = inputFormat.parse(date)
            parsedDate?.let { outputFormat.format(it) } ?: ""
        } catch (_: Exception) {
            try {
                val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
                val outputFormat = SimpleDateFormat("MMM", Locale.US)
                val parsedDate = inputFormat.parse(date)
                parsedDate?.let { outputFormat.format(it) } ?: ""
            } catch (_: Exception) {
                ""
            }
        }
    }

    fun getFormattedDate(date: String): String {
        if (date.isBlank()) return ""

        return try {
            val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            val outputFormat = SimpleDateFormat("MMMM dd yyyy", Locale.US)

            val date = inputFormat.parse(date)
            outputFormat.format(date!!)
        } catch (_: Exception) {
            ""
        }
    }
}

object NumberHelper {

    fun roundOneDecimal(value: Double): Double {
        return (value * 10).roundToInt() / 10.0
    }

}

object YoutubeHelper {

    private const val VIDEO_URL = "https://www.youtube.com/watch?v="
    private const val THUMBNAIL_URL = "https://img.youtube.com/vi/%s/hqdefault.jpg"

    fun getVideoUrl(key: String?): String {
        return if (key.isNullOrBlank()) "" else VIDEO_URL + key
    }

    fun getThumbnailUrl(key: String?): String {
        return if (key.isNullOrBlank()) "" else THUMBNAIL_URL.format(key)
    }
}