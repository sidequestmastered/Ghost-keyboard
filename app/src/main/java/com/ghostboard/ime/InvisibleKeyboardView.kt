package com.ghostboard.ime

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.view.MotionEvent
import android.view.View
import kotlin.math.floor

sealed class KeyAction {
    data class Character(val value: String, val shifted: Boolean) : KeyAction()
    data object Space : KeyAction()
    data object Delete : KeyAction()
    data object Enter : KeyAction()
    data object Shift : KeyAction()
    data object Symbols : KeyAction()
}

class InvisibleKeyboardView(
    context: Context,
    private val onAction: (KeyAction) -> Unit
) : View(context) {
    private var shifted = false
    private var symbols = false
    private val density = resources.displayMetrics.density

    init {
        setBackgroundColor(Color.TRANSPARENT)
        isFocusable = true
        isFocusableInTouchMode = true
        // A transparent, touchable IME surface. No key labels or outlines are drawn.
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val desired = (264 * density).toInt()
        val h = resolveSize(desired, heightMeasureSpec)
        val w = MeasureSpec.getSize(widthMeasureSpec)
        setMeasuredDimension(w, h)
    }

    override fun onDraw(canvas: Canvas) {
        // Intentionally draw nothing: the entire keyboard surface is invisible.
    }

    fun toggleShift() { shifted = !shifted; invalidate() }
    fun consumeShift() { shifted = false; invalidate() }
    fun resetShift() { shifted = false; symbols = false; invalidate() }
    fun toggleSymbols() { symbols = !symbols; invalidate() }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_UP) {
            val row = (event.y / (height / 4f)).toInt().coerceIn(0, 3)
            val x = event.x / width.toFloat()
            handleTouch(row, x)
            performClick()
        }
        return true
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }

    private fun handleTouch(row: Int, x: Float) {
        val rows = if (!symbols) {
            listOf(
                listOf("q","w","e","r","t","y","u","i","o","p"),
                listOf("a","s","d","f","g","h","j","k","l"),
                listOf("SHIFT","z","x","c","v","b","n","m","DEL"),
                listOf("?123","COMMA","SPACE","PERIOD","ENTER")
            )
        } else {
            listOf(
                listOf("1","2","3","4","5","6","7","8","9","0"),
                listOf("@","#","$","%","&","-","+","(",")","/"),
                listOf("= ","*","\"","' ",":",";","!","?","DEL"),
                listOf("ABC","COMMA","SPACE","PERIOD","ENTER")
            )
        }
        val keys = rows[row]
        val index = floor(x * keys.size).toInt().coerceIn(0, keys.lastIndex)
        when (val key = keys[index].trim()) {
            "SHIFT" -> onAction(KeyAction.Shift)
            "DEL" -> onAction(KeyAction.Delete)
            "ENTER" -> onAction(KeyAction.Enter)
            "SPACE" -> onAction(KeyAction.Space)
            "COMMA" -> onAction(KeyAction.Character(",", shifted))
            "PERIOD" -> onAction(KeyAction.Character(".", shifted))
            "?123", "ABC" -> onAction(KeyAction.Symbols)
            else -> onAction(KeyAction.Character(key, shifted))
        }
    }
}
