import java.io.*;
import java.util.ArrayList;

public class Pesanan {
    private final ArrayList<MenuItem> itemDipesan;

    public Pesanan() {
        this.itemDipesan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        itemDipesan.add(item);
        System.out.println("'" + item.getNama() + "' dimasukkan ke keranjang.");
    }

    // Menghitung total dengan logika diskon khusus Jus Jeruk
    public double hitungTotal() {
        double totalItem = 0;
        double totalDiskonPersen = 0;
        boolean punyaJusJeruk = false;
        double hargaJusJeruk = 0;

        // 1. Hitung total kotor dan cek keberadaan Jus Jeruk
        for (MenuItem item : itemDipesan) {
            if (item == null) {
                continue;
            }
            if (item instanceof Diskon diskon) {
                totalDiskonPersen += diskon.getDiskon();
            } else {
                totalItem += item.getHarga();
                
                // Cek spesifik item Jus Jeruk (mengabaikan huruf besar/kecil)
                if (item.getNama().equalsIgnoreCase("Jus Jeruk")) {
                    punyaJusJeruk = true;
                    hargaJusJeruk += item.getHarga(); // Akumulasi jika beli > 1
                }
            }
        }

        // 2. Hitung potongan dari input Diskon manual (jika ada)
        double potonganManual = totalItem * (totalDiskonPersen / 100);
        
        // 3. Logika Khusus: Diskon Jus Jeruk 10% jika total > 100.000
        double potonganJusJeruk = 0;
        if (punyaJusJeruk && totalItem > 100000) {
            potonganJusJeruk = hargaJusJeruk * 0.10; // Diskon 10% dari total harga Jus Jeruk
        }

        double totalAkhir = totalItem - potonganManual - potonganJusJeruk;
        return totalAkhir < 0 ? 0 : totalAkhir;
    }

    public String buatStruk() {
        StringBuilder struk = new StringBuilder();
        struk.append("\n====================================\n");
        struk.append("           STRUK PESANAN            \n");
        struk.append("====================================\n");
        
        double totalItem = 0;
        double totalDiskonPersen = 0;
        boolean punyaJusJeruk = false;
        double hargaJusJeruk = 0;

        for (MenuItem item : itemDipesan) {
            if (item == null) {
                continue;
            }
            if (item instanceof Diskon diskon) {
                struk.append(String.format("%-22s : Potongan %.0f%%\n", item.getNama(), diskon.getDiskon()));
                totalDiskonPersen += diskon.getDiskon();
            } else {
                struk.append(String.format("%-22s : Rp%,.2f\n", item.getNama(), item.getHarga()));
                totalItem += item.getHarga();
                
                if (item.getNama().equalsIgnoreCase("Jus Jeruk")) {
                    punyaJusJeruk = true;
                    hargaJusJeruk += item.getHarga();
                }
            }
        }
        
        // Perhitungan potongan untuk struk
        double potonganManual = totalItem * (totalDiskonPersen / 100);
        double potonganJusJeruk = 0;
        
        struk.append("------------------------------------\n");
        struk.append(String.format("%-22s : Rp%,.2f\n", "Subtotal Item", totalItem));
        
        if (potonganManual > 0) {
            struk.append(String.format("%-22s : -Rp%,.2f\n", "Diskon Menu/Promo", potonganManual));
        }
        
        // Tampilkan info diskon khusus jika syarat terpenuhi
        if (punyaJusJeruk && totalItem > 100000) {
            potonganJusJeruk = hargaJusJeruk * 0.10;
            struk.append(String.format("%-22s : -Rp%,.2f\n", "Diskon Jus Jeruk 10%", potonganJusJeruk));
        }

        double totalAkhir = totalItem - potonganManual - potonganJusJeruk;

        struk.append("------------------------------------\n");
        struk.append(String.format("%-22s : Rp%,.2f\n", "TOTAL BAYAR", totalAkhir));
        struk.append("====================================\n");
        
        return struk.toString();
    }

    public void simpanStrukKeFile(String namaFile) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(namaFile))) {
            writer.print(buatStruk());
            System.out.println("Struk pesanan berhasil dicetak ke file: " + namaFile);
        } catch (IOException e) {
            System.out.println("Gagal mencetak struk: " + e.getMessage());
        }
    }
}
