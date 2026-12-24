package MainMain;
import java.util.Scanner;

public class room {
    private String[] jenisKamar = {"Standar Room", "Superior Room", "Deluxe Room"};
    private int[] hargaKamar = {450000, 750000, 1000000};

    public String getJenis(int pilihan){
        if (pilihan >= 1 && pilihan <= 3){
            return jenisKamar[pilihan - 1];
        }
        return "Tidak Valid";
    }

    public int getharga(int pilihan){
        if (pilihan >= 1 && pilihan <= 3){
            return hargaKamar[pilihan - 1];
        }
        return 0;
    }

    void kamar(Scanner input){
        int pilihan;
        try {
            System.out.println("1. Standar Room");
            System.out.println("2. Superior Room");
            System.out.println("3. Deluxe Room");
            System.out.print("Masukan Pilihan: ");
            pilihan = input.nextInt();

            switch (pilihan){
                case 1:
                    System.out.println("\nSTANDAR ROOM");
                    System.out.println("Keuntungan : ");
                    System.out.println("1. tempat tidur untuk 1 orang (Single bed) ");
                    System.out.println("2. pendingin ruangan (AC)");
                    System.out.println("3. koneksi internet (Wi-Fi)");
                    System.out.println("4. Shower biasa tanpa pengatur suhu");
                    System.out.println("Harga : 450.000");
                    break;

                case 2:
                    System.out.println("\nSUPERIOR ROOM");
                    System.out.println("Keuntungan: ");
                    System.out.println("1. Double bed");
                    System.out.println("2. Mesin Pembuat Kopi/teh");
                    System.out.println("4. Shower, dengan pengatur suhu");
                    System.out.println("5. pendingin ruangan (AC)");
                    System.out.println("6. koneksi internet (Wi-Fi)");
                    System.out.println("7. TV 32 INCH");
                    System.out.println("Harga: 750.000 (Permalam)");
                    break;

                case 3:
                    System.out.println("\nDELUXE ROOM");
                    System.out.println("Keuntungan: ");
                    System.out.println("1. Bed King Size");
                    System.out.println("2. Safe vault");
                    System.out.println("3. Mesin Pembuat Kopi/teh");
                    System.out.println("4. Sarapan & Makan siang");
                    System.out.println("5. pendingin ruangan (AC)");
                    System.out.println("6. koneksi internet (Wi-Fi)");
                    System.out.println("7. TV 42 INCH");
                    System.out.println("8. Pemandangan Lebih Indah");
                    System.out.println("Harga: 1.000.000");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } catch (Exception e) {
            System.out.println("Input harus angka!");
            input.nextLine();
        }
    }
}