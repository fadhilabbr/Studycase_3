public class Pemesanan {
    public int noPemesanan;
    public Penumpang penumpang;
    public TravelPackage paket;
    public int jumlahOrang;
    public int totalHarga;
    public String statusPemesanan;
    public String tanggalPemesanan;
    
    public Pemesanan(int noPemesanan, Penumpang penumpang, TravelPackage paket, int jumlahOrang, String tanggalPemesanan) {
        this.noPemesanan = noPemesanan;
        this.penumpang = penumpang;
        this.paket = paket;
        this.jumlahOrang = jumlahOrang;
        this.totalHarga = paket.harga * jumlahOrang;
        this.statusPemesanan = "Pending";
        this.tanggalPemesanan = tanggalPemesanan;
    }
    
    public void konfirmasiPemesanan() {
        this.statusPemesanan = "Dikonfirmasi";
        paket.tambahPeserta();
    }
    
    public void batalPemesanan() {
        this.statusPemesanan = "Batal";
    }
    
    public void displayInfo() {
        System.out.println("No Pemesanan  : " + noPemesanan);
        System.out.println("Tanggal       : " + tanggalPemesanan);
        System.out.println("Penumpang     : " + penumpang.nama);
        System.out.println("Paket         : " + paket.namaPaket);
        System.out.println("Jumlah Orang  : " + jumlahOrang);
        System.out.println("Total Harga   : Rp " + String.format("%,d", totalHarga));
        System.out.println("Status        : " + statusPemesanan);
    }
}
