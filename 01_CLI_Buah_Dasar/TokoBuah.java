import java.util.Scanner;

public class TokoBuah {
    public static void main (String[] args){

        Scanner input = new Scanner (System.in);

        // DEKLARASI VAR
        int jumlahBeli;
        double harga, bayar, diskon, totalPembayaran;
        String namaBuah, kodeBuah;

        // MENU AWAL
        System.out.println("TOKO BUAH 'SEGAR'");
        System.out.println("======================");

        // INPUT USER
        System.out.println("KODE BUAH (Ag, Jr, Mg) : ");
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
            System.out.println("Buah tidak tersedia!");
            input.close();
            return; // Keluar program jika kode tidak valid
        }

        System.out.println("NAMA BUAH : " + namaBuah);
        System.out.println("HARGA/Kg : RP." + harga);

        // JUMLAH BELI BUAH
        System.out.print("JML. BELI (Kg) : ");
        jumlahBeli = input.nextInt();

        if (jumlahBeli <= 0) {
            System.out.println("Jumlah beli tidak valid!");
            input.close();
            return; // Keluar jika input jumlah beli tidak valid
        }

        // BAYAR
        bayar = harga * jumlahBeli;
        System.out.println("BAYAR : Rp." + bayar);

        // DISKON
        if (bayar >= 300000 && bayar < 500000) {
            diskon = 2.0 / 100 * bayar;
            System.out.println("DISKON: 2% (" + "Rp." + diskon + " dihemat)");
        } else if (bayar >= 500000 && bayar < 1000000) {
            diskon = 3.0 / 100 * bayar;
            System.out.println("DISKON: 3% (" + "Rp." + diskon + " dihemat)");
        } else if (bayar >= 1000000) {
            diskon = 5.0 / 100 * bayar;
            System.out.println("DISKON: 5% (" + "Rp." + diskon + " dihemat)");
        } else {
            diskon = 0;
            System.out.println("DISKON: 0% (Tidak ada diskon)");
        }

        totalPembayaran = bayar - diskon;

        // TOTAL
        System.out.println("======================");
        System.out.println("TOTAL BAYAR : Rp." + totalPembayaran);

        input.close(); // Menutup scanner
    }
}