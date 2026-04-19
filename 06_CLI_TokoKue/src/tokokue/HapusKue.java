package tokokue;

import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class HapusKue {
    public static void hapusKue(Scanner input) {
        Connection conn = Koneksi.getConnection();
        
        String verifikasi = "Y";
        
        System.out.println("\n===== Hapus Kue =====");
        try {
             do {
                System.out.print("Masukkan Kode Kue yang akan dihapus: ");
                String kode = input.nextLine();
        
                Statement st = conn.createStatement();
                String sql = "DELETE FROM kue WHERE kode_kue = '" + kode + "'";
                st.executeUpdate(sql);
                System.out.println("Data berhasil dihapus.");

                st.close();
                conn.close();
                
                // Menanyakan hapus data kue berulang
                System.out.println("Ada data lagi yang ingin dihapus [Y/T]?... ");
                verifikasi = input.nextLine();
                
        } while (verifikasi.equalsIgnoreCase("Y"));
        
            
        } catch (Exception e) {
            System.out.println("Gagal menghapus data: " + e.getMessage());
        }
    }
}