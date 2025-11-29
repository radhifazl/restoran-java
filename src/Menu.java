import java.util.*;
import java.io.*;

public class Menu {
    private final ArrayList<MenuItem> daftarMenu = new ArrayList<>();

    public void tambahMenu(MenuItem item) {
        daftarMenu.add(item);
    }

    public void tampilkanMenu() {
        System.out.println("\n=== [[ DAFTAR MENU ]] ===");

        for(MenuItem item : daftarMenu) {
            item.tampilkanMenu();
        }
    }

    public MenuItem getMenu(String nama) throws Exception {
        return daftarMenu.stream().filter(m -> m.getNama().equalsIgnoreCase(nama)).findFirst().orElseThrow(() -> new Exception("Menu tidak dapat ditemukan"));
    }

    public void saveToFile() throws Exception {
        try (PrintWriter pw = new PrintWriter("menu.txt")) {
            for (MenuItem item : daftarMenu) {
                if(item instanceof Makanan) {
                    pw.println("MAKANAN;" + item.getNama() + ";" + item.getHarga());
                } else if(item instanceof Minuman) {
                    pw.println("MINUMAN;" + item.getNama() + ";" + item.getHarga());
                } else if(item instanceof Diskon) {
                    pw.println("DISKON;" + item.getNama() + ";" + ((Diskon) item).getDiskon());
                }
            }
        }
    }

    public void loadFromFile() throws Exception {
        File f = new File("menu.txt");

        if(!f.exists()) return;

        try(BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while((line = br.readLine()) != null) {
                String[] d = line.split(";");
                switch(d[0]) {
                    case "MAKANAN":
                        daftarMenu.add(new Makanan(d[1], Double.parseDouble(d[2]), "Umum"));
                        break;
                    case "MINUMAN":
                        daftarMenu.add(new Minuman(d[1], Double.parseDouble(d[2]), "Umum"));
                        break;
                    case "DISKON":
                        
                        daftarMenu.add(new Diskon(d[1], Double.parseDouble(d[2])));
                        break;
                }
            }
        }
    }
}