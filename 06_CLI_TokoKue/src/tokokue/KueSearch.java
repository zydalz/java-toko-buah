package tokokue;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Scanner;

public class KueSearch {
    public static void cariKue(Scanner input) {  
        
        System.out.println("\n===== Cari Kue =====");

        System.out.print("Masukkan Kode Kue : ");
        String kode = input.nextLine();
 
        try {
            Connection conn = Koneksi.getConnection();
            Statement st = conn.createStatement();
            
            String sql = "SELECT * FROM kue WHERE kode_kue = '" + kode + "' ";
            ResultSet rs = st.executeQuery(sql);
            
            if(rs.next()) {
                System.out.println("\nKue ditemukan: ");
                System.out.println(rs.getString("kode_kue") + " | " +
                                   rs.getString("nama_kue") + " | " +
                                   rs.getDouble("harga") + " | " +
                                   rs.getInt("stok"));
            } else {
                 System.out.println("Kue dengan kode " + kode + " tidak ditemukan. ");
            }
            
            System.out.println("Data berhasil ditemukan.");
            rs.close();
            st.close();
            conn.close();
            
            } catch (Exception e) {
            System.out.println("Terjadi kesalahan saat mencari kue: "+ e.getMessage());
        }
    }
}
