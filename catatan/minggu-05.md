# Catatan Minggu 05: Abstraction

## Yang saya kerjakan
Saya menjadikan `Aset` kelas `abstract` dan membuat `hitungDenda(int)` menjadi method abstrak, sehingga Ruang, Laptop, dan AlatLab wajib menghitung dendanya sendiri. Saya mengisi `bisaDipinjam()` supaya hanya bernilai true jika status TERSEDIA dan kondisi bukan RUSAK_BERAT. Saya juga mengimplementasikan interface `AturanDenda` lewat `DendaFlat` (memakai `aset.hitungDenda(hari)`) dan `DendaProgresif`.

## Keputusan desain
Rumus `DendaProgresif`: 7 hari pertama memakai tarif flat, hari ke-8 dan seterusnya dikenai 1,5x tarif flat. Alasannya, rumus ini sederhana, tidak pernah lebih murah dari flat, tidak pernah turun saat hari bertambah, dan pada hari ke-30 lebih mahal dari flat. Keputusan ini juga saya catat di `docs/asumsi.md`. Setelah `Aset` menjadi abstrak, subclass tidak bisa lagi memanggil `super.hitungDenda(...)`, jadi masing-masing subclass menghitung sendiri: hari x tarif varian x multiplier jenisnya (1x, 2x, 4x), lengkap dengan validasi hari negatif.

## Kendala
Build sempat gagal dengan beberapa masalah. Pertama, setelah `Aset` menjadi abstrak, `hitungDenda` di dalamnya tidak punya isi lagi, sehingga `AlatLab` tidak bisa memanggil `super.hitungDenda(...)` (error "abstract method cannot be accessed directly"). Begitu juga `Ruang` dan `Laptop`, yang tidak boleh lagi memakai `super`. Saya mengganti panggilan `super` itu dengan rumus langsung di tiap subclass: hari x tarif varian x multiplier jenisnya, lengkap dengan validasi hari negatif. Kedua, saya salah mengetik `IllegalArgumenException` di `AlatLab` (kurang huruf t). Saya memperbaikinya dengan membaca pesan error baris demi baris, memperbaiki kode yang salah, dan menjalankan ulang tes sampai BUILD SUCCESS.

## Penggunaan AI
- Alat yang dipakai: ChatGPT.
- Bagian yang dibantu AI: Memahami pesan eror komplikasi Maven, mencari penyebab kesalahan pada kode, dan menyesuaikan implementasi subclass setelah kelas Aset dirubah menjadi abstrak.
- Prompt utama: Bantu saya memahami materi abstraction, menjelaskan fungsi kode, serta mengatasi error dan menyesuaikan program sesuai ketentuan tugas minggu ke-5.
- Yang saya ubah atau tolak dari saran AI, dan alasannya:Saya memeriksa kembali saran yang diberikan dengan menyesuaikannya terhadap struktur project dan ketentuan tugas. Saya juga memperbaiki sendiri kesalahan penempatan kode pada file yang tidak sesuai.
- Satu hal yang saya pahami lebih baik sekarang: Saya memahami bahwa kelas abstrak mewajibkan subclass mengimplementasikan method abstrak. Saya juga memahami bahwa interface dapat memisahkan aturan perhitungan denda sehingga implementasinya bisa digunakan secara bergantian.