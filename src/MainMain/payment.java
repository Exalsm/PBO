package MainMain;

class payment{
    protected String pemilik;
    protected long pembayaran;

    payment (String pemilik, long pembayaran){
        this.pemilik = pemilik;
        this.pembayaran = pembayaran;
    }

    void namaPemilik(){
        System.out.println("Nama Pemilik: "+ pemilik);
    }

    void prosesBayar(long uang) {
        System.out.println("Memproses pembayaran sebesar: " + pembayaran);
    }
}