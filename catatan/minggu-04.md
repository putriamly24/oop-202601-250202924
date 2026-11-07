# Catatan Minggu 04: Polymorphism

## Yang saya kerjakan   
Pada minggu ini, saya mengerjakan penerapan polymorphism pada sistem Aset-Pinjem. Saya menambahkan method `hitunganDenda(int)` pada class `Aset` dan melakukan overriding pada class `Ruang`, `Laptop`, dan `AlatLab`.

Perhitungan denda disesuaikan dengan jenis aset. Saya juga membuat method `cari()` pada class `KatalogAset`, yaitu pencarian berdasarkan nama serta pencarian berdasarkan nama dan jenis aset.

## Keputusan desain
Saya menggunakan `super.hitungDenda()` pada class turunan agar perhitungan dasar dan validasi hari keterlambatan tetap dilakukan di class `Aset`. Dengan begitu, kode tidak perlu ditulis berulang kali. Pada pencarian aset, saya menggunakan `toLowerCase()` supaya pencarian tidak membedakan huruf besar dan kecil.

## Kendala
Saat mengerjakan tugas, saya sempat mengalami beberapa kesalahan kode, seperti kurung kurawal yang kurang, bagian `getJenis()` yang hilang, dan perhitungan denda `Laptop` yang belum sesuai. Saya memperbaikinya dengan memeriksa kembali kode dan pesan error, kemudian menjalankan pengujian ulang sampai berhasil.

## Penggunaan AI
- Alat yang dipakai: ChatGPT
- Bagian yang dibantu AI: Memahami penerapan overriding dan overloading, memeriksa kode pada class `Aset`, `Ruang`, `Laptop`, `AlatLab`, dan K`atalogAset`, serta membantu membaca pesan error.
- kPrompt utama: Meminta bantuan untuk memeriksa apakah kode sudah sesuai dengan instruksi dosen, menjelaskan penyebab error, dan memperbaiki kode yang belum benar.
- Yang saya ubah atau tolak d ari saran AI, dan alasannya: Saya menyesuaikan kode dengan ketentuan tugas, termasuk memperbaiki perhitungan denda `Laptop` dan merapikan kembali kode `Ruang`.
- Satu hal yang saya pahami lebih baik sekarang: Saya lebih memahami perbedaan overriding dan overloading serta cara menghitung denda berdasarkan jenis aset.
