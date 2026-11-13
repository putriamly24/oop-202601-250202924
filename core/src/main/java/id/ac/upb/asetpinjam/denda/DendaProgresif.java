package id.ac.upb.asetpinjam.denda;

import id.ac.upb.asetpinjam.kontrak.AturanDenda;
import id.ac.upb.asetpinjam.model.Aset;

/** Minggu 5: 7 hari pertama tarif flat, hari ke-8 dan seterusnya 1,5x tarif flat. */
public class DendaProgresif implements AturanDenda {

    private static final int BATAS_HARI_NORMAL = 7;

    @Override
    public long hitung(Aset aset, int hariTerlambat) {
        int hariNormal = Math.min(hariTerlambat, BATAS_HARI_NORMAL);
        int hariLewat = Math.max(0, hariTerlambat - BATAS_HARI_NORMAL);

        return aset.hitungDenda(hariNormal) + aset.hitungDenda(hariLewat) * 3 / 2;
    }
}