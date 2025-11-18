import java.util.Scanner;

public class TravelMenu {
    private Scanner scanner;
    private TravelData travelData;
    private Pemesanan[] daftarPemesanan;
    private int jumlahPemesanan;
    private int nomorPemesananCounter;
    
    public TravelMenu(TravelData travelData) {
        this.scanner = new Scanner(System.in);
        this.travelData = travelData;
        this.daftarPemesanan = new Pemesanan[100];
        this.jumlahPemesanan = 0;
        this.nomorPemesananCounter = 1001;
    }
    
    public void tampilkanMenuUtama() {
        boolean keluar = false;
        
        while (!keluar) {
            System.out.println("");
            System.out.println("        SISTEM PEMESANAN PAKET WISATA           ");
            System.out.println("");
            System.out.println("1. Lihat Daftar Paket");
            System.out.println("2. Pesan Paket Wisata");
            System.out.println("3. Lihat Daftar Pemesanan");
            System.out.println("4. Lihat Struk Pemesanan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu (1-5): ");
            
            int pilihan = scanner.nextInt();
            scanner.nextLine();
            
            switch (pilihan) {
                case 1:
                    travelData.displaySemuaPaket();
                    break;
                case 2:
                    pesanPaket();
                    break;
                case 3:
                    lihatDaftarPemesanan();
                    break;
                case 4:
                    lihatStrukPemesanan();
                    break;
                case 5:
                    keluar = true;
                    System.out.println("\nTerima kasih telah menggunakan layanan kami!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
    
    private void pesanPaket() {
        System.out.println("\n─── FORM PEMESANAN PAKET WISATA ───");
        
        // Input data penumpang
        System.out.print("Masukkan nama: ");
        String nama = scanner.nextLine();
        
        System.out.print("Masukkan no identitas: ");
        String noIdentitas = scanner.nextLine();
        
        System.out.print("Masukkan no telepon: ");
        String noTelepon = scanner.nextLine();
        
        System.out.print("Masukkan alamat: ");
        String alamat = scanner.nextLine();
        
        Penumpang penumpang = new Penumpang(nama, noIdentitas, noTelepon, alamat);
        
        // Tampilkan paket
        travelData.displaySemuaPaket();
        
        // Pilih paket
        System.out.print("Pilih nomor paket (1-" + travelData.jumlahPaket + "): ");
        int noPaket = scanner.nextInt();
        scanner.nextLine();
        
        if (noPaket < 1 || noPaket > travelData.jumlahPaket) {
            System.out.println("Paket tidak valid!");
            return;
        }
        
        TravelPackage paket = travelData.getPaketById(noPaket - 1);
        
        if (paket.isFull()) {
            System.out.println("Maaf, paket " + paket.namaPaket + " sudah penuh!");
            return;
        }
        
        // Masukkan jumlah orang
        System.out.print("Masukkan jumlah orang: ");
        int jumlahOrang = scanner.nextInt();
        scanner.nextLine();
        
        if (jumlahOrang > paket.getKetersediaanSeat()) {
            System.out.println("Maaf, seat hanya tersedia " + paket.getKetersediaanSeat() + " orang!");
            return;
        }
        
        // Buat pemesanan
        Pemesanan pemesanan = new Pemesanan(nomorPemesananCounter, penumpang, paket, jumlahOrang, java.time.LocalDate.now().toString());
        pemesanan.konfirmasiPemesanan();
        
        daftarPemesanan[jumlahPemesanan] = pemesanan;
        jumlahPemesanan++;
        nomorPemesananCounter++;
        
        System.out.println("\n✓ Pemesanan berhasil! No Pemesanan: " + pemesanan.noPemesanan);
    }
    
    private void lihatDaftarPemesanan() {
        if (jumlahPemesanan == 0) {
            System.out.println("\nTidak ada pemesanan!");
            return;
        }
        
        System.out.println("                      DAFTAR SEMUA PEMESANAN                       ");
        
        for (int i = 0; i < jumlahPemesanan; i++) {
            System.out.println("[" + (i + 1) + "]");
            daftarPemesanan[i].displayInfo();
            System.out.println("");
        }
    }
    
    private void lihatStrukPemesanan() {
        if (jumlahPemesanan == 0) {
            System.out.println("\nTidak ada pemesanan!");
            return;
        }
        
        System.out.print("Masukkan nomor pemesanan (1-" + jumlahPemesanan + "): ");
        int noPemesanan = scanner.nextInt();
        scanner.nextLine();
        
        if (noPemesanan < 1 || noPemesanan > jumlahPemesanan) {
            System.out.println("Nomor pemesanan tidak valid!");
            return;
        }
        
        Struk struk = new Struk(daftarPemesanan[noPemesanan - 1]);
        struk.cetakStruk();
    }
}
