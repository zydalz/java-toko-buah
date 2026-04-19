package tokokue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class AddKue {
    public static void simpanKue(Scanner input) {
        try (
                Connection conn = Koneksi.getConnection()) {

                int stok;
                double hargaKue, bayar, total, harga;
                String kode, namaKue;
                String verifikasi = "Y";

                System.out.println("\n===== Tambah Kue =====");

                do {
                    System.out.print("Kode kue   : ");
                    kode = input.nextLine().trim();

                    System.out.print("Nama kue   : ");
                    String nama = input.nextLine();

                    System.out.print("Harga Rp   : ");
                    harga = input.nextDouble();

                    System.out.print("Stok awal  : ");
                    stok = input.nextInt();

                    input.nextLine(); // Membersihkan buffer input
                    
                    String sql = "INSERT INTO kue (kode_kue, nama_kue, harga, stok) VALUES (?,?,?,?)";
                    try (PreparedStatement ps = conn.prepareStatement(sql)) {
                        ps.setString(1, kode);
                        ps.setString(2, nama);
                        ps.setDouble(3, harga);
                        ps.setInt   (4, stok);
                        ps.executeUpdate();
                    }
                    System.out.println("Kue berhasil ditambahkan!");

                    // Menanyakan tambahan data kue
                    System.out.println("Ada data lagi [Y/T]?... ");
                    verifikasi = input.nextLine();
            
        } while (verifikasi.equalsIgnoreCase("Y"));
        
        } catch (Exception e) {
            System.out.println("Error tambah kue: " + e.getMessage());
        }
    }

}