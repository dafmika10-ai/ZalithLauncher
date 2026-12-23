package com.movtery.zalithlauncher.zenith.designsystem

import android.app.AlertDialog
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.SeekBar
import android.widget.Switch
import android.widget.TextView
import com.google.android.material.bottomsheet.BottomSheetDialog

/** Reusable Liquid Glass components (View system, matching upstream stack). */

open class GlassCard(context: Context) : FrameLayout(context) {
    init {
        background = GlassTheme.glassDrawable(context)
        val p = GlassTheme.dp(context, 16f); setPadding(p, p, p, p)
        elevation = GlassTheme.dp(context, 6f).toFloat()
    }
    fun refreshGlass() { background = GlassTheme.glassDrawable(context) }
}

class GlassPanel(context: Context) : GlassCard(context)

class GlassButton(context: Context) : Button(context) {
    var accent: Boolean = false
        set(value) { field = value; applyStyle() }
    init { isAllCaps = false; minHeight = GlassTheme.dp(context, 48f); applyStyle() }
    private fun applyStyle() {
        background = GlassTheme.glassDrawable(context, 16f, accent)
        setTextColor(if (accent) Color.WHITE else GlassTheme.tokens.textPrimary)
        setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f)
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        val px = GlassTheme.dp(context, 20f); setPadding(px, 0, px, 0)
    }
}

class GlassIconButton(context: Context) : ImageButton(context) {
    init {
        background = GlassTheme.glassDrawable(context, 16f)
        minimumWidth = GlassTheme.dp(context, 48f); minimumHeight = GlassTheme.dp(context, 48f)
        setColorFilter(GlassTheme.tokens.textPrimary)
    }
}

class GlassSearchBar(context: Context) : GlassCard(context) {
    val input: EditText = EditText(context).apply {
        hint = "Search"; setHintTextColor(GlassTheme.tokens.textSecondary)
        setTextColor(GlassTheme.tokens.textPrimary); background = null; singleLine = true
        setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f)
    }
    init {
        val p = GlassTheme.dp(context, 12f); setPadding(p, GlassTheme.dp(context, 4f), p, GlassTheme.dp(context, 4f))
        addView(input, LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
    }
}

class GlassSwitch(context: Context) : Switch(context) {
    init { setTextColor(GlassTheme.tokens.textPrimary); minHeight = GlassTheme.dp(context, 48f) }
}

class GlassSlider(context: Context) : SeekBar(context) {
    init { minHeight = GlassTheme.dp(context, 48f) }
}

class GlassProgressBar(context: Context) : ProgressBar(context, null, android.R.attr.progressBarStyleHorizontal) {
    init { minHeight = GlassTheme.dp(context, 6f) }
}

object GlassDialogs {
    fun show(context: Context, title: String, message: String, positive: String = "OK", onPositive: (() -> Unit)? = null): AlertDialog {
        val dialog = AlertDialog.Builder(context)
            .setTitle(title).setMessage(message)
            .setPositiveButton(positive) { _, _ -> onPositive?.invoke() }
            .create()
        dialog.window?.setBackgroundDrawable(GlassTheme.glassDrawable(context, 24f))
        dialog.show()
        return dialog
    }

    fun bottomSheet(context: Context, content: View): BottomSheetDialog {
        val sheet = BottomSheetDialog(context)
        val wrap = GlassCard(context).apply {
            addView(content, LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        }
        sheet.setContentView(wrap)
        (wrap.parent as? View)?.setBackgroundColor(Color.TRANSPARENT)
        sheet.show()
        return sheet
    }
}

fun glassText(context: Context, text: String, sizeSp: Float = 15f, bold: Boolean = false, secondary: Boolean = false): TextView =
    TextView(context).apply {
        this.text = text
        setTextColor(if (secondary) GlassTheme.tokens.textSecondary else GlassTheme.tokens.textPrimary)
        setTextSize(TypedValue.COMPLEX_UNIT_SP, sizeSp)
        if (bold) typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        gravity = Gravity.START
    }

fun glassColumn(context: Context, spacingDp: Int = 12): LinearLayout =
    LinearLayout(context).apply {
        orientation = LinearLayout.VERTICAL
        val p = GlassTheme.dp(context, 16f); setPadding(p, p, p, p)
        setBackgroundColor(GlassTheme.tokens.background)
    }
