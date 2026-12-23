# ZENITH AETHER — Architecture (Phase 2, spesifikasi)

Status: DESAIN/SPESIFIKASI. Belum ada implementasi UI. Ditulis paralel saat build APK debug
Zalith asli berjalan di GitHub Actions (branch `zenith-aether`, commit pemicu 32f323e).
Dokumen ini di branch `zenith-aether-ui`, folder `docs/zenith-aether/`. Branch `main` dan
`zenith-aether` tidak diubah.

## 1. Struktur Zalith yang terbukti (dibaca read-only via GitHub, 2026-12-23)

- Repository fork: `dafmika10-ai/ZalithLauncher`, fork dari `ZalithLauncher/ZalithLauncher`,
  lisensi **GNU GPL v3** (file `LICENSE` di root).
- Modul Gradle (`settings.gradle.kts`): `:ZalithLauncher` (aplikasi) dan `:jre_lwjgl3glfw`
  (JRE/LWJGL-GLFW). Repository dependensi: google(), mavenCentral(), jitpack.
- Root `build.gradle.kts`: Android Gradle Plugin 8.2.2, plugin StringFog 5.2.0.
- `ZalithLauncher/build.gradle.kts`: plugin Kotlin Android **2.0.21**, namespace dan
  applicationId `com.movtery.zalithlauncher`, compileSdk 34, **minSdk 26, targetSdk 34**,
  multiDex aktif, nama/versi launcher dari `gradle.properties`
  (`launcher_app_name`, `launcher_name`, `launcher_version_code`, `launcher_version_name`).
- Build type debug: applicationIdSuffix `.debug`, signing `customDebug` memakai
  `debug.keystore` di repo. Build type release memakai `movtery-key.jks` + password dari
  environment `MOVTERY_KEYSTORE_PASSWORD` (secret upstream; TIDAK dipakai/dimiliki kita).
- CurseForge API key dari environment `CURSEFORGE_API_KEY` atau file `curseforge_key.txt`;
  tanpa key, API CurseForge dinonaktifkan dan build tetap jalan (terbukti dari kode build).
- `ZalithLauncher/src/main/` berisi: `AndroidManifest.xml`, `assets/`, `java/`, `jni/`,
  `jniLibs/`, `res/`. Ada kode native (jni) dan library biner pra-bangun di `libs/`.
- Workflow upstream `.github/workflows/android.yml`: job BuildDebug (branch selain main /
  pull request), JDK 17 Temurin, `./gradlew jre_lwjgl3glfw:build` lalu
  `./gradlew ZalithLauncher:assembleDebug -Darch=<arch>`, artifact APK debug.
- `gradle/libs.versions.toml` TIDAK ada (dependensi dideklarasikan di build.gradle.kts).

BELUM TERBUKTI (belum dibaca, jangan diasumsikan):
- Apakah UI upstream memakai Jetpack Compose, View/XML, atau campuran.
- Package/class persis untuk Play/launch, instance, akun, download, konfigurasi.
- Struktur state management dan persistensi upstream.
- Isi AndroidManifest (activity, permission, provider).
Semua itu wajib dibaca dari source di branch pengembangan sebelum kode UI ditulis.

## 2. Prinsip arsitektur ZENITH AETHER

1. Engine asli Zalith dipertahankan utuh. UI baru adalah lapisan di atas engine,
   bukan pengganti engine. Tidak ada fitur lama dihapus demi UI.
2. Perubahan sekecil mungkin pada kode upstream: utamakan file baru di package baru,
   titik sambung (hook) yang jelas, dan hindari mengubah logika launch/download/auth.
3. applicationId dipertahankan dulu (`com.movtery.zalithlauncher`, debug `.debug`) agar
   data pengguna dan storage provider tidak pecah. Nama tampilan diganti ZENITH AETHER
   lewat `launcher_app_name`/label. Keputusan ganti applicationId ditunda dan harus
   diuji dampaknya (update, data, provider authority) sebelum dilakukan.
