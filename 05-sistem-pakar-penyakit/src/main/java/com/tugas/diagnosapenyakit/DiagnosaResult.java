package com.tugas.diagnosapenyakit;

public class DiagnosaResult {

    private final Penyakit penyakit;
    private final double keyakinan; // Dalam Persentase

    public DiagnosaResult(Penyakit penyakit, double keyakinan) {
        this.penyakit = penyakit;
        this.keyakinan = keyakinan;
    }

    @Override
    public String toString() {
        if (penyakit == Penyakit.TIDAK_DIKETAHUI) {
            return "Hasil: Tidak dapat dipastikan";
        }
        return String.format("Hasil: %s (%s) | Keyakinan: %.0f%%",
                penyakit.getNama(), penyakit.getKategori(), keyakinan);
    }
}
