package com.movtery.zalithlauncher.zenith.designsystem

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable

/**
 * ZENITH AETHER Liquid Glass design tokens (View system; upstream has no Compose).
 * 26 presets per docs/zenith-aether/personalization.md. GPL v3.
 */
enum class GlassQuality { HIGH, MEDIUM, LOW }

data class GlassTokens(
    val name: String, val background: Int, val surfaceAlpha: Float,
    val accent: Int, val accentSoft: Int, val textPrimary: Int,
    val textSecondary: Int, val borderAlpha: Float,
    val cornerRadiusDp: Float, val dark: Boolean
)

object GlassPresets {
    private fun c(hex: String) = Color.parseColor(hex)
    val ALL: List<GlassTokens> = listOf(
        GlassTokens("Obsidian Violet", c("#0B0B10"), 0.62f, c("#8B5CF6"), c("#C4B5FD"), c("#F5F3FF"), c("#B9B3CC"), 0.20f, 20f, true),
        GlassTokens("Liquid Aurora", c("#06121A"), 0.58f, c("#22D3EE"), c("#A5F3FC"), c("#ECFEFF"), c("#A8C3CC"), 0.20f, 20f, true),
        GlassTokens("Midnight Purple", c("#120826"), 0.6f, c("#7C3AED"), c("#DDD6FE"), c("#F5F3FF"), c("#C4B5D9"), 0.20f, 20f, true),
        GlassTokens("Arctic Silver", c("#0F141B"), 0.55f, c("#94A3B8"), c("#E2E8F0"), c("#F8FAFC"), c("#B6C2D2"), 0.20f, 20f, true),
        GlassTokens("Ocean Deep", c("#04121F"), 0.6f, c("#0EA5E9"), c("#7DD3FC"), c("#F0F9FF"), c("#9DB8C9"), 0.20f, 20f, true),
        GlassTokens("Rose Quartz", c("#1B0A14"), 0.58f, c("#F472B6"), c("#FBCFE8"), c("#FFF1F7"), c("#D3A9BC"), 0.20f, 20f, true),
        GlassTokens("Emerald Night", c("#04150F"), 0.6f, c("#10B981"), c("#A7F3D0"), c("#ECFDF5"), c("#9CC4B4"), 0.20f, 20f, true),
        GlassTokens("Sunset Glow", c("#1C0E04"), 0.58f, c("#F97316"), c("#FDBA74"), c("#FFF7ED"), c("#D6B49C"), 0.20f, 20f, true),
        GlassTokens("AMOLED Pure", c("#000000"), 0.72f, c("#A78BFA"), c("#EDE9FE"), c("#FFFFFF"), c("#A3A3A3"), 0.20f, 20f, true),
        GlassTokens("Graphite Glass", c("#111113"), 0.6f, c("#9CA3AF"), c("#E5E7EB"), c("#FAFAFA"), c("#B5B5B5"), 0.20f, 20f, true),
        GlassTokens("Nebula Drift", c("#0A0A24"), 0.57f, c("#6366F1"), c("#C7D2FE"), c("#EEF2FF"), c("#A5B4E8"), 0.20f, 20f, true),
        GlassTokens("Sakura Mist", c("#1F0B12"), 0.56f, c("#FB7185"), c("#FFE4E6"), c("#FFF1F2"), c("#E0A9B4"), 0.20f, 20f, true),
        GlassTokens("Forest Glass", c("#06170C"), 0.6f, c("#22C55E"), c("#BBF7D0"), c("#F0FDF4"), c("#9CC4A8"), 0.20f, 20f, true),
        GlassTokens("Golden Hour", c("#1A1204"), 0.58f, c("#F59E0B"), c("#FDE68A"), c("#FFFBEB"), c("#D9BE8C"), 0.20f, 20f, true),
        GlassTokens("Crimson Dusk", c("#1C0505"), 0.6f, c("#EF4444"), c("#FECACA"), c("#FEF2F2"), c("#D8A7A7"), 0.20f, 20f, true),
        GlassTokens("Ice Crystal", c("#07141D"), 0.52f, c("#38BDF8"), c("#E0F2FE"), c("#F0F9FF"), c("#A9C8D8"), 0.20f, 20f, true),
        GlassTokens("Lavender Haze", c("#14101F"), 0.55f, c("#A78BFA"), c("#EDE9FE"), c("#FAF5FF"), c("#C2B8D9"), 0.20f, 20f, true),
        GlassTokens("Mint Frost", c("#041614"), 0.56f, c("#2DD4BF"), c("#CCFBF1"), c("#F0FDFA"), c("#9CCFC6"), 0.20f, 20f, true),
        GlassTokens("Royal Indigo", c("#0B0B2A"), 0.62f, c("#4F46E5"), c("#C7D2FE"), c("#EEF2FF"), c("#A5B4E8"), 0.20f, 20f, true),
        GlassTokens("Peach Sorbet", c("#1E1006"), 0.56f, c("#FB923C"), c("#FFEDD5"), c("#FFF7ED"), c("#D9B48C"), 0.20f, 20f, true),
        GlassTokens("Monochrome", c("#0A0A0A"), 0.64f, c("#E5E7EB"), c("#9CA3AF"), c("#FAFAFA"), c("#B5B5B5"), 0.20f, 20f, true),
        GlassTokens("Cyber Lime", c("#0E1604"), 0.6f, c("#84CC16"), c("#D9F99D"), c("#F7FEE7"), c("#B4CC8C"), 0.20f, 20f, true),
        GlassTokens("Deep Sea Violet", c("#07051A"), 0.59f, c("#6D28D9"), c("#67E8F9"), c("#F5F3FF"), c("#A9B8D9"), 0.20f, 20f, true),
        GlassTokens("Pearl Light", c("#F4F1FA"), 0.7f, c("#8B5CF6"), c("#C4B5FD"), c("#17141F"), c("#5B5670"), 0.20f, 20f, false),
        GlassTokens("Snow Glass", c("#F2F7FB"), 0.68f, c("#0EA5E9"), c("#BAE6FD"), c("#0C1A24"), c("#46606F"), 0.20f, 20f, false),
        GlassTokens("Blush Light", c("#FBF2F7"), 0.68f, c("#EC4899"), c("#FBCFE8"), c("#241019"), c("#6F4658"), 0.20f, 20f, false),
    )
    val OBSIDIAN: GlassTokens get() = ALL[0]
    fun byName(name: String?): GlassTokens = ALL.firstOrNull { it.name == name } ?: OBSIDIAN
}

object GlassTheme {
    @Volatile var tokens: GlassTokens = GlassPresets.OBSIDIAN
    @Volatile var quality: GlassQuality = GlassQuality.MEDIUM

    fun dp(context: Context, value: Float): Int =
        (value * context.resources.displayMetrics.density).toInt()

    fun surfaceAlpha(): Float = when (quality) {
        GlassQuality.HIGH -> tokens.surfaceAlpha * 0.85f
        GlassQuality.MEDIUM -> tokens.surfaceAlpha
        GlassQuality.LOW -> minOf(0.92f, tokens.surfaceAlpha + 0.30f)
    }

    fun withAlpha(color: Int, alpha: Float): Int =
        Color.argb((alpha.coerceIn(0f, 1f) * 255).toInt(), Color.red(color), Color.green(color), Color.blue(color))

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
