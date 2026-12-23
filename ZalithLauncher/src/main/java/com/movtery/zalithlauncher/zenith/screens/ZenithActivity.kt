package com.movtery.zalithlauncher.zenith.screens

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.movtery.zalithlauncher.event.single.LaunchGameEvent
import com.movtery.zalithlauncher.event.value.AddFragmentEvent
import com.movtery.zalithlauncher.zenith.designsystem.ZenithPrefs
import org.greenrobot.eventbus.EventBus
import java.io.File

/**
 * ZENITH AETHER entry activity. The upstream LauncherActivity and its UI stay
 * untouched as fallback; this shell only posts the same events upstream uses
 * (LaunchGameEvent / AddFragmentEvent) after returning to LauncherActivity,
 * so all upstream checks (account, version, renderer, progress) still run.
 */
class ZenithActivity : AppCompatActivity(), ZenithHost {

    private lateinit var shell: ZenithShellView
    private val handler = Handler(Looper.getMainLooper())

    private val wallpaperPicker = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri == null) return@registerForActivityResult
        runCatching {
            val dest = File(filesDir, "zenith_wallpaper.img")
            contentResolver.openInputStream(uri)?.use { input ->
                dest.outputStream().use { input.copyTo(it) }
            } ?: error("stream kosong")
            ZenithPrefs.wallpaperPath = dest.absolutePath
            ZenithPrefs.save(this)
            shell.rebuild()
            Toast.makeText(this, "Wallpaper diterapkan", Toast.LENGTH_SHORT).show()
        }.onFailure {
            Toast.makeText(this, "Gagal mengimpor wallpaper: ${it.message}", Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ZenithPrefs.load(this)
        shell = ZenithShellView(this, this)
        setContentView(shell)
    }

    override fun launchGame() {
        finish()
        handler.postDelayed({ EventBus.getDefault().post(LaunchGameEvent()) }, 350)
    }

    override fun openUpstream(fragmentClass: Class<out Fragment>, tag: String) {
        finish()
        handler.postDelayed({
            EventBus.getDefault().post(AddFragmentEvent(fragmentClass, tag, null, null))
        }, 350)
    }

    private val fontPicker = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@registerForActivityResult
        runCatching {
            val dest = File(filesDir, "zenith_font.bin")
            contentResolver.openInputStream(uri)?.use { input ->
                dest.outputStream().use { input.copyTo(it) }
            } ?: error("stream kosong")
            // Validate it really is a font file before applying.
            val tf = android.graphics.Typeface.createFromFile(dest)
            require(tf != null && tf != android.graphics.Typeface.DEFAULT) { "bukan file font TTF/OTF valid" }
            ZenithPrefs.customFontPath = dest.absolutePath
            ZenithPrefs.save(this); shell.rebuild()
            Toast.makeText(this, "Font impor diterapkan", Toast.LENGTH_SHORT).show()
        }.onFailure { Toast.makeText(this, "Gagal mengimpor font: ${it.message}", Toast.LENGTH_LONG).show() }
    }

    private val themeExport = registerForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri == null) return@registerForActivityResult
        runCatching {
            contentResolver.openOutputStream(uri)?.use {
                it.write(ZenithPrefs.themeToJson().toByteArray())
            } ?: error("stream kosong")
            Toast.makeText(this, "Tema diekspor", Toast.LENGTH_SHORT).show()
        }.onFailure { Toast.makeText(this, "Gagal ekspor tema: ${it.message}", Toast.LENGTH_LONG).show() }
    }

    private val themeImport = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@registerForActivityResult
        runCatching {
            val json = contentResolver.openInputStream(uri)?.bufferedReader()?.readText()
                ?: error("stream kosong")
            val tokens = ZenithPrefs.themeFromJson(json) ?: error("JSON tema tidak valid")
            com.movtery.zalithlauncher.zenith.designsystem.GlassTheme.tokens = tokens
            ZenithPrefs.customThemeJson = json; ZenithPrefs.save(this); shell.rebuild()
            Toast.makeText(this, "Tema impor diterapkan: ${tokens.name}", Toast.LENGTH_SHORT).show()
        }.onFailure { Toast.makeText(this, "Gagal impor tema: ${it.message}", Toast.LENGTH_LONG).show() }
    }

    override fun pickWallpaper() = wallpaperPicker.launch("image/*")
    override fun pickFont() = fontPicker.launch(arrayOf("font/ttf", "font/otf", "application/x-font-ttf", "application/octet-stream"))
    override fun exportTheme() = themeExport.launch("zenith-aether-theme.json")
    override fun importTheme() = themeImport.launch(arrayOf("application/json", "text/plain"))

    override fun closeShell() = finish()
}
