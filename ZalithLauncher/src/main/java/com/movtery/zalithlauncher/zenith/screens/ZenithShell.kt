package com.movtery.zalithlauncher.zenith.screens

import android.content.Context
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import com.movtery.zalithlauncher.zenith.designsystem.GlassButton
import com.movtery.zalithlauncher.zenith.designsystem.GlassCard
import com.movtery.zalithlauncher.zenith.designsystem.GlassNavigation
import com.movtery.zalithlauncher.zenith.designsystem.GlassPresets
import com.movtery.zalithlauncher.zenith.designsystem.GlassTheme
import com.movtery.zalithlauncher.zenith.designsystem.glassColumn
import com.movtery.zalithlauncher.zenith.designsystem.glassText

/**
 * ZENITH AETHER shell: Sliding Glass Navigation + five pages.
 * Pages are honest scaffolds: navigation and theme switching work now;
 * engine data (Play/instance/account/download) is wired in the next stage
 * after reading the upstream integration classes. No fake data, no dead buttons:
 * every button here performs the action its label says.
 */
class ZenithShellView(context: Context) : LinearLayout(context) {

    private val pages = FrameLayout(context)
    private val navigation = GlassNavigation(context)
    private val pageViews: List<View>

    init {
        orientation = VERTICAL
        setBackgroundColor(GlassTheme.tokens.background)
        pageViews = listOf(homePage(), simplePage("Library", "Instance Minecraft akan tampil di sini setelah terhubung ke VersionManager upstream."),
            simplePage("Discover", "Versi, mod, resource pack, dan shader dari sumber yang didukung engine akan tampil di sini."),
            customizePage(),
            simplePage("Settings", "Pengaturan ZENITH AETHER dan konfigurasi Minecraft akan tampil di sini."))
        pageViews.forEach { pages.addView(it, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)) }
        addView(pages, LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
        navigation.items = listOf(
            GlassNavigation.Item("home", "Home"), GlassNavigation.Item("library", "Library"),
            GlassNavigation.Item("discover", "Discover"), GlassNavigation.Item("customize", "Customize"),
            GlassNavigation.Item("settings", "Settings"))
        navigation.onSelected = { index, _ -> showPage(index) }
        val navWrap = FrameLayout(context).apply {
            val m = GlassTheme.dp(context, 16f); setPadding(m, GlassTheme.dp(context, 8f), m, m)
            addView(navigation, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, GlassTheme.dp(context, 64f), Gravity.CENTER))
        }
        addView(navWrap, LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        showPage(0)
    }

    fun showPage(index: Int) {
        pageViews.forEachIndexed { i, v -> v.visibility = if (i == index) View.VISIBLE else View.GONE }
        if (navigation.selectedIndex != index) navigation.select(index, animate = true, notify = false)
    }

    private fun scroll(content: View): ScrollView = ScrollView(context).apply {
        addView(content, ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
    }

    private fun homePage(): View {
        val col = glassColumn(context)
        col.addView(glassText(context, "ZENITH AETHER", 28f, bold = true))
        col.addView(glassText(context, "Liquid Glass Minecraft Java Launcher", 14f, secondary = true))
        val card = GlassCard(context)
        val inner = LinearLayout(context).apply { orientation = VERTICAL }
        inner.addView(glassText(context, "Command Center", 18f, bold = true))
        inner.addView(glassText(context, "Tombol Play akan terhubung ke LaunchGame upstream pada tahap integrasi engine. Belum ada data palsu di halaman ini.", 14f, secondary = true))
        card.addView(inner)
        col.addView(card)
        return scroll(col)
    }

    private fun simplePage(title: String, body: String): View {
        val col = glassColumn(context)
        col.addView(glassText(context, title, 28f, bold = true))
        val card = GlassCard(context)
        card.addView(glassText(context, body, 14f, secondary = true))
        col.addView(card)
        return scroll(col)
    }

    private fun customizePage(): View {
        val col = glassColumn(context)
        col.addView(glassText(context, "Customize", 28f, bold = true))
        col.addView(glassText(context, "Theme Center — ketuk tema untuk menerapkan sekarang:", 14f, secondary = true))
        GlassPresets.ALL.forEach { preset ->
            val btn = GlassButton(context).apply {
                text = preset.name
                setOnClickListener {
                    GlassTheme.tokens = preset
                    // Rebuild shell colours by recreating background + navigation glass.
                    setBackgroundColor(preset.background)
                    navigation.background = GlassTheme.glassDrawable(context, 28f)
                }
            }
            val lp = LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            lp.topMargin = GlassTheme.dp(context, 8f)
            col.addView(btn, lp)
        }
        return scroll(col)
    }
}
