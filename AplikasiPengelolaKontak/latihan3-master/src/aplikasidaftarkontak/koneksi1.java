package aplikasidaftarkontak;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Koneksi SQLite untuk Aplikasi Daftar Kontak
 * @author Ihsan auliadi Nugraha
 */
public class koneksi1 {
    private static Connection conn;

    public static Connection koneksiDB() {
        try {
            if (conn == null || conn.isClosed()) {
                // Lokasi file database (otomatis dibuat jika belum ada)
                String url = "jdbc:sqlite:contacts.db";
                Class.forName("org.sqlite.JDBC");
                conn = DriverManager.getConnection(url);
                System.out.println("Koneksi ke SQLite berhasil!");
            }
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Koneksi Gagal: " + e.getMessage());
        }
        return conn;
    }
}
