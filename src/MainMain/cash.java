package MainMain;

class cash extends payment { //Inheritance hierarki
    cash(String pemilik, long pembayaran) {
        super(pemilik, pembayaran);
    }

    @Override //polymorphsm
    void prosesBayar(long uang) {
        if (uang > pembayaran) {
            long kembalian = uang - pembayaran;
            System.out.println("\nUang nya lebih ya kak");
            System.out.println("Total Kembalian: " + kembalian);
        } else if (uang < pembayaran) {
            System.out.println("\nUang nya kurang kak");
        } else {
            System.out.println("\nUangnya Pas ya kak");
        }
    }
}