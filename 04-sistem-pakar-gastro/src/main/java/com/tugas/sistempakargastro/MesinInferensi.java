package com.tugas.sistempakargastro;

import java.util.ArrayList;

public class MesinInferensi {
    private ArrayList<Penyakit> daftarPenyakit;

    public MesinInferensi() {
        daftarPenyakit = new ArrayList<>();
        // Inisialisasi daftar penyakit
        daftarPenyakit.add(new Penyakit("Staphylococcus aureus"));
        daftarPenyakit.add(new Penyakit("Jamur beracun"));
        daftarPenyakit.add(new Penyakit("Salmonellae"));
        daftarPenyakit.add(new Penyakit("Clostridium botulinum"));
        daftarPenyakit.add(new Penyakit("Campylobacter"));
    }

    // Fungsi konversi boolean ke angka (True = 1.0, False = 0.0)
    private double val(boolean b) {
        return b ? 1.0 : 0.0;
    }

    // Menjalankan proses perhitungan Hierarchical Rule-Based
    public void prosesDiagnosis(boolean[] u) {
        // u adalah array input user (index 0-18 mewakili gejala 1-19)

        // ==============================================================
        // TAHAP 1: Menghitung Node Menengah (Intermediate Conditions)
        // ==============================================================
        
        // 20. Mencret (Gejala 1, 2, 4, 5)
        double n20 = (val(u[0]) + val(u[1]) + val(u[3]) + val(u[4])) / 4.0;
        
        // 21. Muntah (Gejala 4, 5, 6)
        double n21 = (val(u[3]) + val(u[4]) + val(u[5])) / 3.0;
        
        // 22. Sakit perut (Gejala 4, 7)
        double n22 = (val(u[3]) + val(u[6])) / 2.0;

        // 23. Darah rendah (Gejala 4, 8, 9)
        double n23 = (val(u[3]) + val(u[7]) + val(u[8])) / 3.0;

        // 24. Koma (Gejala 8, 10)
        double n24 = (val(u[7]) + val(u[9])) / 2.0;

        // 25. Demam (Gejala 4, 5, 11)
        double n25 = (val(u[3]) + val(u[4]) + val(u[10])) / 3.0;

        // 26. Septicaemia (Gejala 4, 8, 11, 12)
        double n26 = (val(u[3]) + val(u[7]) + val(u[10]) + val(u[11])) / 4.0;

        // 27. Lumpuh (Gejala 4, 13)
        double n27 = (val(u[3]) + val(u[12])) / 2.0;

        // 28. Mencret berdarah (Gejala 1, 2, 3, 4, 5)
        double n28 = (val(u[0]) + val(u[1]) + val(u[2]) + val(u[3]) + val(u[4])) / 5.0;

        // 29. Makan daging (Gejala 14, 15)
        double n29 = (val(u[13]) + val(u[14])) / 2.0;

        // 30. Makan jamur (Gejala 14, 16)
        double n30 = (val(u[13]) + val(u[15])) / 2.0;

        // 31. Makan makanan kaleng (Gejala 14, 17)
        double n31 = (val(u[13]) + val(u[16])) / 2.0;

        // 32. Minum susu (Gejala 18, 19)
        double n32 = (val(u[17]) + val(u[18])) / 2.0;

        // ==============================================================
        // TAHAP 2: Menghitung Final Penyakit berdasarkan Node Menengah
        // ==============================================================
        
        // 33. Staphylococcus aureus (Butuh 20, 21, 22, 23, 29)
        double p33 = ((n20 + n21 + n22 + n23 + n29) / 5.0) * 100.0;

        // 34. Jamur beracun (Butuh 20, 21, 22, 24, 30)
        double p34 = ((n20 + n21 + n22 + n24 + n30) / 5.0) * 100.0;

        // 35. Salmonellae (Butuh 20, 21, 22, 25, 26, 29)
        double p35 = ((n20 + n21 + n22 + n25 + n26 + n29) / 6.0) * 100.0;

        // 36. Clostridium botulinum (Butuh 21, 27, 31)
        double p36 = ((n21 + n27 + n31) / 3.0) * 100.0;

        // 37. Campylobacter (Butuh 28, 22, 25, 32)
        double p37 = ((n28 + n22 + n25 + n32) / 4.0) * 100.0;

        // Simpan hasil kalkulasi ke masing-objek penyakit
        daftarPenyakit.get(0).setPersentase(p33);
        daftarPenyakit.get(1).setPersentase(p34);
        daftarPenyakit.get(2).setPersentase(p35);
        daftarPenyakit.get(3).setPersentase(p36);
        daftarPenyakit.get(4).setPersentase(p37);
    }

    public ArrayList<Penyakit> getDaftarPenyakit() {
        return daftarPenyakit;
    }

    public String getKesimpulan(double threshold) {
        Penyakit diagnosisTertinggi = null;
        double maxPersen = 0;

        for (Penyakit p : daftarPenyakit) {
            if (p.getPersentase() >= threshold && p.getPersentase() > maxPersen) {
                maxPersen = p.getPersentase();
                diagnosisTertinggi = p;
            }
        }

        if (diagnosisTertinggi != null) {
            return diagnosisTertinggi.getNama();
        } else {
            return "Gejala di bawah Threshold";
        }
    }
}