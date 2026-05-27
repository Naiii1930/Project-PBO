public class Main {

    public static void main(String[] args) {

        // membuat object
        Mobil mobil1 = new Mobil(
                "Toyota",
                2023,
                "Hitam",
                180,
                "Bensin"
        );

        // menggunakan setter
        mobil1.setWarna("Hitam Metalik");

        // menampilkan data
        mobil1.tampilkanData();

        System.out.println();

        // mengambil data dengan getter
        System.out.println("=== GETTER ===");
        System.out.println("Merk Mobil : " + mobil1.getMerk());
        System.out.println("Warna Mobil: " + mobil1.getWarna());
    }
}