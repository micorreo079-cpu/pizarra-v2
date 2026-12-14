package com.example.newdrawingapp

import java.util.Random

/** Coarse, uneven dry grain for broad chalk strokes; binary pixels keep fast refresh. */
internal object StylusRoughChalkGrain {
    const val SIZE = 256
    fun pixels(ink: Int): IntArray {
        val pixels = IntArray(SIZE * SIZE) { ink }
        val random = Random(0x4348414c4bL)
        repeat(5000) { pixels[random.nextInt(pixels.size)] = 0 }
        repeat(1000) {
            val x = random.nextInt(SIZE)
            val y = random.nextInt(SIZE)
            val rx = 1 + random.nextInt(3)
            val ry = 1 + random.nextInt(3)
            for (dy in -ry..ry) for (dx in -rx..rx) {
                if (dx * dx * ry * ry + dy * dy * rx * rx <= rx * rx * ry * ry) {
                    pixels[((y + dy + SIZE) % SIZE) * SIZE + (x + dx + SIZE) % SIZE] = 0
                }
            }
        }
        // Dry chips of different lengths make the grain less uniform than dotted ink.
        repeat(70) {
            val x = random.nextInt(SIZE)
            val y = random.nextInt(SIZE)
            repeat(3 + random.nextInt(6)) { d ->
                pixels[((y + d / 3) % SIZE) * SIZE + (x + d) % SIZE] = 0
            }
        }
        return pixels
    }
}
