package logikafuzzyapp;

import java.util.Scanner;

public class SistemFuzzy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== PROGRAM LOGIKA FUZZY (OOP) ===");
        System.out.print("Input Suhu: ");
        double inputSuhu = scanner.nextDouble();

        System.out.print("Input Kelembapan: ");
        double inputKelembapan = scanner.nextDouble();

        // 1. Instansiasi Objek
        Suhu suhu = new Suhu();
        Kelembapan kelembapan = new Kelembapan();
        RuleBase rules = new RuleBase();
        Defuzzifikasi defuz = new Defuzzifikasi();

        // 2. Fuzzifikasi
        double uSuhuDingin = suhu.dingin(inputSuhu);
        double uSuhuNormal = suhu.normal(inputSuhu);
        double uSuhuPanas = suhu.panas(inputSuhu);

        double uLembapRendah = kelembapan.rendah(inputKelembapan);
        double uLembapSedang = kelembapan.sedang(inputKelembapan);
        double uLembapTinggi = kelembapan.tinggi(inputKelembapan);

        System.out.println("\n--- Hasil Fuzzifikasi ---");
        System.out.printf("Suhu -> Dingin = %.2f, Normal = %.2f, Panas = %.2f\n", 
                          uSuhuDingin, uSuhuNormal, uSuhuPanas);
        System.out.printf("Kelembapan -> Rendah = %.2f, Sedang = %.2f, Tinggi = %.2f\n", 
                          uLembapRendah, uLembapSedang, uLembapTinggi);

        // 3. Rule Base Inference
        rules.evaluasiRules(uSuhuDingin, uSuhuNormal, uSuhuPanas, 
                            uLembapRendah, uLembapSedang, uLembapTinggi);

        System.out.println("\n--- Firing Strength (Rule Base) ---");
        System.out.printf("Rule 1 (Lambat) = %.2f\n", rules.getRule1());
        System.out.printf("Rule 2 (Sedang) = %.2f\n", rules.getRule2());
        System.out.printf("Rule 3 (Cepat)  = %.2f\n", rules.getRule3());

        // 4. Defuzzifikasi
        double kecepatanKipas = defuz.hitungOutput(rules.getRule1(), rules.getRule2(), rules.getRule3());

        System.out.println("\n--- Output Defuzzifikasi Akhir ---");
        System.out.printf("Kecepatan kipas = %.2f\n", kecepatanKipas);

        scanner.close();
    }
}