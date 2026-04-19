package tokokue;

import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class EditKue {
    public static void editStok(Scanner input) {
        Connection conn = Koneksi.getConnection();
        
        System.out.println("\n===== Edit Kue =====");

        System.out.print("Masukkan Kode Kue : ");
        String kode = input.nextLine();
        System.out.print("Masukkan Stok Baru: ");
        int stokBaru = input.nextInt();

        try {
            Statement st = conn.createStatement();
            String sql = "UPDATE kue SET stok = '" + stokBaru + "' WHERE kode_kue = '" + kode + "'";
            st.executeUpdate(sql);
            System.out.println("Data berhasil diperbarui.");
            
            st.close();
            conn.close();
        } catch (Exception e) {
            System.out.println("Gagal memperbarui data: " + e.getMessage());
        }
    }
}