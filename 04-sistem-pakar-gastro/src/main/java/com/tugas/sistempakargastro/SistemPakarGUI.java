package com.tugas.sistempakargastro;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SistemPakarGUI extends JFrame {

    // Komponen GUI
    private JCheckBox[] cbGejala;
    private JTextArea txtHasil;
    private JTextField txtThreshold;
    private JLabel lblKesimpulan;
    private JButton btnProses;
    
    // Objek Mesin Inferensi
    private MesinInferensi engine;

    // Daftar 19 Pertanyaan
    private String[] daftarPertanyaan = {
        "1. Apakah anda sering mengalami buang air besar (>2x)?",
        "2. Apakah anda mengalami berak encer?",
        "3. Apakah anda mengalami berak berdarah?",
        "4. Apakah anda merasa lesu dan tidak bergairah?",
        "5. Apakah anda tidak selera makan?",
        "6. Apakah anda merasa mual dan sering muntah (>1x)?",
        "7. Apakah anda merasa sakit di bagian perut?",
        "8. Apakah tekanan darah anda rendah?",
        "9. Apakah anda merasa pusing?",
        "10. Apakah anda mengalami pingsan?",
        "11. Apakah suhu badan anda tinggi?",
        "12. Apakah anda mengalami luka di bagian tertentu?",
        "13. Apakah anda tidak dapat menggerakkan anggota badan tertentu?",
        "14. Apakah anda pernah memakan sesuatu?",
        "15. Apakah anda memakan daging?",
        "16. Apakah anda memakan jamur?",
        "17. Apakah anda memakan makanan kaleng?",
        "18. Apakah anda membeli susu?",
        "19. Apakah anda meminum susu?"
    };

    public SistemPakarGUI() {
        // Inisialisasi Engine Logika
        engine = new MesinInferensi();

        // Pengaturan Frame Utama
        setTitle("Sistem Pakar identifikasi infeksi sistem Gastro Usus (created by Gusthi Pangestu, PENS)");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new BorderLayout());

        // ==========================================
        // PANEL TENGAH (Kiri: Gejala, Kanan: Hasil)
        // ==========================================
        JPanel panelTengah = new JPanel(new GridLayout(1, 2));

        // Panel Kiri
        JPanel panelKiri = new JPanel();
        panelKiri.setLayout(new BoxLayout(panelKiri, BoxLayout.Y_AXIS));
        panelKiri.setBackground(new Color(255, 255, 102)); 
        panelKiri.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        cbGejala = new JCheckBox[19];
        for (int i = 0; i < daftarPertanyaan.length; i++) {
            cbGejala[i] = new JCheckBox(daftarPertanyaan[i]);
            cbGejala[i].setBackground(new Color(255, 255, 102)); 
            panelKiri.add(cbGejala[i]);
        }
        
        JScrollPane scrollKiri = new JScrollPane(panelKiri);
        scrollKiri.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.GRAY));

        // Panel Kanan
        txtHasil = new JTextArea();
        txtHasil.setEditable(false);
        txtHasil.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtHasil.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JScrollPane scrollKanan = new JScrollPane(txtHasil);

        panelTengah.add(scrollKiri);
        panelTengah.add(scrollKanan);

        // ==========================================
        // PANEL BAWAH (Kontrol & Kesimpulan)
        // ==========================================
        JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panelBawah.setBackground(new Color(204, 204, 204)); 

        panelBawah.add(new JLabel("Threshold"));
        
        txtThreshold = new JTextField("80", 3);
        txtThreshold.setHorizontalAlignment(JTextField.CENTER);
        panelBawah.add(txtThreshold);
        
        panelBawah.add(new JLabel("%"));

        btnProses = new JButton("Proses");
        panelBawah.add(btnProses);

        panelBawah.add(new JLabel("Anda terkena infeksi : "));
        
        lblKesimpulan = new JLabel("-");
        lblKesimpulan.setForeground(Color.RED);
        panelBawah.add(lblKesimpulan);

        add(panelTengah, BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);

        // Event Listener untuk Tombol Proses
        btnProses.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesDiagnosisUI();
            }
        });
    }

    // Fungsi untuk menjembatani GUI dengan Mesin Inferensi
    private void prosesDiagnosisUI() {
        // 1. Ambil input dari centangan user
        boolean[] inputUser = new boolean[19];
        for (int i = 0; i < 19; i++) {
            inputUser[i] = cbGejala[i].isSelected();
        }

        // 2. Suruh Mesin Inferensi untuk menghitung
        engine.prosesDiagnosis(inputUser);

        // 3. Tampilkan hasil perhitungan ke layar kanan
        txtHasil.setText("");
        for (Penyakit p : engine.getDaftarPenyakit()) {
            txtHasil.append(String.format("%s : %.2f %%\n", p.getNama(), p.getPersentase()));
        }

        // 4. Ambil Threshold dan tampilkan kesimpulan akhir
        double threshold = 80.0;
        try {
            threshold = Double.parseDouble(txtThreshold.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Threshold harus berupa angka valid!");
            return;
        }

        String kesimpulan = engine.getKesimpulan(threshold);
        lblKesimpulan.setText(kesimpulan);
    }

    // Titik awal program berjalan
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SistemPakarGUI().setVisible(true);
            }
        });
    }
}