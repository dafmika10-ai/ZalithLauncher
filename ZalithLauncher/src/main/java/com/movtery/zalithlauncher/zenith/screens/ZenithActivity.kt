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

    override fun pickWallpaper() = wallpaperPicker.launch("image/*")

    override fun closeShell() = finish()
}
