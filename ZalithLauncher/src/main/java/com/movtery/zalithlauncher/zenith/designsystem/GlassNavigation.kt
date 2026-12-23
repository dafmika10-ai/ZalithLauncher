package com.movtery.zalithlauncher.zenith.designsystem

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.util.TypedValue
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.animation.OvershootInterpolator
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import kotlin.math.abs

/**
 * Sliding Glass Navigation: floating glass container, one glass indicator that
 * springs between items, tap + horizontal swipe, synced selected state.
 */
class GlassNavigation(context: Context) : FrameLayout(context) {

    data class Item(val id: String, val label: String)

    var items: List<Item> = emptyList()
        set(value) { field = value; rebuild() }

    var selectedIndex: Int = 0
        private set

    var onSelected: ((Int, Item) -> Unit)? = null
    var showLabels: Boolean = true
    var animationSpeed: Float = 1f

    private val indicator = View(context)
    private val row = LinearLayout(context).apply { orientation = LinearLayout.HORIZONTAL }
    private val labels = mutableListOf<TextView>()
    private var animator: ValueAnimator? = null
    private var downX = 0f

    init {
        background = GlassTheme.glassDrawable(context, 28f)
        elevation = GlassTheme.dp(context, 10f).toFloat()
        val pad = GlassTheme.dp(context, 6f)
        setPadding(pad, pad, pad, pad)
        indicator.background = GlassTheme.glassDrawable(context, 22f, accent = false)
        addView(indicator, LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT))
        addView(row, LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
    }

    private fun rebuild() {
        row.removeAllViews(); labels.clear()
        items.forEachIndexed { index, item ->
            val tv = TextView(context).apply {
                text = if (showLabels) item.label else item.label.take(1)
                gravity = Gravity.CENTER
                minHeight = GlassTheme.dp(context, 52f)
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f)
                contentDescription = item.label
                isClickable = true; isFocusable = true
                setOnClickListener { select(index, animate = true, notify = true) }
            }
            labels.add(tv)
            row.addView(tv, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f))
        }
        post { moveIndicator(selectedIndex, animate = false); paintLabels() }
    }

    fun select(index: Int, animate: Boolean = true, notify: Boolean = true) {
        if (items.isEmpty()) return
        val target = index.coerceIn(0, items.lastIndex)
        selectedIndex = target
        moveIndicator(target, animate)
        paintLabels()
        if (notify) onSelected?.invoke(target, items[target])
    }

    private fun paintLabels() {
        labels.forEachIndexed { i, tv ->
            val active = i == selectedIndex
            tv.setTextColor(if (active) GlassTheme.tokens.accentSoft else GlassTheme.tokens.textSecondary)
            tv.typeface = Typeface.create(Typeface.DEFAULT, if (active) Typeface.BOLD else Typeface.NORMAL)
            tv.isSelected = active
        }
    }

    private fun moveIndicator(index: Int, animate: Boolean) {
        if (items.isEmpty() || width == 0) { post { moveIndicator(index, false) }; return }
        val innerWidth = width - paddingLeft - paddingRight
        val itemWidth = innerWidth / items.size
        val targetX = (paddingLeft + index * itemWidth).toFloat()
        val lp = indicator.layoutParams
        if (lp.width != itemWidth) { lp.width = itemWidth; indicator.layoutParams = lp }
        animator?.cancel()
        if (!animate) { indicator.x = targetX; return }
        val duration = (340f / animationSpeed.coerceIn(0.4f, 2.5f)).toLong()
        animator = ValueAnimator.ofFloat(indicator.x, targetX).apply {
            this.duration = duration
            interpolator = OvershootInterpolator(0.9f)
            addUpdateListener { indicator.x = it.animatedValue as Float }
            start()
        }
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        post { moveIndicator(selectedIndex, animate = false) }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> downX = event.x
            MotionEvent.ACTION_UP -> {
                val dx = event.x - downX
                if (abs(dx) > GlassTheme.dp(context, 48f)) {
                    select(selectedIndex + if (dx < 0) 1 else -1, animate = true, notify = true)
                    return true
                }
            }
        }
        return super.onTouchEvent(event)
    }
}
