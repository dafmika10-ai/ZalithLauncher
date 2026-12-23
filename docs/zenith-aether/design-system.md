# ZENITH AETHER — Liquid Glass Design System (spesifikasi)

Status: DESAIN/SPESIFIKASI, belum diimplementasikan. Semua nilai token di bawah adalah
nilai awal yang wajib diuji di perangkat (termasuk Huawei MatePad 11.5) sebelum diklaim final.

## Token

- Warna dasar: Obsidian `#0B0B10`, permukaan kaca putih alpha 0.08–0.16 (dark) /
  hitam alpha 0.04–0.08 (light), aksen Electric Violet `#8B5CF6`, Lavender `#C4B5FD`,
  teks utama `#F5F3FF` (dark) / `#17141F` (light), teks sekunder alpha 0.65.
- Transparansi kaca: panel 0.55–0.75, kartu 0.45–0.65, navigasi 0.50–0.70 (dapat diatur tema).
- Blur: radius latar 18–28dp untuk panel besar, 12–18dp kartu; hanya di permukaan yang
  memang di atas wallpaper/konten. Blur adalah peningkatan visual, bukan syarat fungsi.
- Border: 1dp putih alpha 0.18 (dark) dengan highlight atas alpha 0.35, sudut radius
  skala 12/16/20/28dp, bayangan lembut elevasi semu (offset y 8dp, blur 24dp, alpha 0.25).
- Tipografi: skala judul 28/22/18, isi 16/14, label 12; peran font diatur Font Center.
- Spasi: grid 4dp; padding kartu 16–20dp; target sentuh minimum 48dp.
- Gerak: durasi 180–320ms, spring untuk indikator navigasi, easing keluar lembut;
  hormati pengaturan kurangi animasi sistem.

## Komponen reusable

GlassCard, GlassButton, GlassIconButton, GlassDialog, GlassBottomSheet,
GlassNavigation, GlassToolbar, GlassSearchBar, GlassSwitch, GlassSlider, GlassTab,
GlassProgressBar, GlassMenu, GlassPopup, GlassNotification, GlassPanel.

Aturan bersama:
- Setiap komponen menerima token dari tema aktif; tidak ada warna hardcode di halaman.
- Keadaan wajib: normal, ditekan, fokus, nonaktif, loading (bila relevan), error (input).
- Teks selalu kontras terbaca di atas wallpaper terang maupun gelap: lapisan scrim
  otomatis bila luminansi latar tinggi.
- Ikon satu gaya (outline 1.8dp, sudut membulat), dapat diganti Icon Center.

## Fallback dan performa adaptif

- Tiga tingkat kualitas kaca: Tinggi (blur nyata), Sedang (blur lebih kecil / hanya
  panel besar), Rendah (tanpa blur, permukaan semi-opak + border + highlight).
- Pemilihan otomatis dari kemampuan perangkat + pengaturan manual di Settings >
  Appearance > Glass effects dan Performance > Blur quality.
- Blur tidak pernah dipaksakan di daftar panjang yang bergulir cepat; gunakan
  permukaan semi-opak di item daftar.
- Bila API blur tidak tersedia di versi Android/HarmonyOS perangkat, fallback Rendah
  dipakai tanpa mengubah tata letak.

## Status

- IMPLEMENTED: spesifikasi token dan daftar komponen ini.
- TESTED: belum ada (belum ada kode/perangkat).
- BLOCKED: implementasi menunggu build asli terverifikasi + audit stack UI upstream.
