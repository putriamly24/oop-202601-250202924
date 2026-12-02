# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan
Saya membuat tiga exception, yaitu `PeminjamanBentrokException`, `KuotaHabisException`, dan `StatusTidakSahException`, dengan pesan yang jelas. Saya juga mengisi method `ubahStatus` pada class `Peminjaman` dan method `ajukan` pada `JadwalPeminjaman`. Selain itu, saya membuat tes tambahan di `mahasiswa/KeputusanMinggu09Test.java`.

## Keputusan desain
Saya memutuskan bahwa status `DIAJUKAN` tidak dihitung dalam kuota laptop, sedangkan `DITOLAK` dan `DIBATALKAN` tidak lagi menempati jadwal. Pemeriksaan dilakukan sebelum data diubah agar status dan jadwal tetap aman jika terjadi kesalahan. Keputusan ini dicatat di `docs/asumsi.md` (A-02 dan A-03). Kekurangannya, karena `DIAJUKAN` tidak dihitung, seseorang bisa mengajukan banyak laptop selama belum disetujui.

## Kendala
Saya sempat kesulitan memahami alur perpindahan status dan menentukan kapan exception harus digunakan.

## Penggunaan AI
- Alat yang dipakai: Claude.
- Bagian yang dibantu AI: Membantu memahami penggunaan exception, logika perpindahan status, dan memperbaiki kesalahan pada kode.
- Prompt utama: Meminta penjelasan mengenai cara kerja exception dan aturan perpindahan status peminjaman.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya menyesuaikan aturan kuota dan status jadwal dengan keputusan yang saya pilih, lalu mencatatnya di `asumsi.md`.
- Satu hal yang saya pahami lebih baik sekarang: Saya lebih memahami cara menggunakan exception untuk menangani kesalahan dan menjaga data agar tetap konsisten.

## Hasil Pengujian

```
PS D:\code\oop-202601-250202924> mvn -B -ntp test "-Dgroups=week9"
[INFO] Scanning for projects...
[INFO] Loaded 24712 auto-discovered prefixes for remote repository central (prefixes-central.txt)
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
[INFO] Running id.ac.upb.asetpinjam.Minggu09ExceptionTest
[INFO] Tests run: 9, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.168 s -- in id.ac.upb.asetpinjam.Minggu09ExceptionTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 9, Failures: 0, Errors: 0, Skipped: 0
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
[INFO] Aset-Pinjam (OOP 202601) ........................... SUCCESS [  0.005 s]
[INFO] Aset-Pinjam Core (minggu 1-11) ..................... SUCCESS [  3.471 s]
[INFO] Aset-Pinjam API (minggu 12-15) ..................... SUCCESS [  1.365 s]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  5.567 s
[INFO] Finished at: 2026-12-02T19:38:44+07:00
[INFO] ------------------------------------------------------------------------
```