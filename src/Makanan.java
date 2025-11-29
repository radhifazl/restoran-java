public class Makanan extends MenuItem {

    public Makanan(String nama, double harga, String kategori) {
        super(nama, harga, "Makanan");
    }

    @Override
    public void tampilkanMenu() {
        System.out.println("[ Makanan ] " + getNama() + " | Harga: Rp" + getHarga());
    }
}