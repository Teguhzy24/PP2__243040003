package Pertemuan2.tugas;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class T02 {
    private static final String FORM = "FORM";
    private static final String RINGKASAN = "RINGKASAN";
    private static final String BANTUAN = "BANTUAN";
    private static final int UMUR_MIN = 15;
    private static final int UMUR_MAX = 100;
    // pola email wajar: teks + @ + teks + titik + teks, tanpa spasi
    private static final String POLA_EMAIL = "[^@\\s]+@[^@\\s]+\\.[^@\\s]+";

    private final JFrame frame = new JFrame("Pendaftaran Kegiatan");
    private final CardLayout navigasi = new CardLayout();
    private final JPanel kartu = new JPanel(navigasi);
    private final JTextField namaField = new JTextField(24);
    private final JTextField emailField = new JTextField(24);
    private final JTextField umurField = new JTextField(24);
    private final JComboBox<String> kegiatanCombo = new JComboBox<>(new String[] {
        "-- Pilih kegiatan --", "Seminar", "Workshop", "Lomba"
    });
    private final JLabel pesanLabel = new JLabel(" ");
    private final JTextArea ringkasanArea = new JTextArea(7, 42);

    // isi form saat terakhir berhasil ditampilkan sebagai ringkasan,
    // dipakai untuk mengetahui ada perubahan yang belum disimpan atau tidak
    private String isiTersimpan;

    private T02() {
        kartu.add(buatPanelForm(), FORM);
        kartu.add(buatPanelRingkasan(), RINGKASAN);
        kartu.add(buatPanelBantuan(), BANTUAN);

        // tombol X pada jendela tidak langsung menutup, tetapi lewat keluar()
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                keluar();
            }
        });

        frame.setContentPane(kartu);
        frame.pack();
        frame.setLocationRelativeTo(null);
        navigasi.show(kartu, FORM);
        isiTersimpan = isiForm();   // keadaan awal: belum ada perubahan
    }

    private JPanel buatPanelForm() {
        JPanel fieldPanel = new JPanel(new GridLayout(4, 2, 8, 8));
        fieldPanel.add(new JLabel("Nama:"));
        fieldPanel.add(namaField);
        fieldPanel.add(new JLabel("Email:"));
        fieldPanel.add(emailField);
        fieldPanel.add(new JLabel("Umur:"));
        fieldPanel.add(umurField);
        fieldPanel.add(new JLabel("Kegiatan:"));
        fieldPanel.add(kegiatanCombo);

        JButton bantuanButton = new JButton("Bantuan");
        JButton resetButton = new JButton("Reset");
        JButton simpanButton = new JButton("Simpan/Tampilkan");
        JButton keluarButton = new JButton("Keluar");

        bantuanButton.addActionListener(event -> navigasi.show(kartu, BANTUAN));
        resetButton.addActionListener(event -> reset());
        simpanButton.addActionListener(event -> tampilkanRingkasan());
        keluarButton.addActionListener(event -> keluar());

        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        tombolPanel.add(bantuanButton);
        tombolPanel.add(resetButton);
        tombolPanel.add(simpanButton);
        tombolPanel.add(keluarButton);

        JPanel bawahPanel = new JPanel(new BorderLayout(8, 8));
        bawahPanel.add(pesanLabel, BorderLayout.CENTER);
        bawahPanel.add(tombolPanel, BorderLayout.SOUTH);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(new JLabel("Formulir pendaftaran kegiatan"), BorderLayout.NORTH);
        panel.add(fieldPanel, BorderLayout.CENTER);
        panel.add(bawahPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buatPanelRingkasan() {
        ringkasanArea.setEditable(false);
        ringkasanArea.setLineWrap(true);
        ringkasanArea.setWrapStyleWord(true);

        JButton kembaliButton = new JButton("Kembali");
        JButton keluarButton = new JButton("Keluar");
        kembaliButton.addActionListener(event -> kembaliKeForm());
        keluarButton.addActionListener(event -> keluar());

        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        tombolPanel.add(kembaliButton);
        tombolPanel.add(keluarButton);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(new JLabel("Ringkasan pendaftaran"), BorderLayout.NORTH);
        panel.add(new JScrollPane(ringkasanArea), BorderLayout.CENTER);
        panel.add(tombolPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buatPanelBantuan() {
        String teks = "Cara mengisi formulir:\n"
                + "1. Nama wajib diisi.\n"
                + "2. Email berformat wajar, contoh nama@contoh.com.\n"
                + "3. Umur berupa bilangan bulat " + UMUR_MIN + " sampai " + UMUR_MAX + ".\n"
                + "4. Pilih salah satu kegiatan.\n"
                + "\n"
                + "Tombol:\n"
                + "- Simpan/Tampilkan: periksa isian, lalu tampilkan ringkasan.\n"
                + "- Reset: kosongkan formulir.\n"
                + "- Kembali: kembali ke formulir, isian tetap ada.\n"
                + "- Keluar: tutup aplikasi. Jika ada perubahan yang belum disimpan,"
                + " akan ada konfirmasi.";
        JTextArea bantuanArea = new JTextArea(teks, 13, 42);
        bantuanArea.setEditable(false);
        bantuanArea.setLineWrap(true);
        bantuanArea.setWrapStyleWord(true);

        JButton kembaliButton = new JButton("Kembali");
        kembaliButton.addActionListener(event -> kembaliKeForm());

        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        tombolPanel.add(kembaliButton);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(new JLabel("Bantuan"), BorderLayout.NORTH);
        panel.add(new JScrollPane(bantuanArea), BorderLayout.CENTER);
        panel.add(tombolPanel, BorderLayout.SOUTH);
        return panel;
    }

    private void tampilkanRingkasan() {
        // 1. Baca seluruh masukan sebelum memperbarui hasil.
        String nama = namaField.getText().trim();
        String email = emailField.getText().trim();
        String teksUmur = umurField.getText().trim();

        // 2. Validasi field kosong, format, dan rentang.
        if (nama.isEmpty()) {
            tampilkanKesalahan("Nama wajib diisi. Masukkan nama lengkap.", namaField);
            return;
        }

        if (email.isEmpty()) {
            tampilkanKesalahan("Email wajib diisi. Contoh: nama@contoh.com", emailField);
            return;
        }
        if (!email.matches(POLA_EMAIL)) {
            tampilkanKesalahan("Email tidak valid. Contoh: nama@contoh.com", emailField);
            return;
        }

        if (teksUmur.isEmpty()) {
            tampilkanKesalahan("Umur wajib diisi. Masukkan bilangan bulat "
                    + UMUR_MIN + "-" + UMUR_MAX + ".", umurField);
            return;
        }

        final int umur;
        try {
            umur = Integer.parseInt(teksUmur);
        } catch (NumberFormatException e) {
            tampilkanKesalahan("Umur harus bilangan bulat "
                    + UMUR_MIN + "-" + UMUR_MAX + ". Contoh: 20.", umurField);
            return;
        }

        if (umur < UMUR_MIN || umur > UMUR_MAX) {
            tampilkanKesalahan("Umur harus antara " + UMUR_MIN + " dan " + UMUR_MAX
                    + ". Perbaiki nilainya.", umurField);
            return;
        }

        if (kegiatanCombo.getSelectedIndex() == 0) {
            tampilkanKesalahan("Kegiatan belum dipilih. Pilih salah satu kegiatan.",
                    kegiatanCombo);
            return;
        }

        // 3. Bentuk hasil hanya setelah semua masukan sah.
        String kegiatan = (String) kegiatanCombo.getSelectedItem();
        String ringkasan = "Nama: " + nama
                + "\nEmail: " + email
                + "\nUmur: " + umur
                + "\nKegiatan: " + kegiatan
                + "\n\nRingkasan hanya berada di memori."
                + "\nBelum ada penyimpanan ke berkas atau basis data.";

        // 4. Perbarui hasil dan navigasi sebagai tanggapan keberhasilan.
        ringkasanArea.setText(ringkasan);
        ringkasanArea.setCaretPosition(0);
        isiTersimpan = isiForm();
        pesanLabel.setText(" ");
        navigasi.show(kartu, RINGKASAN);
    }

    private void tampilkanKesalahan(String pesan, JTextField field) {
        pesanLabel.setForeground(Color.RED);
        pesanLabel.setText(pesan);
        field.requestFocusInWindow();
        field.selectAll();
    }

    private void tampilkanKesalahan(String pesan, JComboBox<String> combo) {
        pesanLabel.setForeground(Color.RED);
        pesanLabel.setText(pesan);
        combo.requestFocusInWindow();
    }

    private void reset() {
        namaField.setText("");
        emailField.setText("");
        umurField.setText("");
        kegiatanCombo.setSelectedIndex(0);
        pesanLabel.setForeground(Color.DARK_GRAY);
        pesanLabel.setText("Form dikosongkan.");
        namaField.requestFocusInWindow();
    }

    // Hanya berganti kartu; isian form tidak dihapus.
    private void kembaliKeForm() {
        navigasi.show(kartu, FORM);
        namaField.requestFocusInWindow();
    }

    private void keluar() {
        if (adaPerubahan()) {
            int pilihan = JOptionPane.showConfirmDialog(frame,
                    "Ada perubahan yang belum disimpan.\nKeluar tanpa menyimpan?",
                    "Konfirmasi Keluar",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            if (pilihan != JOptionPane.YES_OPTION) {
                return;   // dibatalkan, tetap di aplikasi
            }
        }
        System.exit(0);
    }

    // true jika isi form sekarang berbeda dari yang terakhir disimpan
    private boolean adaPerubahan() {
        return !isiForm().equals(isiTersimpan);
    }

    private String isiForm() {
        return namaField.getText().trim() + "|"
                + emailField.getText().trim() + "|"
                + umurField.getText().trim() + "|"
                + kegiatanCombo.getSelectedIndex();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            T02 aplikasi = new T02();
            aplikasi.frame.setVisible(true);
        });
    }
}