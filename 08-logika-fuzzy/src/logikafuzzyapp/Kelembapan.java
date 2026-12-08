package logikafuzzyapp;

public class Kelembapan {
    // Range: Rendah: 0-50, Sedang: 30-70, Tinggi: 60-100
    public double rendah(double x) {
        if (x <= 0) return 1.0;
        if (x >= 50) return 0.0;
        return (50.0 - x) / 50.0;
    }

    public double sedang(double x) {
        if (x <= 30 || x >= 70) return 0.0;
        if (x > 30 && x <= 50) return (x - 30.0) / 20.0;
        if (x > 50 && x < 70) return (70.0 - x) / 20.0;
        return 0.0;
    }

    public double tinggi(double x) {
        if (x <= 60) return 0.0;
        if (x >= 100) return 1.0;
        return (x - 60.0) / 40.0;
    }
}