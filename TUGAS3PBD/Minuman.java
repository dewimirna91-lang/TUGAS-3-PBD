public class Minuman extends MenuItem {
    private String jenisMinuman; // Contoh: Dingin, Panas

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() { return jenisMinuman; }
    public void setJenisMinuman(String jenisMinuman) { this.jenisMinuman = jenisMinuman; }

    @Override
    public void tampilMenu() {
        System.out.printf("[%s] %-20s : Rp%,.2f (%s)\n", getKategori(), getNama(), getHarga(), jenisMinuman);
    }
}
