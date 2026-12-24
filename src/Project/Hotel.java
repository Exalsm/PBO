package Project;
import java.util.Scanner;

public class Hotel {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Data D = new Data("", "", "", "");
        tampil T = new tampil();
        room R = new room();
        int pilih;

        do {
            System.out.println("\n==== MENU UTAMA ====");
            System.out.println("1. Sewa kamar");    
            System.out.println("2. List Kamar");    
            System.out.println("0. EXIT");
            System.out.print("Masukan Pilihan: ");
            pilih = input.nextInt();

            switch (pilih) {
                case 1:
                    T.menu(input, D, R);
                    break;

                case 2:
                    R.kamar(input);
                    break;

                case 0:
                    System.out.println("Terimakasih Telah Menyewa Hotel kami");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilih < 0 || pilih >2);

        input.close();
    }
}