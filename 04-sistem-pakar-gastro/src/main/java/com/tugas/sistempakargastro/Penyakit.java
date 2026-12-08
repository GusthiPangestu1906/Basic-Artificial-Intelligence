package com.tugas.sistempakargastro;

public class Penyakit {
    private String nama;
    private double persentase;

    public Penyakit(String nama) {
        this.nama = nama;
        this.persentase = 0.0;
    }

    public void setPersentase(double persentase) {
        this.persentase = persentase;
    }

    public String getNama() {
        return nama;
    }

    public double getPersentase() {
        return persentase;
    }
}