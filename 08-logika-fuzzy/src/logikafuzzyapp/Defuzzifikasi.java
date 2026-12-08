package logikafuzzyapp;

public class Defuzzifikasi {
    private final double Z_LAMBAT = 30.0;
    private final double Z_SEDANG = 60.0;
    private final double Z_CEPAT = 100.0;

    public double hitungOutput(double mu1, double mu2, double mu3, double mu4) { // Tambah mu4
        // Rule 3 dan Rule 4 sama-sama menghasilkan Z_CEPAT
        double pembilang = (mu1 * Z_LAMBAT) + (mu2 * Z_SEDANG) + (mu3 * Z_CEPAT) + (mu4 * Z_CEPAT);
        double penyebut = mu1 + mu2 + mu3 + mu4;

        if (penyebut == 0) return 0; 
        
        return pembilang / penyebut;
    }
}