4. GPL v3: distribusi APK modifikasi wajib menyertakan source modifikasi berlisensi
   sama dan atribusi upstream dipertahankan. Fork publik memenuhi jalur source ini.
5. Tanpa Google Mobile Services sebagai syarat; tanpa credential di repo/workflow.

## 3. Lapisan dan titik integrasi

- **Engine layer (upstream, tidak diubah perilakunya):** launch Minecraft Java, JRE,
  versi/assets, autentikasi Microsoft/offline sesuai dukungan Zalith, mod loader
  (Forge/Fabric/Quilt/NeoForge sesuai dukungan nyata), download manager, kontrol
  sentuh/keyboard/mouse, log/crash, konfigurasi JVM/RAM/resolusi/direktori.
- **Adapter layer (baru, tipis):** antarmuka Kotlin yang membungkus fungsi engine yang
  dibutuhkan UI: `LaunchGateway` (play instance terpilih), `InstanceGateway`
  (daftar/buat/hapus/rename/konfigurasi/default), `AccountGateway` (akun aktif,
  tambah/hapus/ganti, status auth — token tetap mekanisme upstream),
  `DownloadGateway` (status/antrean unduhan), `ConfigGateway` (Java/RAM/JVM/resolusi/
  direktori), `ContentGateway` (mod/resource/shader per instance, Discover legal).
  Setiap gateway memanggil API upstream apa adanya; bila API upstream belum terbukti
  ada, fitur ditandai BLOCKED, bukan dibuat palsu.
- **UI layer (baru):** Liquid Glass design system + Sliding Glass Navigation + halaman
  Home/Library/Discover/Customize/Settings. UI hanya membaca state dan mengirim intent
  ke adapter; tidak ada logika engine di composable/view.
- **Personalization layer (baru):** tema/font/wallpaper/icon/navigasi/widget/layout,
  persisten lokal, diterapkan app-wide lewat satu `ThemeState`/`PersonalizationState`.

## 4. Struktur package usulan (di dalam modul ZalithLauncher)

```
com.movtery.zalithlauncher
  ... (package upstream, tidak diubah)
  zenith/
    design/        token, Glass* components, tema
    navigation/    SlidingGlassNavigation, rute 5 menu
    home/ library/ discover/ customize/ settings/
    personalization/ theme, font, wallpaper, icon, widget
    adapter/       gateway ke engine upstream
    data/          persistensi personalisasi (DataStore/JSON file lokal)
```
Package baru di bawah namespace yang sama menghindari perubahan applicationId/namespace.

## 5. State management dan persistensi

- Satu state holder per halaman (ViewModel bila stack upstream mendukung; bila UI
  upstream bukan Compose, keputusan Compose-vs-View diambil setelah audit UI upstream
  dan dicatat — jangan memaksa migrasi besar sebelum build asli terbukti).
- Personalisasi: file JSON/DataStore lokal terpisah dari konfigurasi engine, skema
  berversi, ekspor/impor tema sebagai JSON. Tidak menyimpan password/token.
- Riwayat/aktivitas Home hanya dari data nyata engine (instance terakhir, unduhan);
  bila sumber data belum ada, widget disembunyikan, bukan diisi data palsu.

## 6. Strategi tidak merusak fitur lama

- Build asli tanpa modifikasi harus terbukti dulu (sedang berjalan di Actions).
- Setiap tahap UI: satu commit kecil di branch `zenith-aether-ui`, build Actions hijau,
  baru lanjut. Layar lama upstream tetap bisa diakses sampai penggantinya terbukti.
- Tombol Play selalu memanggil jalur launch upstream yang sama.
- Regresi yang wajib dicek tiap tahap: launch, instance, akun, download, konfigurasi.

## 7. Status

- IMPLEMENTED: dokumen arsitektur ini + branch `zenith-aether-ui`.
- TESTED: pembacaan struktur repo di atas (read-only).
- BLOCKED: implementasi UI sampai build APK asli terverifikasi dan audit UI upstream selesai.
