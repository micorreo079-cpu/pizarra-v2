package com.example.newdrawingapp

import org.junit.Assert.*
import org.junit.Test

class StylusRoughChalkGrainTest {
    @Test fun coarseChalkHasMoreVisibleGrainThanTheOriginal() {
        val original = StylusChalkGrain.pixels(-1)
        val rough = StylusRoughChalkGrain.pixels(-1)
        val originalGaps = original.count { it == 0 }.toDouble() / original.size
        val roughGaps = rough.count { it == 0 }.toDouble() / rough.size
        assertTrue(roughGaps > originalGaps)
        assertTrue("Keep broad chalk readable", roughGaps in .20.. .42)
    }
    @Test fun textureHasClustersNotJustIndividualDots() {
        val p = StylusRoughChalkGrain.pixels(-1)
        val n = StylusRoughChalkGrain.SIZE
        var gaps = 0
        for (y in 0 until n - 1) for (x in 0 until n - 1) {
            val i = y * n + x
            if (p[i] == 0 && p[i+1] == 0 && p[i+n] == 0 && p[i+n+1] == 0) gaps++
        }
        assertTrue("Dry chalk needs visible irregular gaps", gaps > 1000)
    }
    @Test fun retainsBothBackgroundsAndStableOverlappingGrain() {
        val white = StylusRoughChalkGrain.pixels(-1)
        val black = StylusRoughChalkGrain.pixels(0xff000000.toInt())
        assertArrayEquals(white, StylusRoughChalkGrain.pixels(-1))
        for (i in white.indices) {
            assertEquals(white[i] == 0, black[i] == 0)
            assertTrue(black[i] == 0 || black[i] == 0xff000000.toInt())
        }
    }
}
