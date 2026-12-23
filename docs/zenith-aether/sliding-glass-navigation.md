# ZENITH AETHER — Sliding Glass Navigation (spesifikasi implementasi)

Status: DESAIN/SPESIFIKASI siap dikodekan, belum diimplementasikan/diuji.

## Perilaku wajib

- Lima menu dalam satu wadah kaca melayang: Home | Library | Discover | Customize | Settings.
- Satu indikator kaca bergerak di belakang menu aktif; perpindahan memakai spring
  dengan sedikit elastic (overshoot kecil), highlight mengikuti posisi indikator.
- Mendukung tap dan swipe horizontal pada wadah; swipe halaman dan indikator sinkron
  dua arah (menggeser halaman menggerakkan indikator, mengetuk menu menggeser halaman).
- Portrait: wadah di bawah, lebar mengikuti layar dengan margin. Landscape/tablet:
  wadah dapat di bawah tengah atau sisi (rail) sesuai pengaturan dan lebar layar.
- Indikator tidak pernah lepas dari menu aktif setelah animasi selesai, rotasi,
  atau perubahan ukuran jendela.

## Pengaturan kustomisasi

Posisi (bawah/kiri/kanan), ukuran wadah, tinggi, lebar, transparansi, intensitas blur,
kecepatan animasi (pengali spring), bentuk sudut (radius), ukuran ikon, tampil/sembunyi
label, jarak antar-menu. Semua tersimpan di personalisasi dan diterapkan langsung
dengan pratinjau.

## Spesifikasi implementasi (Compose; sesuaikan bila audit UI upstream berkata lain)

- State: `selectedIndex` (sumber kebenaran tunggal), `pagerState` bila halaman memakai
  pager, `indicatorOffset` turunan dari posisi halaman (fraksi) agar swipe dan tap
  memakai jalur animasi yang sama.
- Animasi: `animateFloatAsState`/`Animatable` dengan `spring(dampingRatio≈0.75,
  stiffness≈380)` dikali pengaturan kecepatan; indikator digambar sebagai lapisan kaca
  (permukaan lebih terang + border highlight) yang bergeser dengan `offset`/`graphicsLayer`.
- Gesture: tap per item; drag horizontal pada wadah memetakan ke fraksi halaman;
  lepas drag menempel (snap) ke menu terdekat. Jangan merebut gesture gulir vertikal konten.
- Tata letak: wadah mengukur lebar item sama rata; label boleh hilang pada lebar sempit
  (ikon saja) tanpa mengubah urutan menu.
- Aksesibilitas: setiap menu tombol dengan label semantik, keadaan terpilih terbaca
  pembaca layar, target sentuh ≥48dp, fokus keyboard/D-pad terlihat, animasi dikurangi
  bila sistem meminta.

## Kriteria selesai saat implementasi nanti

1. Tap dan swipe berpindah 5 menu, indikator selalu sinkron, tanpa lompatan.
2. Rotasi portrait/landscape dan resize tablet mempertahankan menu aktif + posisi indikator.
3. Semua pengaturan kustomisasi mengubah tampilan nyata dan tersimpan setelah restart.
4. Kualitas kaca Rendah (tanpa blur) tetap terbaca dan indikator tetap terlihat.
5. Build Actions hijau; uji perangkat MatePad dicatat terpisah, tidak diklaim dari emulator.

## Status

- IMPLEMENTED: spesifikasi ini. TESTED: belum. BLOCKED: kode menunggu fondasi build + audit UI upstream.
