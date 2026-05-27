public class Mobil extends Kendaraan {

    // atribut tambahan
    private int kecepatanMaksimal;
    private String jenisBahanBakar;

    // constructor
    public Mobil(String merk, int tahunProduksi, String warna,
                 int kecepatanMaksimal, String jenisBahanBakar) {

        // memanggil constructor parent
        super(merk, tahunProduksi, warna);

        this.kecepatanMaksimal = kecepatanMaksimal;
        this.jenisBahanBakar = jenisBahanBakar;
    }

    // getter
    public int getKecepatanMaksimal() {
        return kecepatanMaksimal;
    }

    public String getJenisBahanBakar() {
        return jenisBahanBakar;
    }

    // setter
    public void setKecepatanMaksimal(int kecepatanMaksimal) {
        this.kecepatanMaksimal = kecepatanMaksimal;
    }

    public void setJenisBahanBakar(String jenisBahanBakar) {
        this.jenisBahanBakar = jenisBahanBakar;
    }

    // override method
    @Override
    public void tampilkanData() {

        System.out.println("=== DATA MOBIL ===");

        // ambil method parent
        super.tampilkanData();

        System.out.println("Kecepatan Maksimal : " + kecepatanMaksimal + " km/jam");
        System.out.println("Bahan Bakar        : " + jenisBahanBakar);
    }
}