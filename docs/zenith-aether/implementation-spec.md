# ZENITH AETHER — Implementation Specification Phase 3–9

Status: SPESIFIKASI. Urutan ini dimulai setelah build APK debug Zalith asli di
GitHub Actions terverifikasi berhasil (artifact ada). Selama build belum terbukti,
implementasi source BLOCKED; dokumen Phase 2 berjalan paralel di branch zenith-aether-ui.

## Phase 3 — Design System
- Audit stack UI upstream dari source (Compose/View) dan catat keputusan.
- Implementasikan token + komponen Glass* (design-system.md) di package zenith/design.
- Selesai bila: komponen tampil di layar uji internal, kualitas kaca Tinggi/Sedang/Rendah
  bekerja, build Actions hijau. Pengujian: screenshot/emulator bila ada + build.

## Phase 4 — Main Application
- Sliding Glass Navigation (sliding-glass-navigation.md), Home, Library, Discover,
  Customize, Settings terhubung adapter engine. Play memanggil launch upstream.
- Selesai bila: 5 halaman nyata tanpa tombol mati/data palsu, instance dapat diluncurkan
  dari Library/Home, build hijau. Fitur tanpa API upstream ditandai BLOCKED, disembunyikan.

## Phase 5 — Personalization
- Theme Center 26 preset + custom/impor/ekspor, Font/Wallpaper/Icon Center,
  kustomisasi navigasi/widget/layout (personalization.md).
- Selesai bila: tema/font/wallpaper berubah app-wide dan tersimpan setelah restart.

## Phase 6 — Advanced Features
- Mod/Resource Pack/Shader Center per instance, Account Center, Download Center,
  Notification Center, Backup/Restore, Diagnostics/Crash viewer, Search, Favorites,
  Quick Actions/Shortcuts, update checker sumber tepercaya.
- Selesai bila: tiap fitur bekerja di direktori/data yang benar atau BLOCKED beralasan.

## Phase 7 — Engine Integration penuh
- Verifikasi Play, instance, autentikasi, download, konfigurasi Minecraft dari UI baru;
  layar lama upstream dipensiunkan hanya setelah pengganti terbukti.
- Selesai bila: regresi launch/instance/akun/download/konfigurasi lulus di build Actions
  dan uji perangkat kael (login Microsoft oleh kael sendiri di aplikasi).

## Phase 8 — Testing
- Build, compile/runtime error, navigasi, halaman, tema, personalisasi, fungsi launcher,
  layout tablet, performa/blur adaptif, aksesibilitas. Peluncuran Minecraft hanya diuji
  bila lingkungan/perangkat memungkinkan; selain itu BLOCKED jujur.

## Phase 9 — Finalization
- Optimasi, rapikan kode, dokumentasi lengkap (plan/architecture/design-system/
  task-list/implementation-status/changelog/testing-report/build-instructions),
  APK final (+AAB bila memungkinkan), instruksi instalasi, kepatuhan GPL v3
  (source modifikasi tersedia, atribusi dipertahankan).

## Risiko utama

- Stack UI upstream belum terbukti; migrasi UI besar berisiko merusak engine.
- Signing release upstream memakai keystore+secret milik upstream; rilis ZENITH AETHER
  memerlukan keputusan signing kael sendiri (jangan pakai key upstream, jangan kirim
  keystore/password lewat chat).
- CurseForge API tanpa key dinonaktifkan upstream; Discover menyesuaikan sumber legal nyata.
- HarmonyOS/Huawei: blur, background unduhan, split-screen belum teruji.

## Status

- IMPLEMENTED: spesifikasi urutan ini. TESTED: belum.
- BLOCKED: Phase 3+ sampai build asli terverifikasi.
