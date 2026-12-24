package Pertemuan10;

public class darat extends hewan {
    private int jumlahKaki;

    darat(String namaHewan, String kulit, String habitat, int umur, int jumlahKaki) {
        super(namaHewan, kulit, habitat, umur);
        this.jumlahKaki = jumlahKaki;
    }

    @Override
    public void penjelasan() {
        berasal("Darat");
        System.out.println(namaHewan + " adalah hewan berkaki " + jumlahKaki + ", berumur: " + getUmur() + "Tahun"+ 
                "\nBerhabitat di: " + gethabitat() + ", merupakan hewan berkulit " + getkulit());
    }
}