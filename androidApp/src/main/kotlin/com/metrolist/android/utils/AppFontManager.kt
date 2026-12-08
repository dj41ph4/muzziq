/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.android.utils

import android.content.Context
import android.graphics.Typeface
import android.graphics.fonts.Font
import android.net.Uri
import android.os.Build
import android.provider.OpenableColumns
import androidx.compose.ui.text.font.FontFamily
import java.io.File
import java.nio.ByteBuffer
import java.util.UUID
import android.graphics.fonts.FontFamily as AndroidFontFamily

object AppFontManager {
    private const val MAX_FONT_BYTES = 20L * 1024L * 1024L
    private val supportedExtensions = setOf("ttf", "otf")
    private val storedFileName = Regex("app_font(?:_[a-f0-9-]{36})?\\.(?:ttf|otf)")

    data class ImportedFont(
        val fileName: String,
        val displayName: String,
    )

    fun importFont(
        context: Context,
        uri: Uri,
    ): Result<ImportedFont> =
        runCatching {
            val displayName =
                context.displayName(uri)
                    ?: uri.lastPathSegment?.substringAfterLast('/')
                    ?: error("Font name is unavailable")
            val extension = displayName.substringAfterLast('.', "").lowercase()
            require(extension in supportedExtensions) { "Only TTF and OTF fonts are supported" }

            val directory = fontDirectory(context).apply { mkdirs() }
            val temporaryFile = File.createTempFile("app_font_", ".importing", directory)
            try {
                context.contentResolver.openInputStream(uri)?.use { input ->
                    temporaryFile.outputStream().use { output ->
                        val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
                        var copied = 0L
                        while (true) {
                            val count = input.read(buffer)
                            if (count < 0) break
                            copied += count
                            require(copied <= MAX_FONT_BYTES) { "Font is larger than 20 MB" }
                            output.write(buffer, 0, count)
                        }
                    }
                } ?: error("Font could not be opened")

                loadTypeface(temporaryFile)
                // A new path invalidates both Compose's state and Android's path-based typeface cache.
                val target = File(directory, "app_font_${UUID.randomUUID()}.$extension")
                check(temporaryFile.renameTo(target)) { "Font could not be saved" }
                directory
                    .listFiles()
                    .orEmpty()
                    .filter { storedFileName.matches(it.name) }
                    .filterNot { it == target }
                    .forEach(File::delete)
                ImportedFont(target.name, displayName)
            } finally {
                temporaryFile.delete()
            }
        }

    fun loadFontFamily(
        context: Context,
        fileName: String,
    ): FontFamily {
        if (!storedFileName.matches(fileName)) return FontFamily.Default
        val file = File(fontDirectory(context), fileName)
        return runCatching { FontFamily(loadTypeface(file)) }.getOrDefault(FontFamily.Default)
    }

    fun removeImportedFont(context: Context) {
        fontDirectory(context)
            .listFiles()
            .orEmpty()
            .filter { storedFileName.matches(it.name) }
            .forEach(File::delete)
    }

    fun hasImportedFont(
        context: Context,
        fileName: String,
    ): Boolean = storedFileName.matches(fileName) && File(fontDirectory(context), fileName).isFile

    private fun fontDirectory(context: Context) = File(context.filesDir, "fonts")

    private fun loadTypeface(file: File): Typeface {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) return Typeface.createFromFile(file)
        val size = file.length()
        require(size in 1..MAX_FONT_BYTES) { "Invalid font size" }
        val buffer = ByteBuffer.allocateDirect(size.toInt())
        file.inputStream().channel.use { channel ->
            while (buffer.hasRemaining()) check(channel.read(buffer) >= 0) { "Font file is incomplete" }
        }
        buffer.flip()
        val font = Font.Builder(buffer).build()
        return Typeface.CustomFallbackBuilder(AndroidFontFamily.Builder(font).build()).setStyle(font.style).build()
    }

    private fun Context.displayName(uri: Uri): String? =
        contentResolver
            .query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
            ?.use { cursor ->
                if (cursor.moveToFirst()) cursor.getString(0) else null
            }
}
