package com.qiplat.compose.sweeteditor.runtime

import com.qiplat.compose.sweeteditor.CompletionItem
import com.qiplat.compose.sweeteditor.CompletionProvider
import com.qiplat.compose.sweeteditor.CompletionResult
import com.qiplat.compose.sweeteditor.CompletionTriggerKind
import com.qiplat.compose.sweeteditor.SweetEditorController
import com.qiplat.compose.sweeteditor.model.foundation.TextPosition
import com.qiplat.compose.sweeteditor.model.foundation.TextRange
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class CompletionProviderJvmTest {
    @Test
    fun completionProvidersPopulateAndApplySelectedItem() = runBlocking {
        val editorBridge = FakeNativeEditorBridge().apply {
            fakeCursorPosition = TextPosition(0, 3)
            wordRange = TextRange(
                start = TextPosition(0, 0),
                end = TextPosition(0, 3),
            )
            replaceTextPayload = buildTextEditResultPayload()
        }
        val controller = SweetEditorController(
            textMeasurer = FakeEditorTextMeasurer(),
            state = SweetEditorState(
                bridgeFactory = FakeNativeBridgeFactory(editorBridge),
            ),
        )
        controller.loadDocument(
            EditorDocument(
                FakeNativeDocumentBridge(
                    handle = 1L,
                    lines = listOf("pri"),
                ),
            ),
        )
        controller.addCompletionProvider(
            object : CompletionProvider {
                override suspend fun provideCompletions(
                    context: com.qiplat.compose.sweeteditor.CompletionContext,
                    receiver: com.qiplat.compose.sweeteditor.CompletionReceiver,
                ) {
                    assertEquals(CompletionTriggerKind.Invoked, context.triggerKind)
                    receiver.accept(
                        CompletionResult(
                            items = listOf(
                                CompletionItem(
                                    label = "println",
                                    insertText = "println",
                                ),
                            ),
                        ),
                    )
                }
            },
        )

        controller.triggerCompletion()
        withTimeout(1_000) {
            while (controller.getCompletionResult() == null) {
                delay(10)
            }
        }

        assertEquals(1, controller.getCompletionResult()?.items?.size)
        assertEquals(0, controller.getSelectedCompletionIndex())

        controller.applySelectedCompletionItem()

        assertEquals("println", editorBridge.lastReplacedText)
        assertNull(controller.getCompletionResult())
    }
}
