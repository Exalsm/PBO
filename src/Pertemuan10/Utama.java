package Pertemuan10;

import java.util.Scanner;

public class Utama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        darat hewanDarat = null;
        laut hewanLaut = null;
        udara hewanUdara = null;

        String lanjut;

        do {
            System.out.println("\n=== INPUT DATA HEWAN ===");
            System.out.println("1. Hewan Darat");
            System.out.println("2. Hewan Laut");
            System.out.println("3. Hewan Udara");
            System.out.print("Pilih jenis hewan (1-3): ");
            int pilihan = input.nextInt();
            input.nextLine(); 

            if (pilihan < 1 || pilihan > 3) {
                System.out.println("Pilihan tidak valid, silakan masukkan angka 1-3.");
            } else {
                System.out.print("Nama Hewan : ");
                String nama = input.nextLine();

                System.out.print("Jenis Kulit: ");
                String kulit = input.nextLine();

                System.out.print("Habitat    : ");
                String habitat = input.nextLine();

                System.out.print("Umur (thn) : ");
                int umur = input.nextInt();
                input.nextLine(); 

                switch (pilihan) {
                    case 1:
                        System.out.print("Jumlah Kaki: ");
                        int jumlahKaki = input.nextInt();
                        input.nextLine();
                        hewanDarat = new darat(nama, kulit, habitat, umur, jumlahKaki);
                        break;
                    case 2:
                        System.out.print("Jenis Sirip: ");
                        String sirip = input.nextLine();
                        hewanLaut = new laut(nama, kulit, habitat, umur, sirip);
                        break;
                    case 3:
                        System.out.print("Jenis Sayap: ");
                        String sayap = input.nextLine();
                        hewanUdara = new udara(nama, kulit, habitat, umur, sayap);
                        break;
                }
            }

            System.out.print("\nIngin input jenis hewan lain? (y/n): ");
            lanjut = input.nextLine();
        } while (lanjut.equalsIgnoreCase("y"));

      

        System.out.println("\n=========================================");
        System.out.println("           DATA HEWAN DARAT              ");
        System.out.println("=========================================");
        if (hewanDarat != null) {
            hewanDarat.penjelasan();
        } else {
            System.out.println("Tidak ada data hewan darat.");
        }

        System.out.println("\n=========================================");
        System.out.println("            DATA HEWAN LAUT              ");
        System.out.println("=========================================");
        if (hewanLaut != null) {
            hewanLaut.penjelasan();
        } else {
            System.out.println("Tidak ada data hewan laut.");
        }

        System.out.println("\n=========================================");
        System.out.println("           DATA HEWAN UDARA              ");
        System.out.println("=========================================");
        if (hewanUdara != null) {
            hewanUdara.penjelasan();
        } else {
            System.out.println("Tidak ada data hewan udara.");
        }

        input.close();
    }
}