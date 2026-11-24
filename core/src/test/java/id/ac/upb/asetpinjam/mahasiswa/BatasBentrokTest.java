package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;

import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.Ruang;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

/**
 * Tes batas waktu bentrok (keputusan saya): rentang diperlakukan [mulai, selesai),
 * sehingga selesai yang sama dengan mulai TIDAK bentrok. Lihat docs/asumsi.md.
 */
class BatasBentrokTest {

    private final Ruang aula = new Ruang("R1", "Aula", 50);
    private final Peminjam budi = new Peminjam("P1", "Budi");

    private Peminjaman pinjam(String id, int jamMulai, int jamSelesai) {
        return new Peminjaman(id, budi, aula,
                LocalDateTime.of(2026, 11, 23, jamMulai, 0),
                LocalDateTime.of(2026, 11, 23, jamSelesai, 0));
    }

    @Test
    void selesaiSamaDenganMulai() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        jadwal.tambah(pinjam("A", 9, 11));
        assertThat(jadwal.bentrok(pinjam("B", 11, 13))).isFalse();
    }

    @Test
    void mulaiSamaDenganSelesaiTidakBentrok() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        jadwal.tambah(pinjam("A", 11, 13));
        assertThat(jadwal.bentrok(pinjam("B", 9, 11))).isFalse();
    }

    @Test
    void tumpangTindihSatuJamTetapBentrok() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        jadwal.tambah(pinjam("A", 9, 11));
        assertThat(jadwal.bentrok(pinjam("B", 10, 12))).isTrue();
    }
}