package com.movtery.zalithlauncher.zenith.designsystem

import android.content.Context
import android.graphics.Typeface

/**
 * ZENITH AETHER personalization persistence (local only, no credentials).
 * Stored in its own SharedPreferences file so upstream settings/engine data
 * are never touched. Resetting this never affects instances or accounts.
 */
object ZenithPrefs {
    private const val FILE = "zenith_aether_prefs"
    private fun prefs(context: Context) =
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    var themeName: String? = null
    var quality: GlassQuality = GlassQuality.MEDIUM
    var fontFamily: String = "sans"      // sans | serif | monospace
    var fontScale: Float = 1.0f          // 0.85 .. 1.30
    var wallpaperPath: String? = null    // internal file copied by ZenithActivity
    var showNavLabels: Boolean = true
    var navStyle: String = "glass"       // glass | accent (icon/label emphasis)

    fun load(context: Context) {
        val p = prefs(context)
        themeName = p.getString("theme", null)
        quality = runCatching { GlassQuality.valueOf(p.getString("quality", "MEDIUM")!!) }
            .getOrDefault(GlassQuality.MEDIUM)
        fontFamily = p.getString("font_family", "sans") ?: "sans"
        fontScale = p.getFloat("font_scale", 1.0f).coerceIn(0.85f, 1.30f)
        wallpaperPath = p.getString("wallpaper", null)
        showNavLabels = p.getBoolean("nav_labels", true)
        navStyle = p.getString("nav_style", "glass") ?: "glass"
        GlassTheme.tokens = GlassPresets.byName(themeName)
        GlassTheme.quality = quality
    }

    fun save(context: Context) {
        prefs(context).edit()
            .putString("theme", GlassTheme.tokens.name)
            .putString("quality", GlassTheme.quality.name)
            .putString("font_family", fontFamily)
            .putFloat("font_scale", fontScale)
            .putString("wallpaper", wallpaperPath)
            .putBoolean("nav_labels", showNavLabels)
            .putString("nav_style", navStyle)
            .apply()
        themeName = GlassTheme.tokens.name
        quality = GlassTheme.quality
    }

    fun typeface(bold: Boolean): Typeface {
        val base = when (fontFamily) {
            "serif" -> Typeface.SERIF
            "monospace" -> Typeface.MONOSPACE
            else -> Typeface.SANS_SERIF
        }
        return if (bold) Typeface.create(base, Typeface.BOLD) else base
    }
}
