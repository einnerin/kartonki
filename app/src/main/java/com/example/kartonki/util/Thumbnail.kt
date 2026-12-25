package com.example.kartonki.util

import android.content.Context
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Decodes the picture at [uri] in the background, scaled down so that its shorter side stays
 * at least [minSidePx]. A full camera photo would take ~50 MB of memory for a 64 dp circle.
 * Null when the picture is gone or unreadable.
 */
suspend fun loadThumbnail(context: Context, uri: String, minSidePx: Int = 256): ImageBitmap? =
    withContext(Dispatchers.IO) {
        runCatching {
            val resolver = context.contentResolver
            val parsed = Uri.parse(uri)
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            resolver.openInputStream(parsed)?.use { BitmapFactory.decodeStream(it, null, bounds) }
            val options = BitmapFactory.Options().apply {
                inSampleSize = sampleSize(minOf(bounds.outWidth, bounds.outHeight), minSidePx)
            }
            resolver.openInputStream(parsed)?.use { BitmapFactory.decodeStream(it, null, options) }
                ?.asImageBitmap()
        }.getOrNull()
    }

/** Largest power of two that keeps [side] / result at or above [minSide]; 1 for small or unknown sizes. */
internal fun sampleSize(side: Int, minSide: Int): Int {
    var sample = 1
    while (side / (sample * 2) >= minSide) sample *= 2
    return sample
}
