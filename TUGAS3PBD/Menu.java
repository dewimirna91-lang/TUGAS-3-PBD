import java.io.*;
import java.util.ArrayList;

public class Menu {
    private final ArrayList<MenuItem> daftarMenu;

    public Menu() {
        this.daftarMenu = new ArrayList<>();
    }

    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
        System.out.println("Item '" + item.getNama() + "' berhasil ditambahkan ke menu.");
    }

    public void tampilkanMenu() {
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu restoran masih kosong.");
            return;
        }
        System.out.println("\n=== DAFTAR MENU RESTORAN ===");
        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarMenu.get(i).tampilMenu();
        }
    }

    public MenuItem getItem(int indeks) throws MenuTidakDitemukan {
        if (indeks < 0 || indeks >= daftarMenu.size()) {
            throw new MenuTidakDitemukan("Error: Item menu dengan nomor " + (indeks + 1) + " tidak ditemukan!");
        }
        return daftarMenu.get(indeks);
    }

    public int getUkuran() {
        return daftarMenu.size();
    }

    // OPERASI FILE I/O: Menyimpan daftar menu ke File Teks
    public void simpanMenuKeFile(String namaFile) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(namaFile))) {
            for (MenuItem item : daftarMenu) {
                switch (item) {
                    case Makanan m -> writer.println("Makanan;" + m.getNama() + ";" + m.getHarga() + ";" + m.getJenisMakanan());
                    case Minuman mn -> writer.println("Minuman;" + mn.getNama() + ";" + mn.getHarga() + ";" + mn.getJenisMinuman());
                    case Diskon d -> writer.println("Diskon;" + d.getNama() + ";" + d.getDiskon());
                    default -> {}
                }
            }
            System.out.println("Daftar menu berhasil disimpan ke file: " + namaFile);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan menu: " + e.getMessage());
        }
    }

    // OPERASI FILE I/O: Memuat daftar menu dari File Teks
    public void muatMenuDariFile(String namaFile) {
        File file = new File(namaFile);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String baris;
            daftarMenu.clear();
            while ((baris = reader.readLine()) != null) {
                String[] data = baris.split(";");
                String tipe = data[0];
                switch (tipe) {
                    case "Makanan" -> daftarMenu.add(new Makanan(data[1], Double.parseDouble(data[2]), data[3]));
                    case "Minuman" -> daftarMenu.add(new Minuman(data[1], Double.parseDouble(data[2]), data[3]));
                    case "Diskon" -> daftarMenu.add(new Diskon(data[1], Double.parseDouble(data[2])));
                    default -> {}
                }
            }
            System.out.println("Daftar menu berhasil dimuat dari file.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Gagal memuat menu: " + e.getMessage());
        }
    }
}

class MenuTidakDitemukan extends Exception {
    public MenuTidakDitemukan(String message) {
        super(message);
    }
}