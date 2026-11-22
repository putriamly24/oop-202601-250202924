# Catatan Minggu 06: UML dan SOLID

## Yang saya kerjakan
Saya membuat Class Diagram `(class.mmd)` berdasarkan kode program yang sudah dibuat, meliputi atribut, method, tipe data, visibility, relasi, multiplicity, dan paket. Saya juga membuat Sequence Diagram (`sequence.mmd`) untuk proses pengajuan peminjaman dengan skenario bentrok dan tidak bentrok. Selain itu, saya membuat penjelasan prinsip SOLID pada file `solid.md`. Saya juga melengkapi `LayananDenda` agar penerapan prinsip DIP dapat terlihat dalam kode.

## Keputusan desain
Saya menerapkan tiga prinsip SOLID, yaitu OCP melalui `AturanDenda`, `DendaFlat`, dan `DendaProgresif`; DIP melalui `LayananDenda` yang menerima `AturanDenda` melalui konstruktor; serta LSP melalui Aset dan subclass `Ruang`, `Laptop`, dan `AlatLab`.

Pada diagram, `KatalogAset` dan `JadwalPeminjaman` menggunakan relasi aggregation karena objek yang dimasukkan dibuat dari luar. Sementara itu, hubungan Peminjaman dengan Aset dan `Peminjam` menggunakan association biasa.

## Kendala
Saya masih kesulitan memahami materi minggu 6, terutama dalam membuat Class Diagram dan Sequence Diagram agar sesuai dengan kode program, serta membedakan aggregation, composition, dan association. Saya juga sempat mengalami error saat menjalankan tes. Setelah memeriksa log, ternyata error berasal dari tes minggu 7, 9, dan 10 yang belum dikerjakan. Setelah menjalankan tes khusus minggu 6, hasilnya BUILD SUCCESS.
## Penggunaan AI
- Alat yang dipakai: ChatGPT
- Bagian yang dibantu AI: Membantu memahami pembuatan diagram UML dan mencari penyebab error saat menjalankan tes.
- Prompt utama: 
 1.  Bantu saya memahami cara membuat Class Diagram dan Sequence Diagram berdasarkan kode program yang sudah saya buat.
 2.  Menjelaskan penyebab error dari hasil log `mvn test` berikut dan bantu saya memahami cara mengatasinya.
- Yang saya ubah atau tolak dari saran AI, dan alasannya:Saya menyesuaikan diagram dengan kode program yang sudah dibuat agar atribut, method, dan relasinya sesuai dengan implementasi sebenarnya.
- Satu hal yang saya pahami lebih baik sekarang:Saya lebih memahami cara menggambarkan hubungan antarclass menggunakan UML dan penerapan beberapa prinsip SOLID dalam program.

## Hasil Pengujian

```
PS D:\code\oop-202601-250202924> mvn -B -ntp test "-Dgroups=week6"
[INFO] Scanning for projects...
[INFO] Loaded 24575 auto-discovered prefixes for remote repository central (prefixes-central.txt)
[INFO] ------------------------------------------------------------------------
[INFO] Reactor Build Order:
[INFO] 
[INFO] Aset-Pinjam (OOP 202601)                                           [pom]
[INFO] Aset-Pinjam Core (minggu 1-11)                                     [jar]
[INFO] Aset-Pinjam API (minggu 12-15)                                     [jar]
[INFO] 
[INFO] --------------------< id.ac.upb:asetpinjam-parent >---------------------
[INFO] Building Aset-Pinjam (OOP 202601) 0.1.0                            [1/3]
[INFO]   from pom.xml
[INFO] --------------------------------[ pom ]---------------------------------
[INFO] 
[INFO] ---------------------< id.ac.upb:asetpinjam-core >----------------------
[INFO] Building Aset-Pinjam Core (minggu 1-11) 0.1.0                      [2/3]
[INFO]   from core\pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] Loaded 64 auto-discovered prefixes for remote repository apache.snapshots (prefixes-apache.snapshots.txt)
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ asetpinjam-core ---
[INFO] Copying 0 resource from src\main\resources to target\classes
[INFO] Copying 1 resource from src\main\resources to target\classes
[INFO] 
[INFO] --- compiler:3.14.1:compile (default-compile) @ asetpinjam-core ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ asetpinjam-core ---
[INFO] skip non existing resourceDirectory D:\code\oop-202601-250202924\core\src\test\resources
[INFO] 
[INFO] --- compiler:3.14.1:testCompile (default-testCompile) @ asetpinjam-core ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- surefire:3.5.6:test (default-test) @ asetpinjam-core ---
[INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running id.ac.upb.asetpinjam.Minggu06DokumenTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.151 s -- in id.ac.upb.asetpinjam.Minggu06DokumenTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] 
[INFO] ----------------------< id.ac.upb:asetpinjam-api >----------------------
[INFO] Building Aset-Pinjam API (minggu 12-15) 0.1.0                      [3/3]
[INFO]   from api\pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ asetpinjam-api ---
[INFO] Copying 1 resource from src\main\resources to target\classes
[INFO] Copying 0 resource from src\main\resources to target\classes
[INFO] 
[INFO] --- compiler:3.14.1:compile (default-compile) @ asetpinjam-api ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ asetpinjam-api ---
[INFO] skip non existing resourceDirectory D:\code\oop-202601-250202924\api\src\test\resources
[INFO] 
[INFO] --- compiler:3.14.1:testCompile (default-testCompile) @ asetpinjam-api ---
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- surefire:3.5.6:test (default-test) @ asetpinjam-api ---
[INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 0, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] Reactor Summary for Aset-Pinjam (OOP 202601) 0.1.0:
[INFO] 
[INFO] Aset-Pinjam (OOP 202601) ........................... SUCCESS [  0.006 s]
[INFO] Aset-Pinjam Core (minggu 1-11) ..................... SUCCESS [  4.077 s]
[INFO] Aset-Pinjam API (minggu 12-15) ..................... SUCCESS [  4.831 s]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  9.745 s
[INFO] Finished at: 2026-11-23T01:02:35+07:00
[INFO] ------------------------------------------------------------------------
```