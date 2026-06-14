public class Diskon extends MenuItem {
    private double diskon; // Persentase diskon (contoh: 10 untuk 10%)

    public Diskon(String nama, double diskon) {
        super(nama, 0, "Diskon");
        this.diskon = diskon;
    }

    public double getDiskon() {
        return diskon;
    }

    public void setDiskon(double diskon) {
        this.diskon = diskon;
    }

    @Override
    public void tampilMenu() {
        System.out.printf("[%s] %-20s : Potongan %.0f%%\n", getKategori(), getNama(), diskon);
    }
}