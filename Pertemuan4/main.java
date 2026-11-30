
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class main {

    public static void main(String[] args) {
        String sql = "SELECT id, nama, stock FROM barang";

        try (Connection koneksi = database.buka(); Statement perintah = koneksi.createStatement(); ResultSet hasil = perintah.executeQuery(sql)) {

            System.out.println("ID | Nama | Stock");
            while (hasil.next()) {
                int id = hasil.getInt("id");
                String nama = hasil.getString("nama");
                int stock = hasil.getInt("stock");
                System.out.println(id + " | " + nama + " | " + stock);
            }

        } catch (SQLException e) {
            System.out.println("Gagal: " + e.getMessage());
        }
    }
}
