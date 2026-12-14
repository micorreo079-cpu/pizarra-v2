package com.example.newdrawingapp

import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.Paint
import android.graphics.Shader

/** Small binary texture shared by the whole stroke; no particles or allocations per MOVE. */
internal class StylusChalkTexture {
    private var ink: Int? = null
    private var shader: BitmapShader? = null
    private var roughGrain: Boolean? = null

    fun applyTo(paint: Paint, chalkEnabled: Boolean = true, rough: Boolean = true) {
        // Keep the original smooth pen available for a future brush selector.
        if (!chalkEnabled) {
            paint.shader = null
            return
        }
        if (ink != paint.color || roughGrain != rough || shader == null) {
            val size = if (rough) StylusRoughChalkGrain.SIZE else StylusChalkGrain.SIZE
            val pixels = if (rough) StylusRoughChalkGrain.pixels(paint.color) else StylusChalkGrain.pixels(paint.color)
            val bitmap = Bitmap.createBitmap(pixels, size, size, Bitmap.Config.ARGB_8888)
            shader = BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT)
            ink = paint.color
            roughGrain = rough
        }
        paint.shader = shader
        paint.isFilterBitmap = false
        paint.isAntiAlias = false
        paint.isDither = false
    }
}
