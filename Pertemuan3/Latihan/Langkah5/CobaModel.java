//Langkah6
import java.awt.BorderLayout;
import java.util.Arrays;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;

public class CobaModel {
    static void tampil() {
        BarangTableModel model = new BarangTableModel();
        model.setData(Arrays.asList(
                new Barang(101L, "Buku tulis", 20),
                new Barang(102L, "Pensil", 5),
                new Barang(103L, "Penghapus", 12)));

        JTable tabel = new JTable(model);
        tabel.setAutoCreateRowSorter(true);

        JFrame f = new JFrame("Coba model");
        f.add(new JScrollPane(tabel), BorderLayout.CENTER);
        f.setSize(400, 250);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CobaModel::tampil);
    }
}