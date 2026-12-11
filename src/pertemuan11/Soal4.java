package pertemuan11;
import java.util.Scanner;
public class Soal4 {
    Scanner input = new Scanner(System.in);
    public static void tarikSaldo(int saldo, int jumlah) throws Exception{
        if (jumlah <= 0){
            throw new Exception(
                "Jumlah Penarikan Harus lebih dari 0"
            );
        }
        if (jumlah > saldo){
            throw new Exception(
                "Saldo tidak Mencukupi"
            );
        }
        System.out.println("Penarikan Berhasil! \n Sisa Saldo: " +(saldo - jumlah) );
    }
    public static void main(String[] args){
        try{
            tarikSaldo(50000, 100000);
        }catch(Exception e){
            System.out.println("Terjadi Kesalahan: " + e.getMessage());
        }
    }
}
