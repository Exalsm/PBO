package Pertemuan10;

public class laut extends hewan {
    private String sirip;

    laut(String namaHewan, String kulit, String habitat, int umur, String sirip) {
        super(namaHewan, kulit, habitat, umur);
        this.sirip = sirip;
    }

    @Override
    public void penjelasan() {
        berasal("Laut");
        System.out.println(namaHewan + " adalah hewan bersirip " + sirip + ", berumur: " + getUmur() +
                "\nBerhabitat di: " + gethabitat() + ", merupakan hewan berkulit " + getkulit());
    }
}