public class Tarvel {
    public String namaTravel;
    public Penumpang[] daftarPenumpang = new Penumpang[10000];
    public int jumlahPenumpang;

    public Tarvel(String namaTravel) {
        this.namaTravel = namaTravel;
        this.jumlahPenumpang = 0;
    }

    public void tambahPenumpang(Penumpang penumpang) {
        if (jumlahPenumpang < daftarPenumpang.length) {
            daftarPenumpang[jumlahPenumpang] = penumpang;
            jumlahPenumpang++;
        } else {
            System.out.println("Kapasitas penumpang sudah penuh!");
        }
    }

    public int getJumlahPenumpang() {
        return this.jumlahPenumpang;
    }

    public void display() {
        System.out.println("Nama Travel: " + namaTravel);
        System.out.println("Daftar Penumpang:");
        for (int i = 0; i < jumlahPenumpang; i++) {
            System.out.println("  - Nama: " + daftarPenumpang[i].nama + ", Tujuan: " + daftarPenumpang[i].tujuan);
        }
        System.out.println("---------------------");
    }
}
