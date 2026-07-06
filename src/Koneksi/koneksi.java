package koneksi; // Sesuaikan nama package dengan folder kamu jika diperlukan

import java.sql.*;

public class koneksi {
    
    // Tambahkan 'static' agar bisa dipanggil di dalam method static
    private static Connection koneksi; 
    
    public static Connection connect() {
        try {
            // Perbaikan tanda kurung dan ejaan jdbc
            Class.forName("com.mysql.jdbc.Driver"); 
            System.out.println("berhasil konek");
        } catch (ClassNotFoundException ex) {
            // Perbaikan tanda kurung
            System.out.println("gagal konek: " + ex); 
        }
        
        String url = "jdbc:mysql://localhost/penjualan";
        
        try {
            // Perbaikan ejaan getConnection
            koneksi = DriverManager.getConnection(url, "root", ""); 
            System.out.println("berhasil koneksi database");
        } catch (SQLException ex) {
            // Perbaikan syntax pemanggilan System.out.println
            System.out.println("gagal koneksi woy: " + ex); 
        }
        
        return koneksi;
    }
}