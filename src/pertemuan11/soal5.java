package pertemuan11;
import java.util.Scanner;
import java.util.InputMismatchException;
public class soal5 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int a, b;
        while(true){
            try{
                System.out.print("Masukan Angka 1: ");
                a = input.nextInt();
                System.out.print("Masukan Angka 2: ");
                b = input.nextInt();
                int hasil = a/b;
                System.out.println("Hasil Dari " + a+ " / "+ b+" = "+hasil);
                break;
            }catch (InputMismatchException e){
                System.out.println("ERROR!!! Input sebuah Angka!");
                break;
            }catch (ArithmeticException e){
                System.out.println("Penyebut dilarang 0!!");
                break;
            }finally{
                System.out.println("Proses Pengecheckan selesai");
            }
        }
        input.close();
    }
}
