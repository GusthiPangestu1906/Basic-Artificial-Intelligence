package com.tugas.diagnosapenyakit;

public enum Penyakit {
    INFLUENZA("Influenza", "Infeksi (Menular)"),
    DBD("Demam Berdarah", "Infeksi (Menular)"),
    DIABETES("Diabetes", "Non-Infeksi (Tidak Menular)"),
    HIPERTENSI("Hipertensi", "Non-Infeksi (Tidak Menular)"),
    TIDAK_DIKETAHUI("Tidak Diketahui", "N/A");

    private final String nama;
    private final String kategori;

    Penyakit(String nama, String kategori) {
        this.nama = nama;
        this.kategori = kategori;
    }

    public String getNama() {
        return nama;
    }

    public String getKategori() {
        return kategori;
    }
}

