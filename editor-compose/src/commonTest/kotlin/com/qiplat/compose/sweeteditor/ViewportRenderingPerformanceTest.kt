package com.qiplat.compose.sweeteditor

import com.qiplat.compose.sweeteditor.model.visual.PointF
import com.qiplat.compose.sweeteditor.model.visual.VisualLine
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ViewportRenderingPerformanceTest {
    @Test
    fun visibleLineRangeUsesBinarySearchWindowWithOverscan() {
        val lines = (0 until 10_000).map { index ->
            VisualLine(
                logicalLine = index,
                lineNumberPosition = PointF(x = 0f, y = index * 20f + 20f),
            )
        }

        val visible = visibleLineRange(
            lines = lines,
            viewportHeight = 100f,
            estimatedLineHeight = 20f,
        )

        assertEquals(0..5, visible)
        assertEquals(6, visible.count())
        assertTrue(visible.last < lines.lastIndex)
    }

    @Test
    fun visibleLineRangeReturnsEmptyForEmptyOrInvalidViewport() {
        assertTrue(visibleLineRange(emptyList(), 100f, 20f).isEmpty())
        assertTrue(
            visibleLineRange(
                lines = listOf(VisualLine(lineNumberPosition = PointF(y = 10f))),
                viewportHeight = 0f,
                estimatedLineHeight = 20f,
            ).isEmpty(),
        )
    }

    @Test
    fun visibleVerticalRangeReturnsOnlyItemsInsideIndexedYWindow() {
        val values = (0 until 10_000).toList()

        val visible = visibleVerticalRange(
            items = values,
            top = 420f,
            bottom = 429f,
            y = { it.toFloat() },
        )

        assertEquals((420..429).toList(), visible)
    }

    @Test
    fun visibleVerticalRangeHandlesNoMatches() {
        val values = listOf(1, 2, 3, 4, 5)
        val visible = visibleVerticalRange(
            items = values,
            top = 10f,
            bottom = 20f,
            y = { it.toFloat() },
        )
        assertTrue(visible.isEmpty())
    }
}
