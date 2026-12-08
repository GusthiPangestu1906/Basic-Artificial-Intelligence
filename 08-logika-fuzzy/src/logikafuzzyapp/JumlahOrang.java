package logikafuzzyapp;

public class JumlahOrang {
    // Asumsi: < 5 orang = 0.0 (tidak banyak), > 15 orang = 1.0 (pasti banyak)
    public double banyak(double x) {
        if (x <= 5) return 0.0;
        if (x >= 15) return 1.0;
        return (x - 5.0) / 10.0; // Sisi naik
    }
}