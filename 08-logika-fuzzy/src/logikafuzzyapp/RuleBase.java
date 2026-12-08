package logikafuzzyapp;

public class RuleBase {
    private double rule1, rule2, rule3, rule4;

    public void evaluasiRules(double uSuhuDingin, double uSuhuNormal, double uSuhuPanas,
                              double uLembapRendah, double uLembapSedang, double uLembapTinggi,
                              double uOrangBanyak) { // Tambahan parameter baru
        
        // Rule 1: IF suhu dingin AND kelembapan rendah THEN kipas lambat (MIN)
        rule1 = Math.min(uSuhuDingin, uLembapRendah);

        // Rule 2: IF suhu normal AND kelembapan sedang THEN kipas sedang (MIN)
        rule2 = Math.min(uSuhuNormal, uLembapSedang);

        // Rule 3: IF suhu panas OR kelembapan tinggi THEN kipas cepat (MAX)
        rule3 = Math.max(uSuhuPanas, uLembapTinggi);
        
        // Rule 4 (BARU): IF orang banyak THEN kipas cepat
        // Karena hanya ada 1 premis, nilainya langsung diambil dari uOrangBanyak
        rule4 = uOrangBanyak; 
    }

    public double getRule1() { return rule1; }
    public double getRule2() { return rule2; }
    public double getRule3() { return rule3; }
    public double getRule4() { return rule4; } // Tambahan getter
}