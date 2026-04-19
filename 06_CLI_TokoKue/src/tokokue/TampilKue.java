package tokokue;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TampilKue {
    public static void tampilkanData() {
        Connection conn = Koneksi.getConnection();
       
        System.out.println("\n===== TampilkanData =====");

        try {
            Statement st = conn.createStatement();
            String sql = "SELECT * FROM kue";
            ResultSet rs = st.executeQuery(sql);

            System.out.println("Daftar Kue:");
                // Header tabel
                System.out.printf(
                        "%-10s %-20s %12s %6s%n",   // lebar kolom
                        "Kode Kue", "Nama Kue", "Harga", "Stok");
                System.out.printf(
                        "%-10s %-20s %12s %6s%n",
                        "---------", "--------------------", "------------", "------");
            
            // Data
            while (rs.next()) {
                System.out.printf(
                        "%-10s %-20s %12.2f %6d%n",
                        rs.getString("kode_kue"),          // kolom 1 – rata kiri, lebar 10
                        rs.getString("nama_kue"),          // kolom 2 – rata kiri, lebar 20
                        rs.getDouble("harga"),             // kolom 3 – rata kanan, 2 desimal, lebar 12
                        rs.getInt("stok"));                // kolom 4 – rata kanan, lebar 6
            }
            
            System.out.println("Data berhasil ditampilkan.");
            
            st.close();
            conn.close();
        } catch (Exception e) {
            System.out.println("Gagal menampilkan data: " + e.getMessage());
        }
    }
}