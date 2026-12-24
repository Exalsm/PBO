package Pertemuan10;

public class hewan {
    public String namaHewan;
    protected String habitat;
    protected String kulit;
    protected int umur;

    hewan(String namaHewan, String kulit, String habitat, int umur){
        this.namaHewan = namaHewan;
        this.kulit = kulit;
        this.habitat = habitat;
        this.umur = umur;
    }
    
    public void setdata(String namaHewan, String kulit, String habitat, int umur){
        this.namaHewan = namaHewan;
        this.kulit = kulit;
        this.habitat = habitat;
        this.umur = umur;
    }

    public String getnama(){
        return namaHewan;
    }

    protected String getkulit(){
        return kulit;
    }

    protected String gethabitat(){
        return habitat;
    }

    protected int getUmur(){
        return umur;
    }
    
    protected void berasal (String jenis){
        System.out.println(namaHewan + " merupakan hewan yang tinggal di: "+ jenis);
    }

    public void penjelasan(){
        berasal("Darat");
    }

    public void info(){
        System.out.println("Nama: "+ namaHewan + " Berhabitat Di: " + habitat + " Berumur: "+ umur + "Tahun");
    }
    // [hewan] Tinggal di [tinggal]
}   
