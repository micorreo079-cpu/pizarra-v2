package com.example.newdrawingapp

import java.util.Random

/** Fixed grain: overlapping samples keep their holes instead of filling them. */
internal object StylusChalkGrain {
    const val SIZE = 96
    fun pixels(ink: Int): IntArray {
        val pixels = IntArray(SIZE * SIZE) { ink }
        val random = Random(0x52424f415244L)
        repeat(1450) {
            val x = random.nextInt(SIZE)
            val y = random.nextInt(SIZE)
            pixels[y * SIZE + x] = 0
            if (random.nextInt(4) == 0) {
                pixels[y * SIZE + (x + 1) % SIZE] = 0
                pixels[((y + 1) % SIZE) * SIZE + x] = 0
            }
        }
        return pixels
    }
}
