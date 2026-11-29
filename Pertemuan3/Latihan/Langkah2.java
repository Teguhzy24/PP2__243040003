
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class Langkah2 {

    static void tampil() {
        Object[][] data = {
            {1, "Buku", "100"},
            {2, "Pensil", 20},
            {3, "Penghapus", 3}
        };
        String[] kolom = {"ID", "Nama", "Stok"};

        DefaultTableModel model = new DefaultTableModel(data, kolom) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int c) {
                return c == 1 ? String.class : Integer.class;
            }
        };
        JTable tabel = new JTable(model);
        tabel.setAutoCreateRowSorter(true);

        JFrame f = new JFrame("Daftar barang");
        f.add(new JScrollPane(tabel), BorderLayout.CENTER);
        f.setSize(400, 250);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Langkah2::tampil);
    }
}

