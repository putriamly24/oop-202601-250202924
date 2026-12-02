# Asumsi dan Keputusan Desain

## Aturan ambigu dari docs/aturan-bisnis.md

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: Tidak bentrok. Rentang diperlakukan setengah terbuka [mulai, selesai).
- Alasan: Aset bisa dipakai bergantian tanpa jeda, dan hanya tumpang tindih yang benar-benar menghalangi.
- Dampak ke kode: `JadwalPeminjaman.bentrok` memakai `baru.mulai < lama.selesai && lama.mulai < baru.selesai`.
- Tes yang membuktikan: `BatasBentrokTest.selesaiSamaDenganMulai`, `mulaiSamaDenganSelesaiTidakBentrok`, `tumpangTindihSatuJamTetapBentrok`.

## A-02: peminjaman DITOLAK atau DIBATALKAN masih menempati jadwal?
- Pertanyaan: Apakah peminjaman berstatus DITOLAK atau DIBATALKAN masih menempati jadwal?
- Keputusan: Tidak. DISETUJUI dan DIPINJAM tetap menempati jadwal.
- Alasan: Peminjaman yang ditolak atau batal tidak boleh memblokir peminjam lain.
- Dampak ke kode: `JadwalPeminjaman.bentrok` melewati peminjaman yang `menempatiJadwal()` bernilai false. `ajukan` memeriksa semuanya sebelum `tambah`, sehingga jadwal tetap utuh saat gagal.
- Tes yang membuktikan: `KeputusanMinggu09Test.ditolakTidakMenempatiJadwal`, `dibatalkanTidakMenempatiJadwal`, `disetujuiMasihMenempatiJadwal`.

## A-03: DIAJUKAN dihitung dalam kuota laptop?
- Pertanyaan: Apakah peminjaman berstatus DIAJUKAN dihitung dalam kuota laptop?
- Keputusan: Tidak. Kuota hanya menghitung DISETUJUI dan DIPINJAM.
- Alasan: Sesuai aturan bisnis nomor 5. Kekurangannya, seseorang bisa mengajukan banyak laptop selama belum disetujui.
- Dampak ke kode: `JadwalPeminjaman.laptopAktif` hanya menghitung status DISETUJUI dan DIPINJAM untuk jenis LAPTOP milik peminjam yang sama.
- Tes yang membuktikan: `KeputusanMinggu09Test.diajukanTidakDihitungDalamKuota`, `dipinjamDihitungDalamKuota`.

## Asumsi lain

- **Rumus denda progresif (`DendaProgresif`):** 7 hari pertama memakai tarif flat, hari ke-8 dan seterusnya dikenai 1,5x tarif flat. Alasannya sederhana, tidak pernah lebih murah dari flat, tidak turun saat hari bertambah, dan pada hari ke-30 lebih mahal dari flat. Kode: `DendaProgresif.hitung`.
