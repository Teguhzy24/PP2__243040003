package Pertemuan3.tugas;

public final class Barang {

    private final String kode;
    private final String nama;
    private final String kategori;
    private final int jumlah;
    private final double harga;

    public Barang(String kode, String nama, String kategori, int jumlah, double harga) {
        if (kode == null || kode.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode wajib diisi.");
        }
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama wajib diisi.");
        }
        if (kategori == null || kategori.trim().isEmpty()) {
            throw new IllegalArgumentException("Kategori wajib diisi.");
        }
        if (jumlah < 0) {
            throw new IllegalArgumentException("Jumlah tidak boleh negatif.");
        }
        if (harga < 0) {
            throw new IllegalArgumentException("Harga tidak boleh negatif.");
        }
        this.kode = kode.trim();
        this.nama = nama.trim();
        this.kategori = kategori.trim();
        this.jumlah = jumlah;
        this.harga = harga;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public String getKategori() {
        return kategori;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getHarga() {
        return harga;
    }

    // nilai persediaan = jumlah x harga
    public double getPersediaan() {
        return jumlah * harga;
    }
}

