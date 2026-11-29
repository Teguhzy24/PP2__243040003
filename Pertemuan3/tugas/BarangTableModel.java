package Pertemuan3.tugas;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class BarangTableModel extends AbstractTableModel {

    private final String[] kolom = {"Kode", "Nama", "Kategori", "Jumlah", "Harga", "Persediaan"};
    private List<Barang> data = new ArrayList<>();

    public void setData(List<Barang> sumber) {
        if (sumber == null) {
            throw new IllegalArgumentException("Daftar tidak boleh null.");
        }

        List<Barang> salinan = new ArrayList<>(sumber);
        for (Barang barang : salinan) {
            if (barang == null) {
                throw new IllegalArgumentException("Elemen tidak boleh null.");
            }
        }

        data = salinan;
        fireTableDataChanged();
    }

    public Barang getBarang(int barisModel) {
        return data.get(barisModel);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public String getColumnName(int kolomModel) {
        return kolom[kolomModel];
    }

    @Override
    public Class<?> getColumnClass(int kolomModel) {
        switch (kolomModel) {
            case 0:
                return String.class;
            case 1:
                return String.class;
            case 2:
                return String.class;
            case 3:
                return Integer.class;
            case 4:
                return Double.class;
            case 5:
                return Double.class;
            default:
                throw new IndexOutOfBoundsException(
                        "Kolom tidak dikenal: " + kolomModel);
        }
    }

    @Override
    public Object getValueAt(int barisModel, int kolomModel) {
        Barang barang = data.get(barisModel);
        switch (kolomModel) {
            case 0:
                return barang.getKode();
            case 1:
                return barang.getNama();
            case 2:
                return barang.getKategori();
            case 3:
                return barang.getJumlah();
            case 4:
                return barang.getHarga();
            case 5:
                return barang.getPersediaan();
            default:
                throw new IndexOutOfBoundsException(
                        "Kolom tidak dikenal: " + kolomModel);
        }
    }

    @Override
    public boolean isCellEditable(int barisModel, int kolomModel) {
        return false;
    }
}

