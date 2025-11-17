package no.uio.ifi.in2000.team1.vrapp.utilities

import android.annotation.SuppressLint
import android.content.Context
import java.io.File

/**
 * Manages the global storage instance for the app.
 * This object holds a reference to an instance of LocalAppStorage that is used across the app,
 * ensuring that there is a single initialized manager handling all storage operations.
 */
object GlobalStorageManager {
    @SuppressLint("StaticFieldLeak")
    lateinit var manager: LocalAppStorage
    var isInitialized: Boolean = false

    /**
     * Initializes the global storage manager with an instance of LocalAppStorage.
     * @param s The LocalAppStorage instance to be used throughout the app.
     */
    fun init(s: LocalAppStorage) {
        manager = s
        isInitialized = true
    }
}

/**
 * Defines the types of storage locations available within the app.
 * CACHE - Indicates temporary storage that can be cleared periodically.
 * PERSISTENT - Indicates storage meant for longer-term data persistence.
 */
enum class StorageType {
    CACHE, PERSISTENT
}

/**
 * Manages local file storage.
 * This class provides functionality to store, fetch, append, and delete JSON and text files
 * within the designated persistent and cache directories of the app.
 * @param context The context of the app used to access files and directories.
 */
class LocalAppStorage(private val context: Context) {
    private val persistent: File = File(context.filesDir, "Assets").apply {
        if (!exists()) {
            mkdirs()
        }
    }
    private val cache: File = File(context.cacheDir, "Cache").apply {
        if (!exists()) {
            mkdirs()
        }
    }

    /**
     * Stores a JSON string into the specified file.
     * @param json The JSON string to store.
     * @param filename The name of the file.
     * @param storagetype The type of storage to use (CACHE or PERSISTENT).
     */

    fun storeJson(json: String, filename: String, storagetype: StorageType) {
        writeFile(json, filename, storagetype, "json")
    }

    /**
     * Fetches a JSON string from the specified file.
     * @param filename The name of the file.
     * @param storagetype The type of storage to use (CACHE or PERSISTENT).
     * @return The fetched JSON string, or an empty string if an error occurs.
     */

    fun fetchJson(filename: String, storagetype: StorageType): String {
        return fetchFile(filename, storagetype, "json")
    }
    /*
    /**
     * Deletes a JSON file.
     * @param filename The name of the file.
     * @param storagetype The type of storage to use (CACHE or PERSISTENT).
     * @return True if the file was successfully deleted, false otherwise.
     */
    fun deleteJson(filename: String, storagetype: StorageType): Boolean {
        return deleteFile(filename, storagetype, "json")
    }
    */
    /**
     * Stores text into a specified file.
     * @param text The plain text string to store.
     * @param filename The name of the file.
     * @param storagetype The type of storage to use (CACHE or PERSISTENT).
     */
    fun storeText(text: String, filename: String, storagetype: StorageType) {
        writeFile(text, filename, storagetype, "txt")
    }

    /**
     * Appends text to the end of a specified file.
     * @param text The plain text string to store.
     * @param filename The name of the file.
     * @param storagetype The type of storage to use (CACHE or PERSISTENT).
     */
    fun appendText(text: String, filename: String, storagetype: StorageType) {
        append(text, filename, storagetype)
    }

    /**
     * Fetches text from the specified file.
     * @param filename The name of the file.
     * @param storagetype The type of storage to use (CACHE or PERSISTENT).
     * @return The fetched JSON string, or an empty string if an error occurs.
     */
    fun fetchText(filename: String, storagetype: StorageType): String {
        return fetchFile(filename, storagetype, "txt")
    }

    /*
    /**
     * Deletes a text file.
     * @param filename The name of the file.
     * @param storagetype The type of storage to use (CACHE or PERSISTENT).
     * @return True if the file was successfully deleted, false otherwise.
     */
    fun deleteText(filename: String, storagetype: StorageType): Boolean {
        return deleteFile(filename, storagetype, "txt")
    }
    */
    private fun writeFile(
        content: String,
        filename: String,
        storagetype: StorageType,
        extension: String
    ) {
        val targetStorage = when (storagetype) {
            StorageType.CACHE -> cache
            StorageType.PERSISTENT -> persistent
        }
        try {
            File(targetStorage, "$filename.$extension").writeText(content)
        } catch (ex: Exception) {
            ex.printStackTrace()
        }
    }

    private fun fetchFile(filename: String, storagetype: StorageType, extension: String): String {
        val targetStorage = when (storagetype) {
            StorageType.CACHE -> cache
            StorageType.PERSISTENT -> persistent
        }
        return try {
            val fileToRead = File(targetStorage, "$filename.$extension")
            if (fileToRead.exists()) fileToRead.readText() else ""
        } catch (ex: Exception) {
            ex.printStackTrace()
            ""
        }
    }

    private fun append(content: String, filename: String, storagetype: StorageType) {
        val targetStorage = when (storagetype) {
            StorageType.CACHE -> cache
            StorageType.PERSISTENT -> persistent
        }
        try {
            File(targetStorage, "$filename.txt").appendText(content + "\n")
        } catch (ex: Exception) {
            ex.printStackTrace()
        }
    }

    /*
    private fun deleteFile(filename: String, storagetype: StorageType, extension: String): Boolean {
        val targetStorage = when (storagetype) {
            StorageType.CACHE -> cache
            StorageType.PERSISTENT -> persistent
        }
        try {
            val fileToDelete = File(targetStorage, "$filename.$extension")
            if (fileToDelete.exists()) return fileToDelete.delete()
        } catch (ex: Exception) {
            ex.printStackTrace()
        }
        return false
    }
    */
    fun readAssetsString(filename: String): List<String> {
        return try {
            val file = context.assets.open(filename)
            file.bufferedReader().readLines()
        } catch (e: Exception) {
            emptyList()
        }
    }
}



