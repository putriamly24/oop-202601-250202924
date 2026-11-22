# Catatan Minggu 06: UML dan SOLID

## Yang saya kerjakan
Saya membuat Class Diagram (class.mmd) berdasarkan kode program yang sudah dibuat, meliputi atribut, method, tipe data, visibility, relasi, multiplicity, dan paket. Saya juga membuat Sequence Diagram (sequence.mmd) untuk proses pengajuan peminjaman dengan skenario bentrok dan tidak bentrok. Selain itu, saya membuat penjelasan prinsip SOLID pada file solid.md. Saya juga melengkapi LayananDenda agar penerapan prinsip DIP dapat terlihat dalam kode.

## Keputusan desain
Saya menerapkan tiga prinsip SOLID, yaitu OCP melalui AturanDenda, DendaFlat, dan DendaProgresif; DIP melalui LayananDenda yang menerima AturanDenda melalui konstruktor; serta LSP melalui Aset dan subclass Ruang, Laptop, dan AlatLab.

Pada diagram, KatalogAset dan JadwalPeminjaman menggunakan relasi aggregation karena objek yang dimasukkan dibuat dari luar. Sementara itu, hubungan Peminjaman dengan Aset dan Peminjam menggunakan association biasa.

## Kendala
Saya masih kesulitan memahami materi minggu 6, terutama dalam membuat Class Diagram dan Sequence Diagram agar sesuai dengan kode program, serta membedakan aggregation, composition, dan association. Saya juga sempat mengalami error saat menjalankan tes. Setelah memeriksa log, ternyata error berasal dari tes minggu 7, 9, dan 10 yang belum dikerjakan. Setelah menjalankan tes khusus minggu 6, hasilnya BUILD SUCCESS.
## Penggunaan AI
- Alat yang dipakai: ChatGPT
- Bagian yang dibantu AI: Membantu memahami pembuatan diagram UML dan mencari penyebab error saat menjalankan tes.
- Prompt utama: 
- Bantu saya memahami cara membuat Class Diagram dan Sequence Diagram berdasarkan kode program yang sudah saya buat.
- Menjelaskan penyebab error dari hasil log mvn test berikut dan bantu saya memahami cara mengatasinya.
- Yang saya ubah atau tolak dari saran AI, dan alasannya:Saya menyesuaikan diagram dengan kode program yang sudah dibuat agar atribut, method, dan relasinya sesuai dengan implementasi sebenarnya.
- Satu hal yang saya pahami lebih baik sekarang:Saya lebih memahami cara menggambarkan hubungan antarclass menggunakan UML dan penerapan beberapa prinsip SOLID dalam program.
