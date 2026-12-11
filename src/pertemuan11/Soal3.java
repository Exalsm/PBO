package pertemuan11;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Soal3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            try{
                System.out.println("Masukan Umur: ");
                int umur = sc.nextInt();   
                System.out.println("Umur: " + umur);
                break;
            }catch (InputMismatchException e){//perbaikan kesalahan pertama
                  System.out.println("Harus berupa bilangan");
                break;//perbaikan kesalahan kedua
        }catch (Exception e){
                System.out.println(e.getMessage());
                break;//perbaikan kesalahan kedua
        }
    }
    sc.close();
}
}