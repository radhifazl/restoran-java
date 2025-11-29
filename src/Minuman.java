public class Minuman extends MenuItem {
    private final String jenisMinuman;

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    @Override
    public void tampilkanMenu() {
        System.out.println("[ Minuman ] " + getNama() + " | Harga: Rp" + getHarga());
    }
}