package logikafuzzyapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainGUI extends JFrame {
    
    // Deklarasi Komponen GUI
    private JTextField txtSuhu, txtKelembapan, txtOrang;
    private JTextArea txtOutput;
    private JButton btnHitung;

    public MainGUI() {
        // Pengaturan dasar Frame (Jendela)
        setTitle("Sistem Logika Fuzzy - Pengatur Kipas");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel Input (Atas)
        JPanel panelInput = new JPanel();
        panelInput.setLayout(new GridLayout(4, 2, 10, 10));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelInput.add(new JLabel("Input Suhu (°C):"));
        txtSuhu = new JTextField();
        panelInput.add(txtSuhu);

        panelInput.add(new JLabel("Input Kelembapan (%):"));
        txtKelembapan = new JTextField();
        panelInput.add(txtKelembapan);

        panelInput.add(new JLabel("Jumlah Orang (BARU):"));
        txtOrang = new JTextField();
        panelInput.add(txtOrang);

        // Tombol Hitung diletakkan di bawah input
        btnHitung = new JButton("Hitung Fuzzy");
        panelInput.add(new JLabel("")); // Spacer kosong
        panelInput.add(btnHitung);

        add(panelInput, BorderLayout.NORTH);

        // Panel Output (Tengah)
        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Hasil Kalkulasi"));
        
        add(scrollPane, BorderLayout.CENTER);

        // Event Listener untuk Tombol Hitung
        btnHitung.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesFuzzy();
            }
        });
    }

    private void prosesFuzzy() {
        try {
            // 1. Ambil nilai dari TextField
            double inputSuhu = Double.parseDouble(txtSuhu.getText());
            double inputKelembapan = Double.parseDouble(txtKelembapan.getText());
            double inputOrang = Double.parseDouble(txtOrang.getText());

            // 2. Instansiasi Objek OOP
            Suhu suhu = new Suhu();
            Kelembapan kelembapan = new Kelembapan();
            JumlahOrang orang = new JumlahOrang();
            RuleBase rules = new RuleBase();
            Defuzzifikasi defuz = new Defuzzifikasi();

            // 3. Fuzzifikasi
            double uSuhuDingin = suhu.dingin(inputSuhu);
            double uSuhuNormal = suhu.normal(inputSuhu);
            double uSuhuPanas = suhu.panas(inputSuhu);

            double uLembapRendah = kelembapan.rendah(inputKelembapan);
            double uLembapSedang = kelembapan.sedang(inputKelembapan);
            double uLembapTinggi = kelembapan.tinggi(inputKelembapan);
            
            double uOrangBanyak = orang.banyak(inputOrang);

            // 4. Evaluasi Rule Base
            rules.evaluasiRules(uSuhuDingin, uSuhuNormal, uSuhuPanas, 
                                uLembapRendah, uLembapSedang, uLembapTinggi, uOrangBanyak);

            // 5. Defuzzifikasi
            double hasilAkhir = defuz.hitungOutput(rules.getRule1(), rules.getRule2(), 
                                                   rules.getRule3(), rules.getRule4());

            // 6. Tampilkan ke TextArea
            StringBuilder sb = new StringBuilder();
            sb.append("=== HASIL FUZZIFIKASI ===\n");
            sb.append(String.format("Suhu Dingin: %.2f | Normal: %.2f | Panas: %.2f\n", uSuhuDingin, uSuhuNormal, uSuhuPanas));
            sb.append(String.format("Lembap Rendah: %.2f | Sedang: %.2f | Tinggi: %.2f\n", uLembapRendah, uLembapSedang, uLembapTinggi));
            sb.append(String.format("Orang Banyak: %.2f\n\n", uOrangBanyak));
            
            sb.append("=== FIRING STRENGTH ===\n");
            sb.append(String.format("Rule 1 (Lambat) : %.2f\n", rules.getRule1()));
            sb.append(String.format("Rule 2 (Sedang) : %.2f\n", rules.getRule2()));
            sb.append(String.format("Rule 3 (Cepat)  : %.2f\n", rules.getRule3()));
            sb.append(String.format("Rule 4 (Cepat)  : %.2f\n\n", rules.getRule4()));
            
            sb.append("=== OUTPUT AKHIR ===\n");
            sb.append(String.format("Kecepatan Kipas : %.2f\n", hasilAkhir));

            txtOutput.setText(sb.toString());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harap masukkan angka yang valid!", "Error Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // Menjalankan GUI di Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainGUI().setVisible(true);
            }
        });
    }
}