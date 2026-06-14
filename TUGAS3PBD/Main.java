import java.io.*;
import java.util.Scanner;

public class Main {
    private static final String FILE_MENU = "menu_restoran.txt";
    private static final String FILE_STRUK = "struk_pesanan.txt";

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Menu menuRestoran = new Menu();
            
            // Memuat menu otomatis saat dijalankan
            menuRestoran.muatMenuDariFile(FILE_MENU);
            menuRestoran.tambahItem(new Makanan("Nasi Goreng", 20000, "Goreng"));
            menuRestoran.tambahItem(new Makanan("Mie Goreng", 20000, "Goreng"));
            menuRestoran.tambahItem(new Makanan("Ayam Bakar", 35000, "Bakar"));
            menuRestoran.tambahItem(new Makanan("Bebek Bakar", 40000, "Bakar"));
            menuRestoran.tambahItem(new Minuman("Es Teh Manis", 5000, "Dingin"));
            menuRestoran.tambahItem(new Minuman("Kopi Hitam", 8000, "Panas"));
            menuRestoran.tambahItem(new Minuman("Kelapa Muda", 15000, "Dingin"));
            menuRestoran.tambahItem(new Minuman("Jus Jeruk", 10000, "Dingin"));

            int pilihan = 0;
            do {
                System.out.println("\n=== SISTEM RESTORAN ===");
                System.out.println("1. Tambah Item ke Menu");
                System.out.println("2. Tampilkan Menu Restoran");
                System.out.println("3. Proses Pesanan");
                System.out.println("4. cetak Struk Pesanan dari File");
                System.out.println("5. Keluar");
                System.out.print("Pilih opsi (1-5): ");
                
                try {
                    pilihan = Integer.parseInt(scanner.nextLine());
                    
                    switch (pilihan) {
                        case 1 -> tambahMenuInterface(scanner, menuRestoran);
                        case 2 -> menuRestoran.tampilkanMenu();
                        case 3 -> prosesPesananInterface(scanner, menuRestoran);
                        case 4 -> bacaStrukDariFile();
                        case 5 -> System.out.println("Terima kasih! Keluar dari program...");
                        default -> System.out.println("Pilihan tidak valid! Masukkan angka 1-5.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Input harus berupa angka!");
                }
            } while (pilihan != 5);
        }
    }

    private static void tambahMenuInterface(Scanner scanner, Menu menu) {
        System.out.println("\nPilih Kategori:");
        System.out.println("1. Makanan\n2. Minuman\n3. Diskon");
        System.out.print("Pilihan: ");
        try {
            int kat = Integer.parseInt(scanner.nextLine());
            System.out.print("Masukkan Nama Item/Promo: ");
            String nama = scanner.nextLine();

            switch (kat) {
                case 1 -> {
                    System.out.print("Masukkan Harga: ");
                    double harga = Double.parseDouble(scanner.nextLine());
                    System.out.print("Masukkan Jenis Makanan (Contoh: Kuah/Goreng): ");
                    String jenis = scanner.nextLine();
                    menu.tambahItem(new Makanan(nama, harga, jenis));
                }
                case 2 -> {
                    System.out.print("Masukkan Harga: ");
                    double harga = Double.parseDouble(scanner.nextLine());
                    System.out.print("Masukkan Jenis Minuman (Contoh: Dingin/Panas): ");
                    String jenis = scanner.nextLine();
                    menu.tambahItem(new Minuman(nama, harga, jenis));
                }
                case 3 -> {
                    System.out.print("Masukkan Persentase Diskon (Contoh: 15 untuk 15%): ");
                    double diskon = Double.parseDouble(scanner.nextLine());
                    menu.tambahItem(new Diskon(nama, diskon));
                }
                default -> {
                    System.out.println("Kategori tidak valid!");
                    return;
                }
            }
            menu.simpanMenuKeFile(FILE_MENU);
        } catch (NumberFormatException e) {
            System.out.println("Error: Format angka yang Anda masukkan salah!");
        }
    }

    private static void prosesPesananInterface(Scanner scanner, Menu menu) {
        if (menu.getUkuran() == 0) {
            System.out.println("Tidak bisa memesan. Menu restoran kosong!");
            return;
        }
        Pesanan pesananBaru = new Pesanan();
        menu.tampilkanMenu();
        System.out.println("\nKetik nomor menu untuk memesan. Ketik '0' jika selesai.");
        System.out.println("Input jumlah pesanan untuk item yang sama dengan format: nomor_menu-jumlah");
        System.out.println("(Contoh: 1-2 untuk memesan 2 porsi Nasi Goreng, atau ketik 1 saja untuk 1 porsi)");

        while (true) {
            System.out.print("Masukkan pilihan menu dan jumlah: ");
            String input = scanner.nextLine().trim();
            
            if (input.equals("0")) {
                break;
            }

            try {
                int noMenu;
                int jumlah = 1; // Default jumlah jika tidak pakai tanda '-'

                // Cek apakah input mengandung format tanda hubung '-'
                if (input.contains("-")) {
                    String[] bagian = input.split("-");
                    if (bagian.length != 2) {
                        System.out.println("Error: Format salah! Gunakan format nomor_menu-jumlah (contoh: 1-2)");
                        continue;
                    }
                    noMenu = Integer.parseInt(bagian[0].trim());
                    jumlah = Integer.parseInt(bagian[1].trim());
                } else {
                    // Jika hanya memasukkan angka saja
                    noMenu = Integer.parseInt(input);
                }

                // Validasi agar jumlah pesanan tidak minus atau nol
                if (jumlah <= 0) {
                    System.out.println("Error: Jumlah pesanan harus lebih dari 0!");
                    continue;
                }

                // Mengambil item menu berdasarkan indeks
                MenuItem item = menu.getItem(noMenu - 1);
                
                // Memasukkan item ke dalam ArrayList sebanyak jumlah yang diminta
                for (int i = 0; i < jumlah; i++) {
                    pesananBaru.tambahPesanan(item);
                }
                System.out.println("-> Berhasil menambahkan " + jumlah + "x " + item.getNama());

            } catch (NumberFormatException e) {
                System.out.println("Error: Masukkan format angka yang valid!");
            } catch (MenuTidakDitemukan e) {
                // Menangkap custom exception jika nomor menu di luar jangkauan
                System.out.println(e.getMessage());
            }
        }

        // Tampilkan dan simpan struk belanja
        String hasilStruk = pesananBaru.buatStruk();
        System.out.print(hasilStruk);
        pesananBaru.simpanStrukKeFile(FILE_STRUK);
    }


    private static void bacaStrukDariFile() {
        File file = new File(FILE_STRUK);
        if (!file.exists()) {
            System.out.println("File struk tidak ditemukan.");
            return;
        }

        System.out.println("\n--- MEMBACA STRUK TERAKHIR DARI FILE TEKS ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                System.out.println(baris);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file struk: " + e.getMessage());
        }
    }
}
