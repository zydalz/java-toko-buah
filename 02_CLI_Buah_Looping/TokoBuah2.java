import java.util.Scanner;

public class TokoBuah2 {
    public static void main (String[] args){
        Scanner input = new Scanner (System.in);

        // DEKLARASI VAR
        int jumlahBeli, nomorTransaksi = 1;
        double harga = 0;
        double bayar, diskon, totalPembayaran, totalPendapatan = 0;
        double diskonLimaPuluh = 0.5, diskonTigaPuluh = 0.3, diskonDuaPuluh = 0.2;
        String namaBuah = "", kodeBuah, verifikasi = "Y"; // 'Y' memulai loop pertama 

        // MENU AWAL\
        System.out.println("======================");
        System.out.println("   TOKO BUAH 'SEGAR'");
        System.out.println("======================");

        do {
        // INPUT USER
        System.out.println("KODE BUAH (Ag, Jr, Mg): ");
        kodeBuah = input.nextLine();

        // VAR & HARGA
        if (kodeBuah.equals("Ag")) { 
            namaBuah = "Anggur";
            harga = 72000; //Rp.72.000

        } else if (kodeBuah.equals("Jr")) {
            namaBuah = "Jeruk";
            harga = 40000; // Rp.40.000

        } else if (kodeBuah.equals("Mg")) {
            namaBuah = "Mangga";
            harga = 30000; // Rp.30.000

        } else {
            System.out.println("Kode buah tidak tersedia!");
        }

        // JUMLAH BELI BUAH
        System.out.print("JML. BELI (Kg): ");
        jumlahBeli = input.nextInt();
        // clear buffer
        input.nextLine(); 
        // validasi jumlah beli
        if (jumlahBeli <= 0) {
            System.out.println("Jumlah beli tidak valid!");
            continue;  // Langsung menuju ke iterasi berikutnya
        }

        // BAYAR
        bayar = harga * jumlahBeli;

        // DISKON
        if (bayar >= 1000000) {
            diskon = bayar * diskonLimaPuluh; //50%
        } else if (bayar >= 500000) {
            diskon = bayar * diskonTigaPuluh; // 30%
        } else if (bayar >= 300000) {
            diskon = bayar * diskonDuaPuluh; // 20%
        } else {
            diskon = 0;
        }

        // Rumus total pembayaran
        totalPembayaran = bayar - diskon;

        // Output transaksi
        System.out.println("No.   Kode Buah    Nama Buah     Harga/kg    jml. Beli    Bayar       Diskon        T.Bayar");
        System.out.println("==================================================================================================");
        System.out.println(nomorTransaksi + ". " +  "      " + kodeBuah + "         " + namaBuah +  "      Rp." + harga + 
        "      " + jumlahBeli +  "     Rp." + bayar + "    " + diskon  +  "     Rp." + totalPembayaran);
        System.out.println("==================================================================================================");
        
        // Tambahkan total pendapatan
        totalPendapatan += totalPembayaran;

        // Menampilkan total pendapatan
        System.out.println("Total pendapatan: " + totalPendapatan);

        // Verifikasi lanjut transaksi
        System.out.println("Ada data lagi [Y/T]?...");
        verifikasi = input.nextLine();

        nomorTransaksi++; // Increment nomor transaksi setelah setiap transaksi selesai
            
        } while (verifikasi.equalsIgnoreCase("Y"));

        
    // Menutup program
    System.out.println("Terima kasih telah berbelanja di Toko Buah 'Segar'!");

    input.close(); // Menutup scanner
    }
}

