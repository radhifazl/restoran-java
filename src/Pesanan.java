import java.util.*;
import java.io.*;

public class Pesanan {
    private final ArrayList<MenuItem> items = new ArrayList<>();

    public void tambahPesanan(MenuItem item) {
        items.add(item);
    }

    public double hitungTotal() {
        double total = 0;
        double diskonTotal = 0;

        for (MenuItem item : items) {
            if(item instanceof Diskon) {
                diskonTotal += ((Diskon) item).getDiskon();
            } else {
                total += item.getHarga();
            }
        }

        return total * (1 - diskonTotal / 100);
    }

    public void tampilkanStruk() {
        System.out.println("\n=== [[ STRUK PEMBAYARAN ]] ===");

        for(MenuItem item : items) {
            item.tampilkanMenu();
        }

        System.out.println("Total: Rp" + hitungTotal());
    }

    public void saveStruk() throws Exception {
        try (PrintWriter pw = new PrintWriter("struk_bayar.txt")) {
            for(MenuItem item : items) {
                pw.println(item.getNama() + " - " + item.getKategori());
            }
            pw.println("TOTAL: " + hitungTotal());
        }
    }
}