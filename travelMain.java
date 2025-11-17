public class travelMain {
    public static void main(String[] args) {
        Tarvel travel1 = new Tarvel("Travel A");
        Tarvel travel2 = new Tarvel("Travel B");

        Penumpang penumpang1 = new Penumpang("nama", "tujuan");
        penumpang1.nama = "Alice";
        penumpang1.tujuan = "City X";

        Penumpang penumpang2 = new Penumpang("nama", "tujuan");
        penumpang2.nama = "Bob";
        penumpang2.tujuan = "City Y";

        Penumpang penumpang3 = new Penumpang("nama", "tujuan");
        penumpang3.nama = "Charlie";
        penumpang3.tujuan = "City Z";

        travel1.tambahPenumpang(penumpang1);
        travel1.tambahPenumpang(penumpang2);
        travel2.tambahPenumpang(penumpang3);

        travel1.display();
        travel2.display();
    }
}
