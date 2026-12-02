package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

/** Tes keputusan minggu 9: status mana yang menempati jadwal dan dihitung kuota. Lihat docs/asumsi.md. */
class KeputusanMinggu09Test {

    private final Peminjam budi = new Peminjam("P-BUDI", "Budi");
    private final Ruang aula = new Ruang("R1", "Aula", 50);

    private Peminjaman pinjam(String id, Aset aset, int jamMulai, int jamSelesai) {
        return new Peminjaman(id, budi, aset,
                LocalDateTime.of(2026, 12, 2, jamMulai, 0),
                LocalDateTime.of(2026, 12, 2, jamSelesai, 0));
    }

    private Laptop laptop(String kode) {
        return new Laptop(kode, "Laptop " + kode, "i5 8GB", "INV-" + kode);
    }

    @Test
    void ditolakTidakMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        Peminjaman lama = pinjam("A", aula, 9, 11);
        lama.ubahStatus(StatusPeminjaman.DITOLAK);
        jadwal.tambah(lama);
        assertThatCode(() -> jadwal.ajukan(pinjam("B", aula, 10, 12))).doesNotThrowAnyException();
    }

    @Test
    void dibatalkanTidakMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        Peminjaman lama = pinjam("A", aula, 9, 11);
        lama.ubahStatus(StatusPeminjaman.DISETUJUI);
        lama.ubahStatus(StatusPeminjaman.DIBATALKAN);
        jadwal.tambah(lama);
        assertThatCode(() -> jadwal.ajukan(pinjam("B", aula, 10, 12))).doesNotThrowAnyException();
    }

    @Test
    void disetujuiMasihMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        Peminjaman lama = pinjam("A", aula, 9, 11);
        lama.ubahStatus(StatusPeminjaman.DISETUJUI);
        jadwal.tambah(lama);
        assertThatThrownBy(() -> jadwal.ajukan(pinjam("B", aula, 10, 12)))
                .isInstanceOf(PeminjamanBentrokException.class);
    }

    @Test
    void diajukanTidakDihitungDalamKuota() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        jadwal.tambah(pinjam("A", laptop("L1"), 8, 9)); // status DIAJUKAN
        assertThatCode(() -> jadwal.ajukan(pinjam("B", laptop("L2"), 8, 9))).doesNotThrowAnyException();
    }

    @Test
    void dipinjamDihitungDalamKuota() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        Peminjaman aktif = pinjam("A", laptop("L1"), 8, 9);
        aktif.ubahStatus(StatusPeminjaman.DISETUJUI);
        aktif.ubahStatus(StatusPeminjaman.DIPINJAM);
        jadwal.tambah(aktif);
        assertThatThrownBy(() -> jadwal.ajukan(pinjam("B", laptop("L2"), 8, 9)))
                .isInstanceOf(KuotaHabisException.class);
    }
}