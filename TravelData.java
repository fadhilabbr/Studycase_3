public class TravelData {
    public TravelPackage[] semuaPaket;
    public int jumlahPaket;
    
    public TravelData(int kapasitas) {
        this.semuaPaket = new TravelPackage[kapasitas];
        this.jumlahPaket = 0;
    }
    
    public void tambahPaket(TravelPackage paket) {
        if (jumlahPaket < semuaPaket.length) {
            semuaPaket[jumlahPaket] = paket;
            jumlahPaket++;
        } else {
            System.out.println("Kapasitas paket sudah penuh!");
        }
    }
    
    public TravelPackage getPaketById(int index) {
        if (index >= 0 && index < jumlahPaket) {
            return semuaPaket[index];
        }
        return null;
    }
    
    public void displaySemuaPaket() {
;
        System.out.println("                    DAFTAR PAKET WISATA TERSEDIA                    ");

        
        for (int i = 0; i < jumlahPaket; i++) {
            System.out.println("[" + (i + 1) + "]");
            semuaPaket[i].displayInfo();
        }
    }
}
