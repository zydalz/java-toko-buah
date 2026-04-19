package tokobuahdb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Scanner;

public class TokoBuahDB {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int jumlahBeli;
        double harga, bayar, diskon, totalPembayaran, kategoriHarga = 0;
        double diskonLimaPuluh = 0.5, diskonTigaPuluh = 0.3, diskonDuaPuluh = 0.2;
        String namaBuah, kodeBuah, diskonLabel;
        String kategori = "";
        String kiri, kanan;

        System.out.println("===========================");
        System.out.println("  TOKO BUAH 'SEGAR' ");
        System.out.println("===========================");
        
        // INPUT KODE
        System.out.println("KODE BUAH - KATEGORI <Ag, Jr, Mg>-<A, B, C>: ");
        kodeBuah = input.nextLine();

        int dash1 = kodeBuah.indexOf('-');

        if (kodeBuah.length() >= 4 && dash1 != -1) {
            kiri = kodeBuah.substring(0, dash1).trim(); // Ag
            kanan = kodeBuah.substring(dash1 + 1).trim(); // A
        } else {
            System.out.println("Silakan masukkan ulang input dengan format 'Xx-Y'");
            return;
        } 

        // Nama buah & harga
        if (kiri.equals("Ag")) {
            namaBuah = "Anggur";
            harga = 72000;
        } else if (kiri.equals("Jr")) {
            namaBuah = "Jeruk";
            harga = 40000;
        } else if (kiri.equals("Mg")) {
            namaBuah = "Mangga";
            harga = 30000;
        } else {
            System.out.println("Kode buah tidak tersedia!");
            return;
        }

        System.out.println("NAMA BUAH     : " + namaBuah);

        // Kategori
        if (kanan.equalsIgnoreCase("A")) {
            kategori = "Jumbo";
            kategoriHarga = 0.1 * harga;
        } else if (kanan.equalsIgnoreCase("B")) {
            kategori = "Sedang";
            kategoriHarga = 0.05 * harga;
        } else if (kanan.equalsIgnoreCase("C")) {
            kategori = "Kecil";
            kategoriHarga = 0;
        } else {
            System.out.println("Kategori tidak tersedia!");
            return;
        }

        harga = harga + kategoriHarga;
        System.out.println("KATEGORI      : " + kategori);
        System.out.println("HARGA (Kg)    : Rp." + harga);

        // INPUT JUMLAH BELI
        System.out.print("JML. BELI (Kg): ");
        jumlahBeli = input.nextInt();
        input.nextLine(); // buffer

        if (jumlahBeli <= 0) {
            System.out.println("Jumlah beli tidak valid!");
            return;
        }

        // Bayar
        bayar = harga * jumlahBeli;
        System.out.println("BAYAR         : Rp." + bayar);

        // Diskon
        if (bayar >= 1000000) {
            diskonLabel = "50%";
            diskon = bayar * diskonLimaPuluh;
        } else if (bayar >= 500000) {
            diskonLabel = "30%";
            diskon = bayar * diskonTigaPuluh;
        } else if (bayar >= 300000) {
            diskonLabel = "20%";
            diskon = bayar * diskonDuaPuluh;
        } else {
            diskonLabel = "0%";
            diskon = 0;
        }

        totalPembayaran = bayar - diskon;

        System.out.println("DISKON (" + diskonLabel + ")  : Rp." + diskon);
        System.out.println("===========================");
        System.out.println("TOTAL BAYAR   : Rp." + totalPembayaran);
        System.out.println("");

       // ========== KONEKSI DATABASE ==========
        try {
            // Langkah koneksi ke DB
            Connection conn = Koneksi.getConnection();

            Statement st = conn.createStatement();
            String sql = "SELECT * FROM buah ";
            ResultSet rs = st.executeQuery(sql);
            
            System.out.println("Daftar Buah:");
                // Header tabel
                System.out.printf(
                        "%-10s %-20s %12s %6s%n",   // lebar kolom
                        "Kode Buah", "Nama Buah", "Kategori","Harga");
                System.out.printf(
                        "%-10s %-20s %12s %6s%n",
                        "---------", "--------------------", "------------", "------");
            
            // Data
            while (rs.next()) {
                System.out.printf(
                        "%-10s %-20s %12s %6s%n",
                        rs.getString("kode_buah"),          // kolom 1 – rata kiri, lebar 10
                        rs.getString("nama_buah"),          // kolom 2 – rata kiri, lebar 20
                        rs.getString("kategori"),             // kolom 3 – rata kanan, 2 desimal, lebar 12
                        rs.getDouble("harga"));                // kolom 4 – rata kanan, lebar 6
            }
            

            System.out.println("Data berhasil ditampilkan dari database MySQL.");
            st.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Gagal menampilkan data dari database: " + e.getMessage());
        }

        System.out.println("\nTerima kasih telah berbelanja di Toko Buah 'Segar'!");
        input.close();
    }
}

