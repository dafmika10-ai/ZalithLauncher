# ZENITH AETHER — Audit Stack UI Upstream (read-only, 2026-12-23)

Sumber: fork dafmika10-ai/ZalithLauncher branch zenith-aether-ui, dibaca lewat GitHub
connector (get_file_contents). Clone lokal tidak dieksekusi/diproses.

## Terbukti
- Framework UI: Android View system + ViewBinding (`viewBinding = true`), Material
  Components 1.12.0, AppCompat DayNight. TIDAK ada dependensi/plugin Jetpack Compose.
  Dependensi UI lain: ViewPager2 1.1.0-beta01, DrawerLayout, ConstraintLayout,
  Flexbox, Glide, DslTabLayout, PowerSpinner.
- Activity (AndroidManifest): SplashActivity (launcher, sensorLandscape),
  LauncherActivity (UI launcher utama), MainActivity (:game, proses game),
  JavaGUILauncherActivity (:gui_installer), CustomControlsActivity,
  MissingStorageActivity, ErrorActivity/ShowErrorActivity. Application:
  net.kdt.pojavlaunch.PojavApplication, proses :launcher.
- Navigasi upstream: Fragment-based di com.movtery.zalithlauncher.ui.fragment
  (Account, Download, DownloadMod, InstallGame, Mods, Settings, VersionManager,
  VersionSelector, VersionsList, Files, About, CustomBackground, dll) dengan
  BaseFragment/FragmentWithAnim. Tidak ada NavHost Compose.
- Theme upstream: @style/AppTheme parent Theme.AppCompat.DayNight.NoActionBar,
  fullscreen, warna dari res/values/colors.xml.
- Titik integrasi terbukti ada (nama package/file):
  Play/launch: com.movtery.zalithlauncher.launch (LaunchGame.kt, LaunchArgs.kt);
  instance/versi: ui.fragment VersionManager/VersionSelector/VersionsList +
  feature.version; akun: AccountFragment + feature.accounts/login;
  download: DownloadFragment/DownloadModFragment/InstallGameFragment +
  feature.download/mod; konfigurasi: setting (AllSettings, Settings) +
  VersionConfigFragment + SettingsFragment.
- Package: com.movtery.zalithlauncher (ui/activity/fragment/dialog/layout/
  subassembly/view, feature, launch, setting, task, utils) dan warisan
  net.kdt.pojavlaunch (engine Pojav: authenticator, modloaders, multirt, prefs,
  services, tasks).
- Build: AGP 8.2.2, Kotlin 2.0.21, minSdk 26, target/compileSdk 34, NDK 25.2,
  applicationId com.movtery.zalithlauncher (debug suffix .debug).

## Keputusan Phase 3
Design System Liquid Glass diimplementasikan dalam View system (Kotlin custom
views) di package com.movtery.zalithlauncher.zenith.designsystem, memakai hanya
dependensi yang sudah ada (Material untuk BottomSheetDialog). Compose tidak
dipaksakan karena akan menambah stack baru dan risiko build. Blur latar nyata
tidak tersedia di View system tanpa library tambahan; kualitas kaca
Tinggi/Sedang/Rendah mengatur alpha permukaan + border + highlight (fallback
jujur, dicatat sebagai batasan).

## Belum terbukti
Isi class LaunchGame/AccountFragment/dll (tanda tangan fungsi integrasi),
alur persis LauncherActivity memasang fragment, dan perilaku runtime di
perangkat. Wajib dibaca sebelum menyambungkan halaman ZENITH ke engine.
