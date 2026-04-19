import java.util.Scanner;

public class TokoBuahArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int maxTransaksi = 100;

        // Array untuk menyimpan data transaksi
        String[] kodeBuahArr = new String[maxTransaksi];
        String[] namaBuahArr = new String[maxTransaksi];
        double[] hargaArr = new double[maxTransaksi];
        int[] jumlahBeliArr = new int[maxTransaksi];
        double[] bayarArr = new double[maxTransaksi];
        double[] diskonArr = new double[maxTransaksi];
        double[] totalBayarArr = new double[maxTransaksi];

        int indexTransaksi = 0;
        double totalPendapatan = 0;
        String verifikasi = "Y";  // Inisialisasi 'verifikasi' dengan nilai default.

        System.out.println("======================");
        System.out.println("   TOKO BUAH 'SEGAR'");
        System.out.println("======================");

        // Memulai loop transaksi
        do {
            // Input Kode Buah
            System.out.print("KODE BUAH (Ag, Jr, Mg): ");
            String kodeBuah = input.nextLine();

            String namaBuah = "";
            double harga = 0;

            // Menentukan nama buah dan harga berdasarkan kode buah
            if (kodeBuah.equals("Ag")) {
                namaBuah = "Anggur";
                harga = 72000;
            } else if (kodeBuah.equals("Jr")) {
                namaBuah = "Jeruk";
                harga = 40000;
            } else if (kodeBuah.equals("Mg")) {
                namaBuah = "Mangga";
                harga = 30000;
            } else {
                System.out.println("Kode buah tidak tersedia!");
                continue; // Lewati iterasi jika kode buah tidak valid
            }

            // Menanyakan jumlah pembelian 
            System.out.print("JML. BELI (Kg): ");
            int jumlahBeli = input.nextInt();
            input.nextLine(); // Membersihkan buffer input

            if (jumlahBeli <= 0) {
                System.out.println("Jumlah beli tidak valid!");
                continue; // Lewati input jumlah yang tidak valid
            }

            // Menanyakan tambahan data transaksi
            System.out.print("Ada data lagi [Y/T]?... ");
            verifikasi = input.nextLine();

            // Menghitung total pembayaran dan diskon
            double bayar = harga * jumlahBeli;
            double diskon = 0;
            if (bayar >= 1000000) {
                diskon = bayar * 0.5;
            } else if (bayar >= 500000) {
                diskon = bayar * 0.3;
            } else if (bayar >= 300000) {
                diskon = bayar * 0.2;
            }

            double totalPembayaran = bayar - diskon;

            // Menyimpan data transaksi ke dalam array
            kodeBuahArr[indexTransaksi] = kodeBuah;
            namaBuahArr[indexTransaksi] = namaBuah;
            hargaArr[indexTransaksi] = harga;
            jumlahBeliArr[indexTransaksi] = jumlahBeli;
            bayarArr[indexTransaksi] = bayar;
            diskonArr[indexTransaksi] = diskon;
            totalBayarArr[indexTransaksi] = totalPembayaran;

            totalPendapatan += totalPembayaran; // Menambahkan total pendapatan
            indexTransaksi++; // Pindah ke transaksi berikutnya

        } while (verifikasi.equalsIgnoreCase("Y") && indexTransaksi < maxTransaksi);


        System.out.println("No.   Kode Buah    Nama Buah     Harga/kg    jml. Beli    Bayar       Diskon        T.Bayar");
        System.out.println("==================================================================================================");
        for (int i = 0; i < indexTransaksi; i++) {
        System.out.println((i + 1) + ". " +  "      " +  kodeBuahArr[i] + "         " + namaBuahArr[i] +  "      Rp." + hargaArr[i] + 
        "      " + jumlahBeliArr[i] +  "     Rp." + bayarArr[i] + "    " +  diskonArr[i]  +  "     Rp." + totalBayarArr[i]);
        }
        System.out.println("==================================================================================================");

        // Output Total Pendapatan: Menampilkan total pendapatan dari seluruh transaksi
        System.out.printf("Total pendapatan     : ", totalPendapatan);
        
        // Output Penutupan
        System.out.println("Terima kasih telah berbelanja di Toko Buah 'Segar'!");

        input.close();
    }
}