# SOLID pada Aset-Pinjam

## 1. Open/Closed Principle (OCP): AturanDenda, DendaFlat, DendaProgresif

Aturan denda baru bisa ditambahkan dengan membuat kelas baru yang
mengimplementasikan interface `AturanDenda`, tanpa mengubah `Aset`, `Ruang`,
`Laptop`, `AlatLab`, atau kelas lain yang memakai aturan denda. Sistem terbuka
untuk perluasan, tetapi kode lama tertutup untuk perubahan.

```java
public class DendaFlat implements AturanDenda {
    @Override
    public long hitung(Aset aset, int hariTerlambat) {
        return aset.hitungDenda(hariTerlambat);
    }
}
```

Alasan: `DendaFlat` dan `DendaProgresif` berbeda cara menghitung, tetapi
keduanya bisa dipakai lewat tipe yang sama, yaitu `AturanDenda`.

## 2. Dependency Inversion Principle (DIP): LayananDenda

`LayananDenda` tidak membuat `DendaFlat` atau `DendaProgresif` sendiri. Ia
menerima `AturanDenda` (interface) lewat konstruktor, sehingga bergantung pada
abstraksi, bukan kelas konkret.

```java
public LayananDenda(AturanDenda aturan) {
    if (aturan == null) {
        throw new IllegalArgumentException("Aturan denda tidak boleh null");
    }
    this.aturan = aturan;
}

public long hitung(Aset aset, int hariTerlambat) {
    return aturan.hitung(aset, hariTerlambat);
}
```

Alasan: saat pengujian, `LayananDenda` bisa diberi aturan palsu yang hasilnya
sudah pasti, jadi kelas ini bisa diuji tanpa bergantung pada rumus asli. Itu
yang membuat DIP meningkatkan testability.

## 3. Liskov Substitution Principle (LSP): Aset dan subclass-nya

`Ruang`, `Laptop`, dan `AlatLab` bisa dipakai di mana pun `Aset` diharapkan
tanpa merusak perilaku program. Ketiganya mematuhi kontrak yang sama dari
`Aset`: `hitungDenda(0)` bernilai 0 dan hari negatif melempar
`IllegalArgumentException`. Yang berbeda hanya multiplier jenisnya
(1x, 2x, 4x).

Alasan: `KatalogAset` menyimpan `List<Aset>` dan memperlakukan semua jenis aset
dengan cara yang sama, tanpa perlu memeriksa jenis aslinya.