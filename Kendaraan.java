public class Kendaraan {

    // atribut
    protected String merk;
    protected int tahunProduksi;
    protected String warna;

    // constructor
    public Kendaraan(String merk, int tahunProduksi, String warna) {
        this.merk = merk;
        this.tahunProduksi = tahunProduksi;
        this.warna = warna;
    }

    // getter
    public String getMerk() {
        return merk;
    }

    public int getTahunProduksi() {
        return tahunProduksi;
    }

    public String getWarna() {
        return warna;
    }

    // setter
    public void setMerk(String merk) {
        this.merk = merk;
    }

    public void setTahunProduksi(int tahunProduksi) {
        this.tahunProduksi = tahunProduksi;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    // method tampil data
    public void tampilkanData() {
        System.out.println("Merk               : " + merk);
        System.out.println("Tahun Produksi     : " + tahunProduksi);
        System.out.println("Warna              : " + warna);
    }
}