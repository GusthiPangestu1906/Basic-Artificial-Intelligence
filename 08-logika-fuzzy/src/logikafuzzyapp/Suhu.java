package logikafuzzyapp;

public class Suhu {
    // Range: Dingin: 0-25, Normal: 20-35, Panas: 30-40
    public double dingin(double x) {
        if (x <= 0) return 1.0;
        if (x >= 25) return 0.0;
        return (25.0 - x) / 25.0; 
    }

    public double normal(double x) {
        if (x <= 20 || x >= 35) return 0.0;
        if (x > 20 && x <= 27.5) return (x - 20.0) / 7.5; 
        if (x > 27.5 && x < 35) return (35.0 - x) / 7.5;  
        return 0.0;
    }

    public double panas(double x) {
        if (x <= 30) return 0.0;
        if (x >= 40) return 1.0;
        return (x - 30.0) / 10.0;
    }
}