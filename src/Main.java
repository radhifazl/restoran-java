import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Menu menu = new Menu();
        Pesanan pesanan = new Pesanan();

        try { menu.loadFromFile(); } catch(Exception e) {
            System.out.println("Tidak dapat memuat menu");
        }

        while(true) {
            System.out.println("\n=== [[ MENU UTAMA ]] ===");
            System.out.println("1. Tambah Menu Baru");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Buat Pesanan");
            System.out.println("4. Tampilkan Struk");
            System.out.println("5. Save Menu");
            System.out.println("6. Keluar");
            System.out.print("Pilih: ");

            int pilih = in.nextInt();
            in.nextLine();

            try {
                switch(pilih) {
                    case 1:
                        System.out.println("1. Makanan\n2. Minuman\n3. Diskon");
                        int t = in.nextInt(); in.nextLine();

                        System.out.print("Nama: ");
                        String nama = in.nextLine();

                        if(t == 3) {
                            System.out.print("Diskon (%): ");
                            double d = in.nextDouble();
                            menu.tambahMenu(new Diskon(nama, d));
                        } else {
                            System.out.print("Harga: ");
                            double h = in.nextDouble();
                            in.nextLine();

                            if(t == 1) {
                                menu.tambahMenu(new Makanan(nama, h, "Umum"));
                            } else {
                                menu.tambahMenu(new Minuman(nama, h, "Umum"));
                            }
                        }
                        break;
                    case 2:
                        menu.tampilkanMenu();
                        break;
                    case 3:
                        System.out.print("Masukkan nama menu: ");
                        String cari = in.nextLine();
                        pesanan.tambahPesanan(menu.getMenu(cari));
                        break;
                    case 4:
                        pesanan.tampilkanStruk();
                        pesanan.saveStruk();
                        break;
                    case 5:
                        menu.saveToFile();
                        System.out.println("Menu berhasil disimpan");
                        break;
                    case 6:
                        System.out.println("Keluar dari aplikasi...");
                        return;
                    default:
                        System.out.println("Pilihan tidak valid");
                }
            } catch (Exception e) {
                System.out.println("Terjadi Error: " + e.getMessage());
            }
        }
    }
}