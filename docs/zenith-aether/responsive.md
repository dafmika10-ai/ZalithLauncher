# ZENITH AETHER — Responsive Design (spesifikasi)

Status: DESAIN/SPESIFIKASI. Belum diuji di perangkat fisik mana pun, termasuk
Huawei MatePad 11.5 HarmonyOS 4.3.0. Tidak ada klaim kompatibilitas sebelum uji nyata.

## Breakpoint (lebar jendela, dp)

- < 600: ponsel. Satu kolom, Sliding Glass Navigation bawah, label boleh ikon saja.
- 600–839: ponsel landscape / tablet kecil. Dua kolom konten, navigasi bawah tengah
  atau rail kiri sesuai pengaturan.
- ≥ 840: tablet. Layout luas: sidebar/rail + konten multi-kolom (mis. Library grid,
  Home widget grid), bukan tampilan ponsel yang diperbesar. Navigasi kaca tetap
  proporsional dan dapat diposisikan bawah/kiri/kanan.
- Orientasi portrait dan landscape keduanya didukung di semua ukuran; rotasi
  mempertahankan halaman, menu aktif, dan state penting.

## Huawei MatePad 11.5 (HarmonyOS 4.3.0) — target uji utama

- Layout tablet ≥840dp di landscape, kolom adaptif di portrait.
- Tanpa ketergantungan Google Mobile Services untuk fungsi inti UI/personalisasi.
- Perhatikan: pembatasan background/baterai Huawei untuk unduhan, notifikasi,
  perilaku jendela mengambang/split-screen, dan ketersediaan API blur.
- Dialog terpusat dengan lebar maksimum; bottom sheet tidak menutupi seluruh layar
  tablet; target sentuh ≥48dp; teks dapat diperbesar mengikuti skala font sistem.

## Aturan umum

- Konten tidak terpotong pada density dan skala font berbeda; daftar/grid menyesuaikan
  jumlah kolom dari lebar, bukan model perangkat.
- Wallpaper dan blur diskalakan hemat memori; kualitas kaca adaptif (lihat design-system).
- Uji wajib nanti: ponsel portrait/landscape, tablet portrait/landscape, split-screen,
  skala font besar, kualitas kaca Rendah. Hasil dicatat per perangkat, tidak digeneralisasi.

## Status

- IMPLEMENTED: spesifikasi ini. TESTED: belum. BLOCKED: uji perangkat menunggu APK + MatePad kael.
