# Catatan Minggu 07: Koleksi

## Yang saya kerjakan
Saya mengerjakan empat method pada class JadwalPeminjaman, yaitu bentrok, semuaUrutMulai, perAset, dan hapus. Saya juga membuat tes tambahan di mahasiswa/BatasBentrokTest.java untuk menguji kondisi batas waktu peminjaman.
## Keputusan desain
Saya menetapkan bahwa peminjaman yang waktunya berurutan tanpa jeda tidak dianggap bentrok. Saya menggunakan `List` untuk menyimpan data, `Comparator` untuk mengurutkan data, dan `Map` untuk mengelompokkan peminjaman berdasarkan kode aset.

## Kendala
Saya sempat kesulitan menentukan kondisi waktu yang dianggap bentrok, terutama ketika waktu selesai sama dengan waktu mulai peminjaman berikutnya. Saya juga perlu memahami kembali penggunaan List dan Map.

## Penggunaan AI
- Alat yang dipakai: ChatGPT
- Bagian yang dibantu AI: Membantu menjelaskan logika perbandingan waktu pada method bentrok.
- Prompt utama: Meminta penjelasan tentang kondisi waktu peminjaman yang saling bertumpang tindih.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya tetap menggunakan keputusan sendiri bahwa peminjaman yang waktunya berurutan tanpa jeda tidak dianggap bentrok.
- Satu hal yang saya pahami lebih baik sekarang:Saya lebih memahami penggunaan List, Map, Comparator, dan cara menentukan batas waktu peminjaman.
