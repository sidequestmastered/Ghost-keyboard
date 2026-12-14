package com.ghostboard.ime

import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.KeyEvent

class GhostBoardService : InputMethodService() {
    private var keyboardView: InvisibleKeyboardView? = null

    override fun onCreateInputView(): View {
        keyboardView = InvisibleKeyboardView(this) { action -> handle(action) }
        return keyboardView!!
    }

    override fun onStartInput(attribute: EditorInfo?, restarting: Boolean) {
        super.onStartInput(attribute, restarting)
        keyboardView?.resetShift()
    }

    private fun handle(action: KeyAction) {
        val ic = currentInputConnection ?: return
        when (action) {
            is KeyAction.Character -> {
                val text = if (action.shifted) action.value.uppercase() else action.value
                ic.commitText(text, 1)
                if (action.shifted) keyboardView?.consumeShift()
            }
            KeyAction.Space -> ic.commitText(" ", 1)
            KeyAction.Delete -> {
                val selected = ic.getSelectedText(0)
                if (!selected.isNullOrEmpty()) {
                    ic.commitText("", 1)
                } else {
                    ic.deleteSurroundingText(1, 0)
                }
            }
            KeyAction.Enter -> {
                val actionId = currentInputEditorInfo?.imeOptions?.and(EditorInfo.IME_MASK_ACTION)
                    ?: EditorInfo.IME_ACTION_NONE
                if (actionId != EditorInfo.IME_ACTION_NONE && actionId != EditorInfo.IME_ACTION_UNSPECIFIED) {
                    ic.performEditorAction(actionId)
                } else {
                    ic.sendKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_ENTER))
                    ic.sendKeyEvent(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_ENTER))
                }
            }
            KeyAction.Shift -> keyboardView?.toggleShift()
            KeyAction.Symbols -> keyboardView?.toggleSymbols()
        }
    }
}
