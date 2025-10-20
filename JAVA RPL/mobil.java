public class Mobil {
    String merk;
    String model;
    int tahunPembuatan;

    public Mobil(String merk, String model, int tahunPembuatan) {
        this.merk = merk;
        this.model = model;
        this.tahunPembuatan = tahunPembuatan;
    }

    public void tampilkanInfo() {
        System.out.println("Merk            : " + merk);
        System.out.println("Model           : " + model);
        System.out.println("Tahun Pembuatan : " + tahunPembuatan);
        System.out.println("---------------------------------");
    }

    public static void main(String[] args) {

        Mobil mobil1 = new Mobil("Toyota", "Avanza", 2018);
        Mobil mobil2 = new Mobil("Honda", "Civic", 2022);

        mobil1.tampilkanInfo();
        mobil2.tampilkanInfo();
    }
}
