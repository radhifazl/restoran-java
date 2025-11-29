public class Diskon extends MenuItem {
    private final double diskon;

    public Diskon(String nama, double diskon) {
        super(nama, 0, "Diskon");
        this.diskon = diskon;
    }

    public double getDiskon() {
        return diskon;
    }

    @Override
    public void tampilkanMenu() {
        System.out.println("[ Diskon ] " + getNama() + " | Potongan " + diskon + "%");
    }
}