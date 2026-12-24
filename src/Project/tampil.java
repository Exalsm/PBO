package Project;
import java.util.Scanner;
public class tampil {
    private String email;
    private int hrga ;
    private int hri;
    private long bayar;
    private int pilihan;
    private int jenis;
      
    static long total(long harga, int hari) { // fungsi & parameter
        return harga * hari;
    }
        
        void menu(Scanner input ,Data D ,room R){ 
        System.out.println("==== Welcome to Hotel ====");

        do {
           System.out.println("Pilih Tipe Kamar:");
            System.out.println("1. Standar Room  - Rp 450.000 / malam");
            System.out.println("2. Superior Room - Rp 750.000 / malam");
            System.out.println("3. Deluxe Room   - Rp 1.000.000 / malam");
            System.out.print("Masukkan Tipe Kamar (1-3): ");
            jenis = input.nextInt();
            if (jenis >= 1 && jenis <= 3){
                hrga = R.getharga(jenis);
                System.out.println("Anda Memilih " + R.getJenis(jenis));
            }else {
                System.out.println("Invalid Input");
            }
        } while (jenis < 1 || jenis > 3);
        
        //input data penyewa
        
        System.out.println("\n==== Data Penyewa ====");
        input.nextLine();
        System.out.print("Masukan Nama Penyewa: ");
        String Penyewa = input.nextLine();
        System.out.print("Masukan No Telepon: ");
        String hp = input.nextLine();
        System.out.print("Masukan No Ktp: ");
        String ktp = input.nextLine();
        System.out.print("Masukan Email: ");
        email = input.nextLine();
        D.setPenyewa(Penyewa, email, hp, ktp);
        
        System.out.print("\nMasukan Durasi Hari Menginap (Permalam): ");
        hri = input.nextInt();
        
        System.out.println("Total Harga yang harus di bayar: " + total(hrga, hri));
        
        //Pembayaran (Cash or Transfer)
        
        payment metodeBayar;
        do {
            System.out.println("\n==== Pilih Metode Pembayaran ====");
            System.out.println("1. Cash");
            System.out.println("2. Transfer");
            System.out.print("Pilihan (1-2): ");
            pilihan = input.nextInt();
            
            if (pilihan == 1) {
                metodeBayar = new cash(D.getPenyewa(), total(hrga, hri));
                do {
                    System.out.print("Masukan Nominal Uang: ");
                    bayar = input.nextLong();
                    metodeBayar.prosesBayar(bayar);
                } while (bayar < total(hrga, hri));
            } else if (pilihan == 2) {
                metodeBayar = new transfer(D.getPenyewa(), total(hrga, hri));
                metodeBayar.namaPemilik();
                ((transfer) metodeBayar).aset();
                do {
                    System.out.print("Masukan Nominal Transfer: ");
                    bayar = input.nextLong();
                    metodeBayar.prosesBayar(bayar);
                } while (bayar != total(hrga, hri));
            } else {
                System.out.println("Invalid input!");
            }
        } while (pilihan != 1 && pilihan != 2);
        
        
        //Informasi Penyewa
        System.out.println("\n==== Detail Penyewaan ==== ");
        System.out.println("Nama penyewa: " + D.getPenyewa());
        System.out.println("No Telp: " + D.gethp());
        System.out.println("No Ktp: " + D.getktp());
        System.out.println("Email: " + D.getEmail());
        System.out.println("Tipe Kamar: " + R.getJenis(jenis));
        System.out.println("Durasi Menginap: " + hri + " Hari");
        System.out.println("============================");
    } 
}