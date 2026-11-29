public class CobaBarang {
    public static void main(String[] args) {
        Barang b = new Barang(101L, "  Buku tulis ", 20);
        System.out.println(b.getId() + " | " + b.getNama() + " | " + b.getStok());
        try {
            Barang invalidBarang = new Barang(102L, "Pensil", -5);
            System.out.println(invalidBarang.getNama());
        } catch (IllegalArgumentException e) {
            System.out.println("Ditolak: " + e.getMessage());
        }
    }
}