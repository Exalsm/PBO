package Quiz_pertemuan12;
import java.util.InputMismatchException;
import java.util.Scanner;

class hewan{
    protected String Suara;
    void suara(){
        System.out.println("--");
    }
}

class kucing extends hewan{
        @Override
        void suara(){
            System.out.println("Meong");
        }
    
}   

class anjing extends hewan{
    @Override
    void suara(){
        System.out.println("Guk Guk");
    }
}

public class Soal1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        kucing a = new kucing();
        anjing b = new anjing();
        try{

            System.out.println("1.Kucing");
            System.out.println("2.Anjing");
            System.out.print("Masukan Pilihan: ");
            int pilih = input.nextInt();
            
            switch (pilih) {
                
                case 1:
                    a.suara();    
                    break;
                    case 2:
                        b.suara();
                        break;
                        default:
                            System.out.println("Pilihan Tidak Tersedia!");
                            break;
                        }
                    }catch (InputMismatchException e){
                        System.out.println("Terjadi Kesalahan!");
                        System.out.println("Input Harus berupa angka");

                    }
                    input.close();
    }    
}
