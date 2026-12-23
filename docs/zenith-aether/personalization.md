# ZENITH AETHER — Personalization Center (spesifikasi)

Status: DESAIN/SPESIFIKASI, belum diimplementasikan.

## Theme Center

Mode: Light, Dark, System, AMOLED, Custom. Tema diterapkan ke seluruh aplikasi
(token design-system), bukan hanya pratinjau. Pengguna dapat membuat, menyimpan,
mengedit, menghapus, mengimpor, dan mengekspor tema sebagai JSON berversi skema.
Nilai di bawah adalah preset awal; wajib diuji kontrasnya di perangkat.

| # | Nama | Utama | Sekunder | Background | Transparansi kaca | Blur dp | Accent | Teks | Border |
|---|---|---|---|---|---|---|---|---|---|
| 1 | Obsidian Violet | #8B5CF6 | #C4B5FD | #0B0B10 | 0.62 | 22 | #A78BFA | #F5F3FF | halus terang |
| 2 | Liquid Aurora | #22D3EE | #A5F3FC | #06121A | 0.58 | 26 | #67E8F9 | #ECFEFF | halus terang |
| 3 | Midnight Purple | #7C3AED | #DDD6FE | #120826 | 0.6 | 24 | #C4B5FD | #F5F3FF | halus terang |
| 4 | Arctic Silver | #94A3B8 | #E2E8F0 | #0F141B | 0.55 | 20 | #CBD5E1 | #F8FAFC | tipis perak |
| 5 | Ocean Deep | #0EA5E9 | #7DD3FC | #04121F | 0.6 | 24 | #38BDF8 | #F0F9FF | halus terang |
| 6 | Rose Quartz | #F472B6 | #FBCFE8 | #1B0A14 | 0.58 | 22 | #F9A8D4 | #FFF1F7 | halus terang |
| 7 | Emerald Night | #10B981 | #A7F3D0 | #04150F | 0.6 | 22 | #34D399 | #ECFDF5 | halus terang |
| 8 | Sunset Glow | #F97316 | #FDBA74 | #1C0E04 | 0.58 | 22 | #FB923C | #FFF7ED | halus terang |
| 9 | AMOLED Pure | #A78BFA | #EDE9FE | #000000 | 0.72 | 14 | #C4B5FD | #FFFFFF | tipis abu |
| 10 | Graphite Glass | #9CA3AF | #E5E7EB | #111113 | 0.6 | 18 | #D1D5DB | #FAFAFA | tipis abu |
| 11 | Nebula Drift | #6366F1 | #C7D2FE | #0A0A24 | 0.57 | 26 | #818CF8 | #EEF2FF | halus terang |
| 12 | Sakura Mist | #FB7185 | #FFE4E6 | #1F0B12 | 0.56 | 24 | #FDA4AF | #FFF1F2 | halus terang |
| 13 | Forest Glass | #22C55E | #BBF7D0 | #06170C | 0.6 | 20 | #4ADE80 | #F0FDF4 | halus terang |
| 14 | Golden Hour | #F59E0B | #FDE68A | #1A1204 | 0.58 | 22 | #FBBF24 | #FFFBEB | halus terang |
| 15 | Crimson Dusk | #EF4444 | #FECACA | #1C0505 | 0.6 | 22 | #F87171 | #FEF2F2 | halus terang |
| 16 | Ice Crystal | #38BDF8 | #E0F2FE | #07141D | 0.52 | 28 | #7DD3FC | #F0F9FF | tipis es |
| 17 | Lavender Haze | #A78BFA | #EDE9FE | #14101F | 0.55 | 26 | #C4B5FD | #FAF5FF | halus terang |
| 18 | Mint Frost | #2DD4BF | #CCFBF1 | #041614 | 0.56 | 24 | #5EEAD4 | #F0FDFA | halus terang |
| 19 | Royal Indigo | #4F46E5 | #C7D2FE | #0B0B2A | 0.62 | 22 | #818CF8 | #EEF2FF | halus terang |
| 20 | Peach Sorbet | #FB923C | #FFEDD5 | #1E1006 | 0.56 | 24 | #FDBA74 | #FFF7ED | halus terang |
| 21 | Monochrome | #E5E7EB | #9CA3AF | #0A0A0A | 0.64 | 16 | #FFFFFF | #FAFAFA | tipis abu |
| 22 | Cyber Lime | #84CC16 | #D9F99D | #0E1604 | 0.6 | 20 | #A3E635 | #F7FEE7 | halus terang |
| 23 | Deep Sea Violet | #6D28D9 | #67E8F9 | #07051A | 0.59 | 25 | #22D3EE | #F5F3FF | halus terang |
| 24 | Pearl Light | #8B5CF6 | #C4B5FD | #F4F1FA | 0.7 | 24 | #7C3AED | #17141F | tipis gelap |
| 25 | Snow Glass | #0EA5E9 | #BAE6FD | #F2F7FB | 0.68 | 26 | #0284C7 | #0C1A24 | tipis gelap |
| 26 | Blush Light | #EC4899 | #FBCFE8 | #FBF2F7 | 0.68 | 24 | #DB2777 | #241019 | tipis gelap |

Total preset: 26 (memenuhi minimal 25). Dynamic Album/Wallpaper Theme:
warna aksen diturunkan dari wallpaper aktif dengan batas kontras teks minimum;
bila penurunan warna gagal, kembali ke preset aktif.

## Font Center

- Font bawaan aplikasi + font sistem; impor TTF/OTF dari perangkat (disalin ke
  penyimpanan internal aplikasi, divalidasi dapat dimuat, gagal impor dilaporkan).
- Pratinjau langsung; ukuran, ketebalan, letter spacing, line height.
- Peran terpisah: judul, navigasi, konten, angka/informasi. Diterapkan konsisten app-wide.
- Lisensi font impor adalah tanggung jawab pengguna; aplikasi tidak membagikan font impor.

## Wallpaper Center

- Wallpaper bawaan, impor gambar dari perangkat, pratinjau, blur, transparansi,
  posisi/fokus gambar; wallpaper berbeda per halaman bila arsitektur halaman memungkinkan.
- Gambar besar diskalakan hemat memori; kegagalan muat kembali ke background tema.

## Icon Center

- Pilihan ikon aplikasi (activity-alias bila terbukti aman di perangkat), ikon navigasi,
  ikon menu, gaya ikon (outline/filled/rounded); impor ikon bila teknis memungkinkan
  (validasi format/ukuran, fallback ikon bawaan).

## Persistensi dan keamanan

- Semua personalisasi lokal, skema berversi, ekspor/impor JSON tanpa credential.
- Reset personalisasi tidak menyentuh data engine/instance/akun.

## Status

- IMPLEMENTED: spesifikasi + 26 preset di atas. TESTED: belum.
- BLOCKED: kode menunggu fondasi build + audit UI upstream.
