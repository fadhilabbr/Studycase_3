public class Penumpang {
    public String nama;
    public String noIdentitas;
    public String noTelepon;
    public String alamat;
    
    public Penumpang(String nama, String noIdentitas, String noTelepon, String alamat) {
        this.nama = nama;
        this.noIdentitas = noIdentitas;
        this.noTelepon = noTelepon;
        this.alamat = alamat;
    }
    
    public void displayInfo() {
        System.out.println("Nama         : " + nama);
        System.out.println("No Identitas : " + noIdentitas);
        System.out.println("No Telepon   : " + noTelepon);
        System.out.println("Alamat       : " + alamat);
    }
}
