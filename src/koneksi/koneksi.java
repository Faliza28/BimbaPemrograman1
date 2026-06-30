package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;

public class koneksi {
    
    public static Connection koneksi() {
        try {
            // Registrasi atau pemanggilan Driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            // Mengatur URL database, user, dan password MySQL
            String url = "jdbc:mysql://localhost:3306/db_bimba";
            String user = "root";
            String pass = ""; // Kosongkan jika XAMPP Anda tidak memakai password
            
            // Membuat koneksi ke database
            Connection conn = DriverManager.getConnection(url, user, pass);
            return conn;
            
        } catch (Exception e) {
            // Menampilkan pesan error jika koneksi gagal
            System.out.println("Koneksi gagal: " + e.getMessage());
            return null;
        }
    }
}