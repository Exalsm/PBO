
package Quiz_pertemuan12;

import java.util.InputMismatchException;
import java.util.Scanner;

class kendaraan {
    protected String jeniskendaraan;
    protected int tarif;

    kendaraan(String jeniskendaraan, int tarif) {
        this.jeniskendaraan = jeniskendaraan;
        this.tarif = tarif;
    }

    int hitungbiaya(int jam) {
        return jam * tarif;
    }

    String getjenis() {
        return jeniskendaraan;
    }

    int getTarif() {
        return tarif;
    }
}

class motor extends kendaraan {
    motor() {
        super("Motor", 2000);
    }

    @Override
    int hitungbiaya(int jam) {
        return jam * tarif;
    }
}

class mobil extends kendaraan {
    mobil() {
        super("Mobil", 5000);
    }

    @Override
    int hitungbiaya(int jam) {
        return jam * tarif;
    }
}

class bus extends kendaraan {
    bus() {
        super("Bus", 10000);
    }

    @Override
    int hitungbiaya(int jam) {
        return jam * tarif;
    }
}


public class soal2 {
    public static void main(String[] Args) {
        Scanner input = new Scanner(System.in);
        kendaraan kendaraan = null;

        while (true) {
            try {
                System.out.println("\n==== PARKIR KENDARAAN ====");
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");
                System.out.print("Masukan pilihan: ");

                int pilih = input.nextInt();

                switch (pilih) {
                    case 1:
                        kendaraan = new motor();
                        break;

                    case 2:
                        kendaraan = new mobil();
                        break;

                    case 3:
                        kendaraan = new bus();
                        break;

                    default:
                        throw new IllegalArgumentException(
                            "Pilihan Jenis Kendaraan Tidak Valid!"
                        );
                }

                System.out.print("Masukan Lama Parkir: ");
                int jam = input.nextInt();

                if (jam <= 0) {
                    throw new IllegalArgumentException(
                        "Lama parkir harus lebih dari 0!"
                    );
                }

                int totalbiaya = kendaraan.hitungbiaya(jam);

                System.out.println("\n==== Struk parkir ====");
                System.out.println("Jenis Kendaraan: " + kendaraan.getjenis());
                System.out.println("Tarif Kendaraan: " + kendaraan.getTarif());
                System.out.println("Lama Parkir: " + jam);
                System.out.println("Total Biaya: " + totalbiaya);

                System.out.println("Proses Transaksi Berhasil");
                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                input.nextLine();

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        input.close();
    }
}
