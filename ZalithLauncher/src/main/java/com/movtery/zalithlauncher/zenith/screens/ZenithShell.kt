package com.movtery.zalithlauncher.zenith.screens

import android.content.Context
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.Typeface
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.movtery.zalithlauncher.event.single.RefreshVersionsEvent
import com.movtery.zalithlauncher.feature.accounts.AccountsManager
import com.movtery.zalithlauncher.feature.version.VersionsManager
import com.movtery.zalithlauncher.ui.fragment.AccountFragment
import com.movtery.zalithlauncher.ui.fragment.DownloadFragment
import com.movtery.zalithlauncher.ui.fragment.DownloadModFragment
import com.movtery.zalithlauncher.ui.fragment.ModsFragment
import com.movtery.zalithlauncher.ui.fragment.SettingsFragment
import com.movtery.zalithlauncher.ui.fragment.VersionManagerFragment
import com.movtery.zalithlauncher.zenith.designsystem.GlassButton
import com.movtery.zalithlauncher.zenith.designsystem.GlassCard
import com.movtery.zalithlauncher.zenith.designsystem.GlassNavigation
import com.movtery.zalithlauncher.zenith.designsystem.GlassPresets
import com.movtery.zalithlauncher.zenith.designsystem.GlassQuality
import com.movtery.zalithlauncher.zenith.designsystem.GlassTheme
import com.movtery.zalithlauncher.zenith.designsystem.ZenithPrefs
import com.movtery.zalithlauncher.zenith.designsystem.glassColumn
import com.movtery.zalithlauncher.zenith.designsystem.glassText
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode
import java.io.File

/** Host (ZenithActivity) bridges to upstream LauncherActivity flows. */
interface ZenithHost {
    fun launchGame()
    fun openUpstream(fragmentClass: Class<out Fragment>, tag: String)
    fun pickWallpaper()
    fun closeShell()
}

/**
 * ZENITH AETHER shell: Sliding Glass Navigation + five pages wired to the
 * real Zalith engine where a safe public API is proven:
 * Play -> LaunchGameEvent (upstream checks account/version/renderer),
 * Library -> VersionsManager list + saveCurrentVersion,
 * Discover/Settings/Account -> upstream fragments via AddFragmentEvent.
 * No fake data; every button performs its labelled action. GPL v3.
 */
class ZenithShellView(context: Context, private val host: ZenithHost) : FrameLayout(context) {

    private val wallpaper = ImageView(context).apply { scaleType = ImageView.ScaleType.CENTER_CROP }
    private val content = LinearLayout(context).apply { orientation = LinearLayout.VERTICAL }
    private val pages = FrameLayout(context)
    private val navigation = GlassNavigation(context)
    private var pageViews: List<View> = emptyList()
    private var libraryList: LinearLayout? = null
    private var currentIndex = 0

