package com.movtery.zalithlauncher.zenith.designsystem

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable

/**
 * ZENITH AETHER Liquid Glass design tokens.
 * Implemented in the Android View system because the upstream Zalith UI stack
 * is ViewBinding + Material Components (no Compose dependency upstream).
 * GPL v3, same licence as the Zalith Launcher fork this lives in.
 */
enum class GlassQuality { HIGH, MEDIUM, LOW }

data class GlassTokens(
    val name: String,
    val background: Int,
    val surfaceAlpha: Float,
    val accent: Int,
    val accentSoft: Int,
    val textPrimary: Int,
    val textSecondary: Int,
    val borderAlpha: Float,
    val cornerRadiusDp: Float,
    val dark: Boolean
)

object GlassPresets {
    private fun c(hex: String) = Color.parseColor(hex)
    val OBSIDIAN = GlassTokens("Obsidian", c("#0B0B10"), 0.62f, c("#8B5CF6"), c("#C4B5FD"), c("#F5F3FF"), c("#B9B3CC"), 0.20f, 20f, true)
    val LIQUID_AURORA = GlassTokens("Liquid Aurora", c("#071018"), 0.58f, c("#22D3EE"), c("#A5F3FC"), c("#ECFEFF"), c("#A8C3CC"), 0.22f, 24f, true)
    val MIDNIGHT_PURPLE = GlassTokens("Midnight Purple", c("#120A24"), 0.60f, c("#A855F7"), c("#E9D5FF"), c("#FAF5FF"), c("#C4B5D9"), 0.22f, 20f, true)
    val ARCTIC_SILVER = GlassTokens("Arctic Silver", c("#EEF1F6"), 0.55f, c("#6366F1"), c("#C7D2FE"), c("#17141F"), c("#5B5670"), 0.14f, 20f, false)
    val OCEAN_DEEP = GlassTokens("Ocean Deep", c("#04121E"), 0.60f, c("#0EA5E9"), c("#BAE6FD"), c("#F0F9FF"), c("#9DB8C9"), 0.20f, 20f, true)
    val ROSE_QUARTZ = GlassTokens("Rose Quartz", c("#1C0E14"), 0.58f, c("#F472B6"), c("#FBCFE8"), c("#FFF1F7"), c("#D3A9BC"), 0.20f, 24f, true)
    val EMERALD_NIGHT = GlassTokens("Emerald Night", c("#061410"), 0.60f, c("#10B981"), c("#A7F3D0"), c("#ECFDF5"), c("#9CC4B4"), 0.20f, 20f, true)
    val SUNSET_GLOW = GlassTokens("Sunset Glow", c("#1A0E08"), 0.58f, c("#F97316"), c("#FED7AA"), c("#FFF7ED"), c("#D6B49C"), 0.20f, 24f, true)
    val AMOLED = GlassTokens("AMOLED", c("#000000"), 0.50f, c("#8B5CF6"), c("#C4B5FD"), c("#FFFFFF"), c("#A3A3A3"), 0.16f, 20f, true)
    val MONOCHROME = GlassTokens("Monochrome", c("#101010"), 0.60f, c("#E5E5E5"), c("#A3A3A3"), c("#FAFAFA"), c("#B5B5B5"), 0.20f, 16f, true)
    val ALL = listOf(OBSIDIAN, LIQUID_AURORA, MIDNIGHT_PURPLE, ARCTIC_SILVER, OCEAN_DEEP, ROSE_QUARTZ, EMERALD_NIGHT, SUNSET_GLOW, AMOLED, MONOCHROME)
}

object GlassTheme {
    @Volatile var tokens: GlassTokens = GlassPresets.OBSIDIAN
    @Volatile var quality: GlassQuality = GlassQuality.MEDIUM

    fun dp(context: Context, value: Float): Int =
        (value * context.resources.displayMetrics.density).toInt()

    /** Effective surface alpha: LOW quality (no blur available) is more opaque for readability. */
    fun surfaceAlpha(): Float = when (quality) {
        GlassQuality.HIGH -> tokens.surfaceAlpha * 0.85f
        GlassQuality.MEDIUM -> tokens.surfaceAlpha
        GlassQuality.LOW -> minOf(0.92f, tokens.surfaceAlpha + 0.30f)
    }

    fun withAlpha(color: Int, alpha: Float): Int =
        Color.argb((alpha.coerceIn(0f, 1f) * 255).toInt(), Color.red(color), Color.green(color), Color.blue(color))

    /** Glass surface drawable: translucent fill, thin light border, soft top highlight via gradient. */
    fun glassDrawable(context: Context, radiusDp: Float = tokens.cornerRadiusDp, accent: Boolean = false): GradientDrawable {
        val base = if (tokens.dark) Color.WHITE else Color.BLACK
        val fill = if (accent) withAlpha(tokens.accent, 0.85f) else withAlpha(base, surfaceAlpha() * 0.28f)
        return GradientDrawable(
            GradientDrawable.Orientation.TOP_BOTTOM,
            intArrayOf(withAlpha(base, surfaceAlpha() * 0.36f), fill)
        ).apply {
            cornerRadius = dp(context, radiusDp).toFloat()
            setStroke(dp(context, 1f).coerceAtLeast(1), withAlpha(if (tokens.dark) Color.WHITE else Color.BLACK, tokens.borderAlpha))
        }
    }
}
