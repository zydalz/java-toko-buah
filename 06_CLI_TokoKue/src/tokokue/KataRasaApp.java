package tokokue;

/**
 *
 * @author Ziyad
 */
import java.util.Scanner;

public class KataRasaApp {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int pilihan;

        do {
            System.out.println("\n======================");
            System.out.println(" Menu Toko Kue KataRasa ");
            System.out.println("======================");
            System.out.println("1. Tambah Kue");
            System.out.println("2. Edit Stok");
            System.out.println("3. Hapus Kue");
            System.out.println("4. Tampilkan Semua Kue");
            System.out.println("5. Cari Kue");
            System.out.println("6. Beli Kue");
            System.out.println("7. Lihat Transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); // buffer

            switch (pilihan) {
                case 1 -> AddKue.simpanKue(input);
                case 2 -> EditKue.editStok(input);
                case 3 -> HapusKue.hapusKue(input);
                case 4 -> TampilKue.tampilkanData();
                case 5 -> KueSearch.cariKue(input);
                case 6 -> BeliKue.beliKue(input);
                case 7 -> RiwayatTrans.riwayatTrans();
                case 0 -> System.out.println("Terima kasih!");
                default -> System.out.println("Menu tidak tersedia.");
            }
        } while (pilihan != 0);
        
        input.close();
    }
}
