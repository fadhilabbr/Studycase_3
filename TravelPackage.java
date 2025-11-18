public class TravelPackage {
    public String namaPaket;
    public String destinasi;
    public String deskripsi;
    public int harga;
    public int durasi; // dalam hari
    public int kapasitas;
    public int jumlahPeserta;
    
    public TravelPackage(String namaPaket, String destinasi, String deskripsi, int harga, int durasi, int kapasitas) {
        this.namaPaket = namaPaket;
        this.destinasi = destinasi;
        this.deskripsi = deskripsi;
        this.harga = harga;
        this.durasi = durasi;
        this.kapasitas = kapasitas;
        this.jumlahPeserta = 0;
    }
    
    public void tambahPeserta() {
        if (jumlahPeserta < kapasitas) {
            jumlahPeserta++;
        } else {
            System.out.println("Kapasitas paket sudah penuh!");
        }
    }
    
    public boolean isFull() {
        return jumlahPeserta >= kapasitas;
    }
    
    public int getKetersediaanSeat() {
        return kapasitas - jumlahPeserta;
    }
    
    public void displayInfo() {
        System.out.println("Nama Paket    : " + namaPaket);
        System.out.println("Destinasi     : " + destinasi);
        System.out.println("Deskripsi     : " + deskripsi);
        System.out.println("Harga         : Rp " + String.format("%,d", harga));
        System.out.println("Durasi        : " + durasi + " hari");
        System.out.println("Kapasitas     : " + kapasitas + " orang");
        System.out.println("Peserta       : " + jumlahPeserta + " orang");
        System.out.println("Seat Tersedia : " + getKetersediaanSeat());
    }
}
