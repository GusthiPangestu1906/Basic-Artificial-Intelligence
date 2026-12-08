package com.tugas.diagnosapenyakit;

public class ExpertSystemEngine {

    public DiagnosaResult diagnosaRuleBased(boolean[] g) {
        // Logika AND yang ketat
        if (g[0] && g[1] && g[2] && g[3]) {
            return new DiagnosaResult(Penyakit.INFLUENZA, 100);
        }
        if (g[4] && g[5] && g[6] && g[7]) {
            return new DiagnosaResult(Penyakit.DBD, 100);
        }
        if (g[8] && g[9] && g[10] && g[11]) {
            return new DiagnosaResult(Penyakit.DIABETES, 100);
        }
        if (g[12] && g[13] && g[14] && g[15] && g[16]) {
            return new DiagnosaResult(Penyakit.HIPERTENSI, 100);
        }

        return new DiagnosaResult(Penyakit.TIDAK_DIKETAHUI, 0);
    }

    public DiagnosaResult diagnosaWeighted(boolean[] g) {
        double sInfluenza = hitungSkor(g, 0, 3, 25.0);
        double sDBD = hitungSkor(g, 4, 7, 25.0);
        double sDiabetes = hitungSkor(g, 8, 11, 25.0);
        double sHipertensi = hitungSkor(g, 12, 16, 20.0);

        double max = Math.max(Math.max(sInfluenza, sDBD), Math.max(sDiabetes, sHipertensi));

        if (max == 0) {
            return new DiagnosaResult(Penyakit.TIDAK_DIKETAHUI, 0);
        }
        if (max == sInfluenza) {
            return new DiagnosaResult(Penyakit.INFLUENZA, sInfluenza);
        }
        if (max == sDBD) {
            return new DiagnosaResult(Penyakit.DBD, sDBD);
        }
        if (max == sDiabetes) {
            return new DiagnosaResult(Penyakit.DIABETES, sDiabetes);
        }
        return new DiagnosaResult(Penyakit.HIPERTENSI, sHipertensi);
    }

    private double hitungSkor(boolean[] g, int start, int end, double bobotPerGejala) {
        double total = 0;
        for (int i = start; i <= end; i++) {
            if (g[i]) {
                total += bobotPerGejala;
            }
        }
        return total;
    }
}
