package Pertemuan1.tugas;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;


public class T01 {

    static void tampil() {
        JFrame frame = new JFrame("Formulir Pendaftaran Kegiatan");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //  Kelompok identitas 
        JTextField namaField = new JTextField(18);
        JTextField nimField = new JTextField(18);
        JTextField emailField = new JTextField(18);
        JComboBox<String> prodiCombo = new JComboBox<>(new String[]{
            "Teknik Informatika", "Teknik Industri", "Teknik Sipil"
        });

        JPanel formIdentitas = new JPanel(new GridLayout(4, 2, 8, 8));
        formIdentitas.add(new JLabel("Nama"));
        formIdentitas.add(namaField);
        formIdentitas.add(new JLabel("NIM"));
        formIdentitas.add(nimField);
        formIdentitas.add(new JLabel("Email"));
        formIdentitas.add(emailField);
        formIdentitas.add(new JLabel("Prodi"));
        formIdentitas.add(prodiCombo);

        JPanel identitas = new JPanel(new BorderLayout(0, 8));
        identitas.add(new JLabel("IDENTITAS"), BorderLayout.NORTH);
        identitas.add(formIdentitas, BorderLayout.CENTER);

        //  Kelompok pilihan kegiatan 
        JComboBox<String> kegiatanCombo = new JComboBox<>(new String[]{
            "Seminar", "Workshop", "Lomba"
        });

        // radio button dimasukkan ke satu ButtonGroup supaya hanya satu yang terpilih
        JRadioButton pagi = new JRadioButton("Pagi", true);
        JRadioButton siang = new JRadioButton("Siang");
        ButtonGroup sesiGroup = new ButtonGroup();
        sesiGroup.add(pagi);
        sesiGroup.add(siang);
        JPanel sesiPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sesiPanel.add(pagi);
        sesiPanel.add(siang);

        JCheckBox sertifikat = new JCheckBox("Sertifikat");
        JCheckBox konsumsi = new JCheckBox("Konsumsi");
        JPanel butuhPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        butuhPanel.add(sertifikat);
        butuhPanel.add(konsumsi);

        JPanel formKegiatan = new JPanel(new GridLayout(3, 2, 8, 8));
        formKegiatan.add(new JLabel("Kegiatan"));
        formKegiatan.add(kegiatanCombo);
        formKegiatan.add(new JLabel("Sesi"));
        formKegiatan.add(sesiPanel);
        formKegiatan.add(new JLabel("Kebutuhan"));
        formKegiatan.add(butuhPanel);

        JPanel kegiatan = new JPanel(new BorderLayout(0, 8));
        kegiatan.add(new JLabel("PILIHAN KEGIATAN"), BorderLayout.NORTH);
        kegiatan.add(formKegiatan, BorderLayout.CENTER);

        //  Kelompok catatan 
        JTextArea catatanArea = new JTextArea(5, 20);
        JPanel catatan = new JPanel(new BorderLayout(0, 8));
        catatan.add(new JLabel("CATATAN"), BorderLayout.NORTH);
        catatan.add(new JScrollPane(catatanArea), BorderLayout.CENTER);

        //  Panel bawah: status dan tombol 
        JLabel statusLabel = new JLabel("Silakan isi formulir.");
        JButton kirimButton = new JButton("Kirim");
        JPanel bawah = new JPanel(new BorderLayout(8, 0));
        bawah.add(statusLabel, BorderLayout.CENTER);
        bawah.add(kirimButton, BorderLayout.EAST);

        //  Menyusun semua panel 
        JPanel atas = new JPanel(new BorderLayout(10, 10));
        atas.add(identitas, BorderLayout.NORTH);
        atas.add(kegiatan, BorderLayout.CENTER);

        JPanel utama = new JPanel(new BorderLayout(10, 10));
        utama.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        utama.add(atas, BorderLayout.NORTH);
        utama.add(catatan, BorderLayout.CENTER);   // catatan ikut membesar
        utama.add(bawah, BorderLayout.SOUTH);

        // tombol belum menyimpan data, hanya memeriksa nama
        kirimButton.addActionListener(event -> {
            if (namaField.getText().trim().isEmpty()) {
                statusLabel.setText("Nama wajib diisi.");
                namaField.requestFocusInWindow();
            } else {
                statusLabel.setText("Data terisi (belum disimpan).");
            }
        });

        frame.setContentPane(utama);
        frame.pack();
        frame.setMinimumSize(frame.getSize());   // jendela tidak lebih kecil dari ukuran pack
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(T01::tampil);
    }
}
