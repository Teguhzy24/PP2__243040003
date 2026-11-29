package Pertemuan3.Latihan;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class langkah1 {
    static void tampil() {
        Object[][] data = {
            {1, "Buku", 100},
            {2, "Pensil", 20},
            {3, "Penghapus", 3},
        };
        String[] kolom = {"ID", "Nama", "Stok"};

        DefaultTableModel model = new DefaultTableModel(data, kolom);
        JTable tabel = new JTable(model);

        JFrame f = new JFrame("Daftar Barang");
        f.add(new JScrollPane(tabel), BorderLayout.CENTER);
        f.setSize(400, 250);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(langkah1::tampil);   
    }
}