    init {
        ZenithPrefs.load(context)
        addView(wallpaper, LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT))
        addView(content, LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT))
        content.addView(pages, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
        navigation.items = listOf(
            GlassNavigation.Item("home", "Home"), GlassNavigation.Item("library", "Library"),
            GlassNavigation.Item("discover", "Discover"), GlassNavigation.Item("customize", "Customize"),
            GlassNavigation.Item("settings", "Settings"))
        navigation.onSelected = { index, _ -> showPage(index) }
        val navWrap = FrameLayout(context).apply {
            val m = GlassTheme.dp(context, 16f)
            setPadding(m, GlassTheme.dp(context, 8f), m, m)
            addView(navigation, LayoutParams(LayoutParams.MATCH_PARENT, GlassTheme.dp(context, 64f), Gravity.CENTER))
        }
        content.addView(navWrap, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        rebuild()
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        if (!EventBus.getDefault().isRegistered(this)) EventBus.getDefault().register(this)
    }

    override fun onDetachedFromWindow() {
        if (EventBus.getDefault().isRegistered(this)) EventBus.getDefault().unregister(this)
        super.onDetachedFromWindow()
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun onRefreshVersions(event: RefreshVersionsEvent) {
        if (event.mode == RefreshVersionsEvent.MODE.END) renderLibrary()
    }

    fun rebuild() {
        setBackgroundColor(GlassTheme.tokens.background)
        applyWallpaper()
        navigation.showLabels = ZenithPrefs.showNavLabels
        navigation.background = GlassTheme.glassDrawable(context, 28f)
        pages.removeAllViews()
        pageViews = listOf(homePage(), libraryPage(), discoverPage(), customizePage(), settingsPage())
        pageViews.forEach {
            applyTypography(it)
            pages.addView(it, LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT))
        }
        showPage(currentIndex)
    }

    private fun applyWallpaper() {
        val path = ZenithPrefs.wallpaperPath
        val bmp = if (path != null && File(path).exists())
            runCatching { BitmapFactory.decodeFile(path) }.getOrNull() else null
        if (bmp != null) { wallpaper.setImageBitmap(bmp); wallpaper.visibility = VISIBLE }
        else { wallpaper.setImageDrawable(null); wallpaper.visibility = GONE }
    }

    private fun applyTypography(view: View) {
        if (view is TextView) {
            val bold = view.typeface?.style?.and(Typeface.BOLD) != 0
            view.typeface = ZenithPrefs.typeface(bold)
            view.setTextSize(TypedValue.COMPLEX_UNIT_PX, view.textSize * ZenithPrefs.fontScale)
        }
        if (view is ViewGroup) for (i in 0 until view.childCount) applyTypography(view.getChildAt(i))
    }

    fun showPage(index: Int) {
        currentIndex = index
        pageViews.forEachIndexed { i, v -> v.visibility = if (i == index) VISIBLE else GONE }
        if (navigation.selectedIndex != index) navigation.select(index, animate = true, notify = false)
        if (index == 1) { VersionsManager.refresh("ZenithAether"); renderLibrary() }
    }

    private fun scroll(content: View): ScrollView = ScrollView(context).apply {
        (content as? View)?.setBackgroundColor(Color.TRANSPARENT)
        addView(content, ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
    }

    private fun button(label: String, accent: Boolean = false, action: () -> Unit): GlassButton =
        GlassButton(context).apply {
            text = label; this.accent = accent
            setOnClickListener { action() }
            layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
                .apply { topMargin = GlassTheme.dp(context, 8f) }
        }

    private fun card(title: String, body: String): GlassCard {
        val card = GlassCard(context)
        val inner = LinearLayout(context).apply { orientation = VERTICAL }
        inner.addView(glassText(context, title, 18f, bold = true))
        inner.addView(glassText(context, body, 14f, secondary = true))
        card.addView(inner)
        card.layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            .apply { topMargin = GlassTheme.dp(context, 8f) }
        return card
    }

    private fun homePage(): View {
        val col = glassColumn(context)
        col.addView(glassText(context, "ZENITH AETHER", 28f, bold = true))
        col.addView(glassText(context, "Liquid Glass Minecraft Java Launcher", 14f, secondary = true))
        val account = runCatching { AccountsManager.currentAccount }.getOrNull()
        val version = runCatching { VersionsManager.getCurrentVersion() }.getOrNull()
        col.addView(card("Command Center",
            "Akun aktif: ${account?.username ?: "belum ada akun"}\n" +
            "Versi terpilih: ${version?.getVersionName() ?: "belum ada versi terpilih"}"))
        col.addView(button("▶  Play", accent = true) { host.launchGame() })
        col.addView(button("Kelola Akun") { host.openUpstream(AccountFragment::class.java, AccountFragment.TAG) })
        col.addView(button("Kelola Versi") { host.openUpstream(VersionManagerFragment::class.java, "VersionManagerFragment") })
        col.addView(button("Kembali ke UI Zalith") { host.closeShell() })
        return scroll(col)
    }

    private fun libraryPage(): View {
        val col = glassColumn(context)
        col.addView(glassText(context, "Library", 28f, bold = true))
        col.addView(glassText(context, "Instance/versi nyata dari VersionsManager. Ketuk untuk menjadikannya versi terpilih.", 14f, secondary = true))
        libraryList = LinearLayout(context).apply { orientation = VERTICAL }
        col.addView(libraryList)
        col.addView(button("Muat Ulang Daftar") { VersionsManager.refresh("ZenithAether"); renderLibrary() })
        col.addView(button("Buka Version Manager Zalith") {
            host.openUpstream(VersionManagerFragment::class.java, "VersionManagerFragment")
        })
        return scroll(col)
    }

    private fun renderLibrary() {
        val list = libraryList ?: return
        list.removeAllViews()
        val versions = runCatching { VersionsManager.getVersions() }.getOrDefault(emptyList())
        val current = runCatching { VersionsManager.getCurrentVersion()?.getVersionName() }.getOrNull()
        if (versions.isEmpty()) {
            list.addView(card("Belum ada versi", "Belum ada instance terpasang, atau daftar masih dimuat. Unduh versi lewat Discover."))
            return
        }
        versions.forEach { version ->
            val name = version.getVersionName()
            list.addView(button(if (name == current) "● $name (terpilih)" else name) {
                VersionsManager.saveCurrentVersion(name)
                Toast.makeText(context, "Versi terpilih: $name", Toast.LENGTH_SHORT).show()
                renderLibrary()
            })
        }
    }

    private fun discoverPage(): View {
        val col = glassColumn(context)
        col.addView(glassText(context, "Discover", 28f, bold = true))
        col.addView(glassText(context, "Konten dari sumber yang didukung engine Zalith, dibuka di halaman upstream aslinya.", 14f, secondary = true))
        col.addView(button("Unduh Versi Minecraft", accent = true) {
            host.openUpstream(DownloadFragment::class.java, DownloadFragment.TAG)
        })
        col.addView(button("Unduh Mod / Modpack") {
            host.openUpstream(DownloadModFragment::class.java, "DownloadModFragment")
        })
        col.addView(button("Kelola Mod Terpasang") {
            host.openUpstream(ModsFragment::class.java, "ModsFragment")
        })
        return scroll(col)
    }

    private fun customizePage(): View {
        val col = glassColumn(context)
        col.addView(glassText(context, "Customize", 28f, bold = true))
        col.addView(glassText(context, "Theme Center (${GlassPresets.ALL.size} tema) — pilihan tersimpan otomatis:", 14f, secondary = true))
        GlassPresets.ALL.forEach { preset ->
            col.addView(button(if (preset.name == GlassTheme.tokens.name) "● ${preset.name}" else preset.name) {
                GlassTheme.tokens = preset; ZenithPrefs.save(context); rebuild()
            })
        }
        col.addView(glassText(context, "Kualitas kaca:", 16f, bold = true))
        GlassQuality.values().forEach { q ->
            col.addView(button(if (q == GlassTheme.quality) "● $q" else q.name) {
                GlassTheme.quality = q; ZenithPrefs.save(context); rebuild()
            })
        }
        col.addView(glassText(context, "Font Center:", 16f, bold = true))
        listOf("sans" to "Sans", "serif" to "Serif", "monospace" to "Monospace").forEach { (id, label) ->
            col.addView(button(if (ZenithPrefs.fontFamily == id) "● $label" else label) {
                ZenithPrefs.fontFamily = id; ZenithPrefs.save(context); rebuild()
            })
        }
        col.addView(button("Ukuran Font: ${(ZenithPrefs.fontScale * 100).toInt()}%  (ketuk untuk naik)") {
            ZenithPrefs.fontScale = if (ZenithPrefs.fontScale >= 1.30f) 0.85f else ZenithPrefs.fontScale + 0.05f
            ZenithPrefs.save(context); rebuild()
        })
        col.addView(glassText(context, "Wallpaper & Ikon Navigasi:", 16f, bold = true))
        col.addView(button("Impor Wallpaper dari Perangkat") { host.pickWallpaper() })
        col.addView(button("Hapus Wallpaper") {
            ZenithPrefs.wallpaperPath?.let { runCatching { File(it).delete() } }
            ZenithPrefs.wallpaperPath = null; ZenithPrefs.save(context); rebuild()
        })
        col.addView(button(if (ZenithPrefs.showNavLabels) "Label Navigasi: Tampil" else "Label Navigasi: Sembunyi") {
            ZenithPrefs.showNavLabels = !ZenithPrefs.showNavLabels; ZenithPrefs.save(context); rebuild()
        })
        return scroll(col)
    }

    private fun settingsPage(): View {
        val col = glassColumn(context)
        col.addView(glassText(context, "Settings", 28f, bold = true))
        col.addView(card("ZENITH AETHER",
            "Tema: ${GlassTheme.tokens.name} • Kualitas kaca: ${GlassTheme.quality}\n" +
            "Engine: Zalith Launcher asli (GPL v3), UI lama tetap dapat diakses."))
        col.addView(button("Pengaturan Minecraft (Zalith)", accent = true) {
            host.openUpstream(SettingsFragment::class.java, SettingsFragment.TAG)
        })
        col.addView(button("Akun") { host.openUpstream(AccountFragment::class.java, AccountFragment.TAG) })
        col.addView(button("Kembali ke UI Zalith") { host.closeShell() })
        return scroll(col)
    }
}
