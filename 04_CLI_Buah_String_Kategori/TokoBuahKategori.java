import java.util.Scanner;

public class TokoBuahKategori {
    public static void main (String[] args){

        Scanner input = new Scanner (System.in);

        // DEKLARASI VAR
        int jumlahBeli;
        double harga, bayar, diskon, totalPembayaran, kategoriHarga = 0;
        double diskonLimaPuluh = 0.5, diskonTigaPuluh = 0.3, diskonDuaPuluh = 0.2;
        String namaBuah, kodeBuah, diskonLabel;
        String Jumbo="", Sedang="", Kecil ="";
        String kategori = null;
        String kiri, kanan;

        // MENU AWAL
        System.out.println("===========================");
        System.out.println("     TOKO BUAH 'SEGAR' ");
        System.out.println("===========================");

        // INPUT USER
        System.out.println("KODE BUAH - KATEGORI <Ag, Jr, Mg> - <A, B, C>: ");
        kodeBuah = input.nextLine();

        // Validasi panjang input
        if (kodeBuah.length() >= 5 && kodeBuah.contains("-")) {
            kiri = kodeBuah.substring(0, 2); // Mengambil 2 karakter pertama (Ag misalnya)
            kanan = kodeBuah.substring(5);   // Mengambil karakter setelah simbol "-" (A misalnya)
            
            } else {
            System.out.println("Silakan masukkan ulang input dengan format 'Zz - y'.");
            return;
        }

        // NAMA BUAH & HARGA
        if (kiri.equals("Ag")) { 
            namaBuah = "Anggur";
            harga = 72000; //Rp.72.000

        } else if (kiri.equals("Jr")) {
            namaBuah = "Jeruk";
            harga = 40000; // Rp.40.000

        } else if (kiri.equals("Mg")) {
            namaBuah = "Mangga";
            harga = 30000; // Rp.30.000

        } else {
            System.out.println("Kode buah tidak tersedia!");
            return;
        }
        // Mencetak Nama Buah
        System.out.println("NAMA BUAH     : " + namaBuah);


        // Kategori Buah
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
        }

        // Harga setelah kategori
        harga = harga - kategoriHarga;
        // Mencetak Kategori yang dipilih
        System.out.println("KATEGORI      : " + kategori);
        // Mencetak Harga Buah KG=g
        System.out.println("HARGA (Kg)    : Rp." + harga);

        // JUMLAH BELI BUAH
        System.out.print("JML. BELI (Kg): ");
        jumlahBeli = input.nextInt();
        // clear buffer
        input.nextLine(); 
        // validasi jumlah beli
        if (jumlahBeli <= 0) {
            System.out.println("Jumlah beli tidak valid!");
            return; // Keluar jika input jumlah beli tidak valid
        }

        // BAYAR
        bayar = harga * jumlahBeli;
        System.out.println("BAYAR         : Rp." + bayar);

        // DISKON
        if (bayar >= 1000000) {
            diskonLabel = "50%";
            diskon = bayar * diskonLimaPuluh; //50%
        } else if (bayar >= 500000) {
            diskonLabel = "30%";
            diskon = bayar * diskonTigaPuluh; // 30%
        } else if (bayar >= 300000) {
            diskonLabel = "20%";
            diskon = bayar * diskonDuaPuluh; // 20%
        } else {
            diskonLabel = "0%";
            diskon = 0;
        }

        // Menambahkan total pendapatan
        totalPembayaran = bayar - diskon;
        // Mencetak Diskon
        System.out.println("DISKON (" + diskonLabel + ")  : Rp." + diskon);

        // TOTAL
        System.out.println("===========================");
        System.out.println("TOTAL BAYAR   : Rp." + totalPembayaran);

        System.out.println("");

        // Output Penutupan
        System.out.println("Terima kasih telah berbelanja di Toko Buah 'Segar'!");

        input.close(); // Menutup scanner
    }
}

