public class Main {
    public static void main(String[] args) {
        // Inisialisasi data wisata
        TravelData travelData = new TravelData(10);
        
        // Tambahkan paket wisata
        travelData.tambahPaket(new TravelPackage(
            "Paket Lombok Santai",
            "Lombok",
            "Jelajahi keindahan pantai Lombok dengan pemandu wisata berpengalaman",
            1500000,
            3,
            20
        ));
        
        travelData.tambahPaket(new TravelPackage(
            "Paket Bali Petualangan",
            "Bali",
            "Nikmati petualangan seru di Bali dengan aktivitas water sports",
            2000000,
            4,
            15
        ));
        
        travelData.tambahPaket(new TravelPackage(
            "Paket Yogyakarta Heritage",
            "Yogyakarta",
            "Jelajahi sejarah budaya Yogyakarta dari Candi Borobudur hingga Taman Sari",
            1200000,
            3,
            25
        ));
        
        travelData.tambahPaket(new TravelPackage(
            "Paket Komodo Eksplorasi",
            "Komodo",
            "Jangan lewatkan kesempatan melihat langsung Komodo di habitat aslinya",
            3000000,
            5,
            10
        ));
        
        travelData.tambahPaket(new TravelPackage(
            "Paket Bromo Sunrise",
            "Bromo",
            "Saksikan keindahan matahari terbit di Gunung Bromo yang spektakuler",
            1800000,
            2,
            30
        ));
        
        travelData.tambahPaket(new TravelPackage(
            "Paket Bunaken Diving",
            "Bunaken",
            "Petualangan menyelam di terumbu karang Bunaken yang menakjubkan",
            2500000,
            3,
            12
        ));
        
        travelData.tambahPaket(new TravelPackage(
            "Paket Raja Ampat Adventure",
            "Raja Ampat",
            "Menjelajahi keindahan bawah laut Raja Ampat yang memukau",
            4000000,
            6,
            8
        ));
        
        // Jalankan menu
        TravelMenu menu = new TravelMenu(travelData);
        menu.tampilkanMenuUtama();
    }
}
