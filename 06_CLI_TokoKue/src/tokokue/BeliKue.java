package tokokue;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class BeliKue {
    public static void beliKue(Scanner input) {
        try (Connection conn = Koneksi.getConnection();
             Statement stmt = conn.createStatement()) {

            System.out.println("\n===== Beli Kue =====");

            while (true) {
                System.out.print("Masukkan kode kue (atau ketik 'X' untuk batal): ");
                String kodeKue = input.nextLine().trim();

                if (kodeKue.equalsIgnoreCase("X")) {
                    System.out.println("Pembelian dibatalkan.");
                    break;
                }

                // Query data kue
                String query = "SELECT kue_id, nama_kue, harga, stok FROM kue WHERE kode_kue = '" 
                                + kodeKue + "'";
                ResultSet rs = stmt.executeQuery(query);

                if (!rs.next()) {
                    System.out.println("Kode kue tidak ditemukan.");
                    continue;
                }

                int idKue = rs.getInt("kue_id");
                String nama = rs.getString("nama_kue");
                double harga = rs.getDouble("harga");
                int stok = rs.getInt("stok");

                System.out.println("Nama Kue : " + nama);
                System.out.println("Harga    : Rp. " + harga);
                System.out.println("Stok     : " + stok);

                int qty;
                while (true) {
                    System.out.print("Jumlah beli: ");
                    String inputQty = input.nextLine();
                    try {
                        qty = Integer.parseInt(inputQty);
                        if (qty <= 0) {
                            System.out.println("Jumlah harus lebih dari 0.");
                            continue;
                        }
                        if (qty > stok) {
                            System.out.println("Stok tidak mencukupi. Maksimal: " + stok);
                            continue;
                        }
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Jumlah harus angka bulat.");
                    }
                }

                double total = qty * harga;

                // Insert transaksi
                String insert = "INSERT INTO transaksi (kue_id, qty, total) VALUES (" 
                                + idKue + ", " + qty + ", " + total + ")";
                int rowsInserted = stmt.executeUpdate(insert);

                // Update stok
                String update = "UPDATE kue SET stok = stok - " + qty + " WHERE kue_id = " + idKue;
                int rowsUpdated = stmt.executeUpdate(update);

                if (rowsInserted > 0 && rowsUpdated > 0) {
                    System.out.println("Transaksi berhasil! Total bayar: Rp. " + total);
                } else {
                    System.out.println("Gagal mencatat transaksi.");
                }

                System.out.print("Beli lagi? [Y/T]: ");
                String ulang = input.nextLine();
                if (!ulang.equalsIgnoreCase("Y")) break;

            }
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan saat pembelian: " + e.getMessage());
        }
    }
}
