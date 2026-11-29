package Pertemuan3.tugas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;

public class T03 {

    private final List<Barang> daftar = new ArrayList<>();
    private final BarangTableModel model = new BarangTableModel();
    private final JTable tabel = new JTable(model);

    private final JTextField kodeField = new JTextField(20);
    private final JTextField namaField = new JTextField(20);
    private final JComboBox<String> kategoriCombo = new JComboBox<>(new String[]{
        "-- Pilih kategori --", "Alat Tulis", "Elektronik", "Perabot"
    });
    private final JTextField jumlahField = new JTextField(20);
    private final JTextField hargaField = new JTextField(20);
    private final JLabel pesanLabel = new JLabel(" ");
    private final JFrame frame = new JFrame("Inventaris Barang");

    private T03() {
        isiDataContoh();
        model.setData(daftar);

        tabel.setAutoCreateRowSorter(true);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // baris dipilih -> isi form
        tabel.getSelectionModel().addListSelectionListener(event -> {
            if (event.getValueIsAdjusting()) {
                return;
            }
            int barisModel = barisTerpilih();
            if (barisModel >= 0) {
                isiForm(model.getBarang(barisModel));
            }
        });

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 8, 8));
        formPanel.add(new JLabel("Kode:"));
        formPanel.add(kodeField);
        formPanel.add(new JLabel("Nama:"));
        formPanel.add(namaField);
        formPanel.add(new JLabel("Kategori:"));
        formPanel.add(kategoriCombo);
        formPanel.add(new JLabel("Jumlah:"));
        formPanel.add(jumlahField);
        formPanel.add(new JLabel("Harga:"));
        formPanel.add(hargaField);

        JButton tambahButton = new JButton("Tambah");
        JButton ubahButton = new JButton("Ubah");
        JButton hapusButton = new JButton("Hapus");
        JButton bersihkanButton = new JButton("Bersihkan");
        tambahButton.addActionListener(event -> tambah());
        ubahButton.addActionListener(event -> ubah());
        hapusButton.addActionListener(event -> hapus());
        bersihkanButton.addActionListener(event -> bersihkan());

        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        tombolPanel.add(tambahButton);
        tombolPanel.add(ubahButton);
        tombolPanel.add(hapusButton);
        tombolPanel.add(bersihkanButton);

        JPanel atasPanel = new JPanel(new BorderLayout(8, 8));
        atasPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 4, 12));
        atasPanel.add(formPanel, BorderLayout.CENTER);
        atasPanel.add(tombolPanel, BorderLayout.SOUTH);

        pesanLabel.setBorder(BorderFactory.createEmptyBorder(4, 12, 8, 12));
        pesanLabel.setForeground(Color.DARK_GRAY);
        pesanLabel.setText("Data contoh dimuat (" + daftar.size()
                + " barang). Data hanya berada di memori.");

        JScrollPane areaTabel = new JScrollPane(tabel);
        areaTabel.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(atasPanel, BorderLayout.NORTH);
        frame.add(areaTabel, BorderLayout.CENTER);
        frame.add(pesanLabel, BorderLayout.SOUTH);
        frame.setSize(720, 560);
        frame.setLocationRelativeTo(null);
    }

    private void isiDataContoh() {
        daftar.add(new Barang("ATK-001", "Buku tulis", "Alat Tulis", 100, 5000));
        daftar.add(new Barang("ATK-002", "Pensil 2B", "Alat Tulis", 20, 3000));
        daftar.add(new Barang("ATK-003", "Penghapus", "Alat Tulis", 3, 2000));
        daftar.add(new Barang("ATK-004", "Penggaris", "Alat Tulis", 45, 4500));
        daftar.add(new Barang("ELK-001", "Kabel USB", "Elektronik", 15, 25000));
        daftar.add(new Barang("ELK-002", "Mouse", "Elektronik", 8, 85000));
        daftar.add(new Barang("ELK-003", "Flashdisk 32GB", "Elektronik", 12, 70000));
        daftar.add(new Barang("PRB-001", "Kursi plastik", "Perabot", 6, 120000));
        daftar.add(new Barang("PRB-002", "Meja belajar", "Perabot", 4, 350000));
        daftar.add(new Barang("PRB-003", "Rak buku", "Perabot", 2, 450000));
    }

    private void tambah() {
        // 1-3. Baca, validasi, bentuk objek Barang.
        Barang baru = bacaForm();
        if (baru == null) {
            return;
        }
        if (cariIndeksKode(baru.getKode()) >= 0) {
            tampilkanKesalahan("Kode " + baru.getKode()
                    + " sudah dipakai. Gunakan kode lain.", kodeField);
            return;
        }

        // 4. Perbarui koleksi, lalu model.
        daftar.add(baru);
        model.setData(daftar);
        bersihkanForm();
        tampilkanInfo("Barang " + baru.getKode() + " ditambahkan ke daftar (memori).");
    }

    private void ubah() {
        int barisModel = barisTerpilih();
        if (barisModel < 0) {
            tampilkanKesalahan("Belum ada baris dipilih. Pilih baris yang akan diubah.", null);
            return;
        }

        Barang baru = bacaForm();
        if (baru == null) {
            return;
        }
        int indeksSama = cariIndeksKode(baru.getKode());
        if (indeksSama >= 0 && indeksSama != barisModel) {
            tampilkanKesalahan("Kode " + baru.getKode()
                    + " sudah dipakai barang lain. Gunakan kode lain.", kodeField);
            return;
        }

        daftar.set(barisModel, baru);
        model.setData(daftar);
        pilihKode(baru.getKode());
        tampilkanInfo("Barang " + baru.getKode() + " diubah.");
    }

    private void hapus() {
        int barisModel = barisTerpilih();
        if (barisModel < 0) {
            tampilkanKesalahan("Belum ada baris dipilih. Pilih baris yang akan dihapus.", null);
            return;
        }

        Barang barang = model.getBarang(barisModel);
        int pilihan = JOptionPane.showConfirmDialog(frame,
                "Hapus barang " + barang.getKode() + " - " + barang.getNama() + "?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (pilihan != JOptionPane.YES_OPTION) {
            tampilkanInfo("Penghapusan dibatalkan.");
            return;
        }

        daftar.remove(barisModel);
        model.setData(daftar);
        bersihkanForm();
        tampilkanInfo("Barang " + barang.getKode() + " dihapus dari daftar.");
    }

    private void bersihkan() {
        bersihkanForm();
        tampilkanInfo("Form dikosongkan.");
    }

    // Membaca dan memvalidasi form. Hasilnya null jika ada isian yang salah.
    private Barang bacaForm() {
        String kode = kodeField.getText().trim();
        String nama = namaField.getText().trim();
        String teksJumlah = jumlahField.getText().trim();
        String teksHarga = hargaField.getText().trim();

        if (kode.isEmpty()) {
            tampilkanKesalahan("Kode wajib diisi. Contoh: ATK-005.", kodeField);
            return null;
        }
        if (nama.isEmpty()) {
            tampilkanKesalahan("Nama wajib diisi. Masukkan nama barang.", namaField);
            return null;
        }
        if (kategoriCombo.getSelectedIndex() == 0) {
            tampilkanKesalahan("Kategori belum dipilih. Pilih salah satu kategori.",
                    kategoriCombo);
            return null;
        }

        if (teksJumlah.isEmpty()) {
            tampilkanKesalahan("Jumlah wajib diisi. Masukkan bilangan bulat 0 atau lebih.",
                    jumlahField);
            return null;
        }
        int jumlah;
        try {
            jumlah = Integer.parseInt(teksJumlah);
        } catch (NumberFormatException e) {
            tampilkanKesalahan("Jumlah harus bilangan bulat. Contoh: 10.", jumlahField);
            return null;
        }
        if (jumlah < 0) {
            tampilkanKesalahan("Jumlah tidak boleh negatif. Masukkan 0 atau lebih.",
                    jumlahField);
            return null;
        }

        if (teksHarga.isEmpty()) {
            tampilkanKesalahan("Harga wajib diisi. Masukkan angka 0 atau lebih.", hargaField);
            return null;
        }
        // hanya angka, boleh minus di depan dan titik desimal
        if (!teksHarga.matches("-?\\d+(\\.\\d+)?")) {
            tampilkanKesalahan("Harga harus berupa angka. Contoh: 15000 atau 2500.50.",
                    hargaField);
            return null;
        }
        double harga = Double.parseDouble(teksHarga);
        if (harga < 0) {
            tampilkanKesalahan("Harga tidak boleh negatif. Masukkan 0 atau lebih.",
                    hargaField);
            return null;
        }

        return new Barang(kode, nama, (String) kategoriCombo.getSelectedItem(),
                jumlah, harga);
    }

    // Indeks view -> indeks model (sesuai Modul 10). -1 jika belum ada pilihan.
    private int barisTerpilih() {
        int barisView = tabel.getSelectedRow();
        if (barisView < 0) {
            return -1;
        }
        return tabel.convertRowIndexToModel(barisView);
    }

    // Posisi lama bisa berubah setelah data dimuat ulang; cari lagi berdasarkan kode.
    private void pilihKode(String kode) {
        int barisModel = cariIndeksKode(kode);
        if (barisModel < 0) {
            return;
        }
        int barisView = tabel.convertRowIndexToView(barisModel);
        if (barisView >= 0) {
            tabel.setRowSelectionInterval(barisView, barisView);
        }
    }

    private int cariIndeksKode(String kode) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).getKode().equalsIgnoreCase(kode)) {
                return i;
            }
        }
        return -1;
    }

    private void isiForm(Barang barang) {
        kodeField.setText(barang.getKode());
        namaField.setText(barang.getNama());
        kategoriCombo.setSelectedItem(barang.getKategori());
        jumlahField.setText(String.valueOf(barang.getJumlah()));
        hargaField.setText(String.valueOf(barang.getHarga()));
    }

    private void bersihkanForm() {
        kodeField.setText("");
        namaField.setText("");
        kategoriCombo.setSelectedIndex(0);
        jumlahField.setText("");
        hargaField.setText("");
        tabel.clearSelection();
        kodeField.requestFocusInWindow();
    }

    private void tampilkanInfo(String pesan) {
        pesanLabel.setForeground(Color.DARK_GRAY);
        pesanLabel.setText(pesan);
    }

    // field boleh null jika kesalahan tidak terkait satu isian
    private void tampilkanKesalahan(String pesan, java.awt.Component field) {
        pesanLabel.setForeground(Color.RED);
        pesanLabel.setText(pesan);
        if (field != null) {
            field.requestFocusInWindow();
            if (field instanceof JTextField) {
                ((JTextField) field).selectAll();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            T03 aplikasi = new T03();
            aplikasi.frame.setVisible(true);
        });
    }
}
