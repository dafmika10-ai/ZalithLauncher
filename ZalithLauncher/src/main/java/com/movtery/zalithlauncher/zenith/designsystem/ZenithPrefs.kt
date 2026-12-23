package com.movtery.zalithlauncher.zenith.designsystem

import android.content.Context
import android.graphics.Typeface
import org.json.JSONObject
import java.io.File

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
    var customFontPath: String? = null   // imported TTF/OTF copied internally
    var customThemeJson: String? = null  // imported theme JSON (overrides preset)
    var wallpaperAlpha: Float = 1.0f
    var navHeightDp: Int = 64
    var widgetOrder: String = "account,version,play,actions"
    var hiddenWidgets: String = ""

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
        customFontPath = p.getString("custom_font", null)
        customThemeJson = p.getString("custom_theme", null)
        wallpaperAlpha = p.getFloat("wallpaper_alpha", 1.0f).coerceIn(0.2f, 1.0f)
        navHeightDp = p.getInt("nav_height", 64).coerceIn(52, 84)
        widgetOrder = p.getString("widget_order", widgetOrder) ?: widgetOrder
        hiddenWidgets = p.getString("hidden_widgets", "") ?: ""
        GlassTheme.tokens = customThemeJson?.let { themeFromJson(it) } ?: GlassPresets.byName(themeName)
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
            .putString("custom_font", customFontPath)
            .putString("custom_theme", customThemeJson)
            .putFloat("wallpaper_alpha", wallpaperAlpha)
            .putInt("nav_height", navHeightDp)
            .putString("widget_order", widgetOrder)
            .putString("hidden_widgets", hiddenWidgets)
            .apply()
        themeName = GlassTheme.tokens.name
        quality = GlassTheme.quality
    }

    fun themeToJson(): String {
        val t = GlassTheme.tokens
        fun hex(c: Int) = String.format("#%06X", 0xFFFFFF and c)
        return JSONObject().put("name", t.name).put("background", hex(t.background))
            .put("surfaceAlpha", t.surfaceAlpha.toDouble()).put("accent", hex(t.accent))
            .put("accentSoft", hex(t.accentSoft)).put("textPrimary", hex(t.textPrimary))
            .put("textSecondary", hex(t.textSecondary)).put("borderAlpha", t.borderAlpha.toDouble())
            .put("cornerRadiusDp", t.cornerRadiusDp.toDouble()).put("dark", t.dark).toString(2)
    }

    fun themeFromJson(json: String): GlassTokens? = runCatching {
        val o = JSONObject(json)
        fun c(k: String) = android.graphics.Color.parseColor(o.getString(k))
        GlassTokens(o.optString("name", "Tema Impor"), c("background"),
            o.optDouble("surfaceAlpha", 0.6).toFloat().coerceIn(0.2f, 0.95f), c("accent"),
            c("accentSoft"), c("textPrimary"), c("textSecondary"),
            o.optDouble("borderAlpha", 0.2).toFloat().coerceIn(0f, 0.6f),
            o.optDouble("cornerRadiusDp", 20.0).toFloat().coerceIn(0f, 40f),
            o.optBoolean("dark", true))
    }.getOrNull()

    fun typeface(bold: Boolean): Typeface {
        customFontPath?.let { path ->
            if (File(path).exists()) runCatching { Typeface.createFromFile(path) }.getOrNull()?.let {
                return if (bold) Typeface.create(it, Typeface.BOLD) else it
            }
        }
        val base = when (fontFamily) {
            "serif" -> Typeface.SERIF
            "monospace" -> Typeface.MONOSPACE
            else -> Typeface.SANS_SERIF
        }
        return if (bold) Typeface.create(base, Typeface.BOLD) else base
    }
}
