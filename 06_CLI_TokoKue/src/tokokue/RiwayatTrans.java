package tokokue;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class RiwayatTrans {
    public static void riwayatTrans() {
        try (Connection conn = Koneksi.getConnection()) {
            System.out.println("\n===== Lihat Transaksi =====");

            Statement st = conn.createStatement();
            String sql =
                    "SELECT k.kode_kue, k.nama_kue, k.harga, k.stok " +
                    "FROM transaksi t " +
                    "JOIN kue k ON t.kue_id = k.kue_id " +
                    "ORDER BY t.id_trans DESC";
            ResultSet rs = st.executeQuery(sql);

            boolean kosong = true;

            // Header seperti permintaan
            System.out.printf(
                    "%-10s %-20s %12s %6s%n",
                    "Kode Kue", "Nama Kue", "Harga", "Stok");
            System.out.printf(
                    "%-10s %-20s %12s %6s%n",
                    "---------", "--------------------", "------------", "------");

            while (rs.next()) {
                kosong = false;
                System.out.printf(
                        "%-10s %-20s %12.2f %6d%n",
                        rs.getString("kode_kue"),
                        rs.getString("nama_kue"),
                        rs.getDouble("harga"),
                        rs.getInt("stok"));
            }

            if (kosong) {
                System.out.println("(Belum ada transaksi)");
            }

            rs.close();
            st.close();

            System.out.println("\nRiwayat berhasil ditampilkan.");

        } catch (Exception e) {
            System.out.println("\nGagal menampilkan riwayat: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
