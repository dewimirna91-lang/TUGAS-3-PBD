public class Makanan extends MenuItem {
    private String jenisMakanan; // Contoh: Kuah, Goreng, Bakar

    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    public String getJenisMakanan() { return jenisMakanan; }
    public void setJenisMakanan(String jenisMakanan) { this.jenisMakanan = jenisMakanan; }

    @Override
    public void tampilMenu() {
        System.out.printf("[%s] %-20s : Rp%,.2f (%s)\n", getKategori(), getNama(), getHarga(), jenisMakanan);
    }
}