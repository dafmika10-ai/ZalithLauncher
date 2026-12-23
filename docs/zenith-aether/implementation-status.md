# ZENITH AETHER — Implementation Status

Tanggal status: 2026-12-23

## Ringkasan

Pengembangan berhenti pada tahap verifikasi aman sebelum build. Pemeriksaan risiko eksekusi lingkungan kembali terpicu ketika hasil pemeriksaan repository Zalith Launcher diterima. Sistem tidak menamai satu file tertentu sebagai penyebab. Karena itu isi repository tidak dijalankan, dibangun, diuji, dipasang, dimodifikasi, atau diproses lebih lanjut di lingkungan ini. Tidak ada mekanisme keamanan yang dilewati, dinonaktifkan, atau diabaikan.

## Yang terverifikasi secara read-only

- Clone lokal berada di `~/workspace/zenith-aether/`.
- Remote yang tercatat adalah repository resmi yang diberikan kael: `https://github.com/ZalithLauncher/ZalithLauncher`.
- Branch lokal: `main`.
- Commit teratas yang tercatat sebelum penghentian: `ed8a5c873b25f19d08aef5bdfc1084fd9aff836c`.
- Lisensi proyek: GNU GPL v3. Distribusi APK modifikasi mewajibkan source modifikasi disediakan dengan lisensi yang sama dan atribusi dipertahankan.
- Modul teratas: `ZalithLauncher` dan `jre_lwjgl3glfw`, dengan Gradle wrapper.
- Pembacaan teks biasa menunjukkan proyek Android native/Kotlin, minSdk 26, targetSdk 34, compileSdk 34, NDK build, serta sejumlah library biner pra-bangun (`.jar`/`.aar`) dan keystore di dalam repository. Keberadaan artefak pra-bangun dan kode native adalah konteks risiko eksekusi pihak ketiga, tetapi sistem tidak menyatakan artefak mana yang memicu pemeriksaan; penyebab spesifik per file karena itu BELUM TERBUKTI dan tidak diklaim.
- README upstream menyatakan Zalith adalah launcher Minecraft: Java Edition untuk Android berbasis PojavLauncher, dengan manajemen versi/direktori, renderer plugin, unduhan mod/modpack/resource pack/save/shader, tema terang/gelap, dan file manager bawaan.

## Status per tahap

- Phase 1 audit: SEBAGIAN — struktur teratas, lisensi, SDK, dan gambaran fitur README terbaca; audit fitur penuh dari source BELUM selesai karena pemrosesan source terhalang.
- Build APK asli Zalith: BLOCKED — belum dijalankan.
- Phase 2–9 implementasi ZENITH AETHER: BLOCKED — belum dimulai.
- APK/AAB ZENITH AETHER: BELUM ADA.
- Uji Huawei MatePad 11.5 / HarmonyOS 4.3.0: BELUM DILAKUKAN.
- Peluncuran Minecraft: BELUM DIUJI.

## Penyebab hambatan

Hambatan berasal dari kebijakan pemeriksaan risiko eksekusi lingkungan terhadap konten repository pihak ketiga yang belum tepercaya, bukan dari kegagalan compile dan bukan dari lisensi GPL v3. Menjalankan Gradle, git lanjutan di dalam repo, instalasi toolchain berdasarkan isi proyek, atau modifikasi source termasuk pemrosesan yang terhalang sampai ada persetujuan eksplisit untuk tetap memproses konten tersebut, atau sampai build dilakukan di lingkungan lain yang kael kendalikan.

## Solusi yang tersedia

1. Kael memberi persetujuan eksplisit, dengan kata-kata jelas, untuk tetap memproses dan membangun source Zalith Launcher ini di lingkungan Alder meskipun pemeriksaan risiko eksekusi gagal. Ini bukan menonaktifkan pemeriksaan; ini keputusan pemilik proyek untuk menerima pemrosesan konten tersebut.
2. Build di GitHub Actions pada fork/repository milik kael (mis. akun dafmika10-ai), sehingga eksekusi terjadi di infrastruktur GitHub atas kendali kael; Alder menyiapkan workflow dan memeriksa log/artefak hasil.
3. Kael menyediakan arsip source rilis resmi bertanda tangan/checksum terverifikasi dari upstream untuk diverifikasi ulang.

