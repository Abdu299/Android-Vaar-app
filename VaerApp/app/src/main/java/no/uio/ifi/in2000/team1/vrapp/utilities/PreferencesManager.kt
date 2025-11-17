@file:Suppress("UNCHECKED_CAST")

package no.uio.ifi.in2000.team1.vrapp.utilities

import android.content.SharedPreferences

/**
 * Manages app preferences stored in SharedPreferences.
 * This object allows for the initialization of SharedPreferences, and provides methods
 * to get or set preference values of various types (String, Int, Boolean, Float, Long),
 * and remove them from the SharedPreferences.
 */
object PreferencesManager {
    lateinit var settings: SharedPreferences
    var isInitialized: Boolean = false

    /**
     * Initializes the SharedPreferences for use throughout the app.
     * @param s The SharedPreferences instance.
     */
    fun init(s: SharedPreferences) {
        settings = s
        isInitialized = true
    }

    /**
     * Sets a value in SharedPreferences.
     * @param key The key under which the value is stored.
     * @param value The value to store.
     */
    inline fun <reified T> setValue(key: String, value: T) {
        if (isInitialized) {
            with(settings.edit()) {
                when (T::class) {
                    String::class -> putString(key, value as String)
                    Int::class -> putInt(key, value as Int)
                    Boolean::class -> putBoolean(key, value as Boolean)
                    Float::class -> putFloat(key, value as Float)
                    Long::class -> putLong(key, value as Long)
                    Set::class -> putStringSet(key, value as Set<String>)
                    else -> error("Unsupported type")
                }
                apply()
            }
        }
    }

    /**
     * Retrieves a value from SharedPreferences.
     * @param key The key associated with the value.
     * @param default The default value to return if the key doesn't exist.
     * @return The value associated with the key, or the default value if the key doesn't exist.
     */
    inline fun <reified T> getValue(key: String, default: T): T {
        if (isInitialized) {

            return when (T::class) {
                String::class -> settings.getString(key, default as String) as T
                Int::class -> settings.getInt(key, default as Int) as T
                Boolean::class -> settings.getBoolean(key, default as Boolean) as T
                Float::class -> settings.getFloat(key, default as Float) as T
                Long::class -> settings.getLong(key, default as Long) as T
                else -> error("Unsupported type")
            }
        }
        return default
    }
    /*
    fun removeSetting(key: String) {
        settings.edit().remove(key).apply()
    }
     */
}