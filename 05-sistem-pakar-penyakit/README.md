# Sistem Pakar Diagnosa Penyakit

Project ini adalah implementasi **Sistem Pakar** untuk mendiagnosa 4 jenis penyakit (Influenza, Demam Berdarah, Diabetes, dan Hipertensi) menggunakan dua metode utama dalam kecerdasan buatan.

## 🚀 Fitur & Metode
Program ini membandingkan dua pendekatan diagnosa:
1. **Rule-Based Reasoning:** Menggunakan logika `AND` yang ketat. Semua gejala utama harus terpenuhi untuk menghasilkan diagnosa pasti.
2. **Weighted System (Sistem Bobot):** Memberikan persentase keyakinan berdasarkan jumlah gejala yang dialami. Metode ini lebih fleksibel jika data pasien tidak lengkap.

## 📋 Studi Kasus
Daftar penyakit yang didiagnosa:
- **Penyakit Infeksi:** Influenza & Demam Berdarah (DBD).
- **Penyakit Non-Infeksi:** Diabetes & Hipertensi.

## 🛠️ Struktur Project
Project didevelop menggunakan **Java 17** dengan arsitektur OOP (Refactoring):
- `Penyakit.java`: Enum untuk definisi data penyakit.
- `DiagnosaResult.java`: Kelas penampung hasil kalkulasi diagnosa.
- `ExpertSystemEngine.java`: Mesin utama pemroses logika Rule-Based dan Weighted.
- `MainApp.java`: Driver utama untuk menjalankan 10 skenario pengujian.

## 💻 Cara Menjalankan
1. Clone repositori ini.
2. Buka project menggunakan **Apache NetBeans**.
3. Jalankan file `MainApp.java` (Shift + F6).
4. Hasil diagnosa untuk 10 percobaan akan muncul di jendela Output.

## 👤 Author
- **Gusthi Pangestu**
