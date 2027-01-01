package com.qiplat.compose.sweeteditor

import com.qiplat.compose.sweeteditor.model.foundation.GestureType
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class SweetEditorControllerPerformancePolicyTest {
    @Test
    fun scrollAndScaleGesturesDoNotReadBackCursorSelectionState() {
        assertFalse(GestureType.Scroll.requiresCursorSelectionRefresh())
        assertFalse(GestureType.FastScroll.requiresCursorSelectionRefresh())
        assertFalse(GestureType.Scale.requiresCursorSelectionRefresh())
        assertFalse(GestureType.Undefined.requiresCursorSelectionRefresh())
    }

    @Test
    fun cursorAndSelectionGesturesRefreshCursorSelectionState() {
        assertTrue(GestureType.Tap.requiresCursorSelectionRefresh())
        assertTrue(GestureType.DoubleTap.requiresCursorSelectionRefresh())
        assertTrue(GestureType.LongPress.requiresCursorSelectionRefresh())
        assertTrue(GestureType.DragSelect.requiresCursorSelectionRefresh())
        assertTrue(GestureType.ContextMenu.requiresCursorSelectionRefresh())
    }
}
