public class Struk {
    private Pemesanan pemesanan;
    
    public Struk(Pemesanan pemesanan) {
        this.pemesanan = pemesanan;
    }
    
    public void cetakStruk() {

        System.out.println("                         STRUK PEMESANAN WISATA                      ");       System.out.println("");
        System.out.println("  No Pemesanan       : " + String.format("%-50s", pemesanan.noPemesanan) + "");
        System.out.println("  Tanggal Pemesanan  : " + String.format("%-50s", pemesanan.tanggalPemesanan) + "");
        System.out.println();
        System.out.println("                          DATA PEMESAN                                 ");        System.out.println("");
        System.out.println("  Nama              : " + String.format("%-50s", pemesanan.penumpang.nama) );
        System.out.println("  No Identitas      : " + String.format("%-50s", pemesanan.penumpang.noIdentitas) );
        System.out.println("  No Telepon        : " + String.format("%-50s", pemesanan.penumpang.noTelepon) + "");
        System.out.println("  Alamat            : " + String.format("%-50s", pemesanan.penumpang.alamat) + "");
        System.out.println();
        System.out.println("                        DETAIL PAKET WISATA                           ");        System.out.println("");
        System.out.println("  Nama Paket        : " + String.format("%-50s", pemesanan.paket.namaPaket) );
        System.out.println("  Destinasi         : " + String.format("%-50s", pemesanan.paket.destinasi) + "");
        System.out.println("  Durasi            : " + String.format("%-50s", pemesanan.paket.durasi + " hari") + "");
        System.out.println("  Deskripsi         : " + String.format("%-50s", pemesanan.paket.deskripsi) + "");
        System.out.println("                                                                       ");        System.out.println("");
        System.out.println();        System.out.println("");
        System.out.println("  Harga Per Orang   : " + String.format("Rp %-45s", String.format("%,d", pemesanan.paket.harga)) + "");
        System.out.println("  Jumlah Orang      : " + String.format("%-50s", pemesanan.jumlahOrang + " orang") + "");
        System.out.println();
        System.out.println("  TOTAL HARGA       : " + String.format("Rp %-45s", String.format("%,d", pemesanan.totalHarga)) + "");
        System.out.println("  Status Pemesanan  : " + String.format("%-50s", pemesanan.statusPemesanan) + "");
        System.out.println("                                                                       ");        System.out.println("");
        System.out.println("  Terima kasih telah menggunakan layanan kami!                        ");
        System.out.println("\n");
    }
}
