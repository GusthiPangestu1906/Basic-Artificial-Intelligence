package com.tugas.diagnosapenyakit;

public class MainApp {

    public static void main(String[] args) {
        ExpertSystemEngine engine = new ExpertSystemEngine();
        boolean[][] testCases = setupTestCases();

        System.out.println("=== HASIL REFACTORING SISTEM PAKAR (10 PERCOBAAN) ===");
        for (int i = 0; i < testCases.length; i++) {
            System.out.println("\nPercobaan Ke-" + (i + 1));
            System.out.println("[Rule-Based] " + engine.diagnosaRuleBased(testCases[i]));
            System.out.println("[Weighted  ] " + engine.diagnosaWeighted(testCases[i]));
        }
    }

    private static boolean[][] setupTestCases() {
        boolean[][] tc = new boolean[10][17];
        tc[0][0] = tc[0][1] = tc[0][2] = tc[0][3] = true; // Full Influenza
        tc[1][4] = tc[1][5] = tc[1][6] = tc[1][7] = true; // Full DBD
        tc[2][8] = tc[2][9] = tc[2][10] = tc[2][11] = true; // Full Diabetes
        tc[3][12] = tc[3][13] = tc[3][14] = tc[3][15] = tc[3][16] = true; // Full Hipertensi
        tc[4][0] = tc[4][1] = true; // Influenza Parsial (50%)
        tc[5][4] = tc[5][5] = tc[5][6] = true; // DBD Parsial (75%)
        tc[6][8] = tc[6][9] = true; // Diabetes Parsial (50%)
        tc[7][12] = tc[7][13] = tc[7][14] = true; // Hipertensi Parsial (60%)
        tc[8][0] = tc[8][8] = tc[8][12] = true; // Gejala Campuran
        // tc[9] tetap false semua (Pasien Sehat)
        return tc;
    }
}
