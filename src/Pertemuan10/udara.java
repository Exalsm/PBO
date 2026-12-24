package Pertemuan10;

public class udara extends hewan {
    protected String sayap;

    udara(String namaHewan, String kulit, String habitat, int umur, String sayap) {
        super(namaHewan, kulit, habitat, umur);
        this.sayap = sayap;
    }

    @Override
    public void penjelasan() {
        berasal("Udara");
        System.out.println(namaHewan + " adalah hewan bersayap " + sayap + ", berumur: " + getUmur() +
                "\nBerhabitat di: " + gethabitat() + ", merupakan hewan berkulit " + getkulit());
    }
}