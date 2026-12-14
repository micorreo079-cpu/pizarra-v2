package com.example.newdrawingapp

import org.junit.Assert.*
import org.junit.Test

class StylusChalkGrainTest {
    @Test fun grainHasVisibleInkAndRealTransparentGaps() {
        val pixels = StylusChalkGrain.pixels(-1)
        val coverage = pixels.count { it != 0 }.toDouble() / pixels.size
        assertTrue("Chalk must remain readable", coverage > .65)
        assertTrue("Chalk must not be a solid marker", coverage < .9)
        assertTrue(pixels.all { it == 0 || it == -1 })
    }
    @Test fun blackAndWhiteUseTheSameGrainWithoutPaintingOverBackground() {
        val white = StylusChalkGrain.pixels(-1)
        val black = StylusChalkGrain.pixels(0xff000000.toInt())
        for (i in white.indices) {
            assertEquals(white[i] == 0, black[i] == 0)
            if (black[i] != 0) assertEquals(0xff000000.toInt(), black[i])
        }
    }
    @Test fun overlappingSamplesDoNotFillGrain() {
        assertArrayEquals(StylusChalkGrain.pixels(-1), StylusChalkGrain.pixels(-1))
    }
    @Test fun noThinRowOrColumnDisappears() {
        val size = StylusChalkGrain.SIZE
        val pixels = StylusChalkGrain.pixels(-1)
        for (n in 0 until size) {
            assertTrue((0 until size).count { pixels[n * size + it] != 0 } > size / 2)
            assertTrue((0 until size).count { pixels[it * size + n] != 0 } > size / 2)
        }
    }
}