## Langkah lanjut setelah hambatan teratasi

Audit Phase 1 penuh, build APK asli tanpa modifikasi sebagai bukti fondasi, verifikasi package/ukuran/ABI/tanda tangan, lalu implementasi berurutan Liquid Glass, Sliding Glass Navigation, halaman utama terhubung engine, personalisasi, pengujian, dokumentasi, dan APK final. Progres di atas dipakai agar clone dan temuan awal tidak diulang.

## Phase 2 Architecture (2026-12-23, paralel saat build Actions berjalan)
- Branch `zenith-aether-ui` dibuat dari `zenith-aether`; main dan zenith-aether tidak diubah.
- Dokumen spesifikasi: architecture, design-system, sliding-glass-navigation,
  personalization (26 preset tema), responsive, implementation-spec.
- Status: DESAIN/SPESIFIKASI selesai; implementasi UI BLOCKED sampai build APK asli
  terverifikasi + audit stack UI upstream. Belum ada komponen yang berfungsi/diuji.

## Phase 3 + navigasi (2026-12-23)
- Audit UI upstream read-only: View system+ViewBinding+Material, BUKAN Compose.
  Detail: docs-phase2/upstream-ui-audit.md, juga di branch docs/zenith-aether/.
- Phase 3 commit 63cae0c di zenith-aether-ui: GlassTheme (10 preset, kualitas
  kaca), GlassCard/Panel/Button/IconButton/SearchBar/Switch/Slider/ProgressBar,
  GlassDialog/BottomSheet, GlassNavigation sliding spring tap+swipe.
  Package com.movtery.zalithlauncher.zenith.designsystem, tanpa dependensi baru.
- Shell commit e68b56b: ZenithShellView 5 halaman + navigasi, Customize ganti
  tema berfungsi; halaman lain scaffold jujur belum terhubung engine.
- IMPLEMENTED: kode di atas. TESTED: belum (BuildDebug Actions terpicu tiap
  commit, hasil belum terlihat). BLOCKED: integrasi engine, blur latar nyata,
  uji perangkat.

## Phase 4 integrasi bertahap (2026-12-23, branch zenith-aether-ui)
- API integrasi terbukti dari source: LaunchGame.preLaunch(context, Version);
  jalur Play resmi upstream = EventBus LaunchGameEvent ditangani
  LauncherActivity (cek progress/akun/versi/renderer lalu preLaunch);
  AddFragmentEvent(fragmentClass, tag, bundle, callback) membuka Fragment
  upstream; VersionsManager.getVersions()/getCurrentVersion()/
  saveCurrentVersion(name)/refresh(tag) + RefreshVersionsEvent;
  AccountsManager.currentAccount (MinecraftAccount.username), allAccounts.
- Commit 55740cd: GlassPresets diperluas 26 tema + ZenithPrefs
  (SharedPreferences zenith_aether_prefs: tema, kualitas kaca, font
  family/scale, wallpaper, label navigasi) — pilihan Customize tersimpan.
- Commit eac1ca5: ZenithShellView terhubung nyata — Home akun+versi nyata,
  Play via LaunchGameEvent, Library daftar VersionsManager + pilih versi,
  Discover Download/DownloadMod/Mods upstream, Settings/Account upstream,
  Customize 26 tema/kualitas/font/wallpaper impor/label navigasi;
  ZenithActivity host (picker wallpaper, posting event setelah kembali ke
  LauncherActivity).
- Commit 1a2fd60: ZenithActivity terdaftar di Manifest; tombol entry
  ZENITH melayang di LauncherActivity, UI upstream tetap fallback utuh.
- IMPLEMENTED: kode di atas. TESTED: belum — BuildDebug Actions terpicu
  tiap commit, hasil belum terlihat; jangan klaim hijau. BLOCKED: blur
  latar nyata (View system), ikon aplikasi activity-alias, uji perangkat
  MatePad/HarmonyOS, verifikasi runtime Play/fragment di perangkat.
