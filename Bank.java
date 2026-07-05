public class Bank {

    public void transferUang(int jumlah, String rekeningTujuan) {
        System.out.println("--- Tranfer Sesama Bank ---");
        System.out.println("jumlah: Rp" + jumlah);
        System.out.println("Rekening Tujuan : " + rekeningTujuan);
        System.out.println("Status: Berhasil\n");
    }

    public void transferUang(int jumlah, String rekeningTujuan , String bankTujuan) {
        System.out.println("--- Tranfer Antar Bank ---");
        System.out.println("Bank Tujuan: " + bankTujuan);
        System.out.println("Rekening Tujuan : " + rekeningTujuan);
        System.out.println("jumlah: Rp" + jumlah);
        System.out.println("Status: Berhasil\n");
    }

    public void transferUang(int jumlah, String rekeningTujuan , String bankTujuan, String berita) {
        System.out.println("--- Tranfer dengan Berita ---");
        System.out.println("Bank Tujuan: " + bankTujuan);
        System.out.println("Rekening Tujuan : " + rekeningTujuan);
        System.out.println("jumlah: Rp" + jumlah);
        System.out.println("Berita: " + berita);
        System.out.println("Status: Berhasil\n");
    }

    public void sukuBunga() {
        System.out.println("INFO: Suku Bunga standar adalah 3%\n");
    }
}
