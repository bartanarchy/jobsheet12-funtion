import java.util.Scanner;

public class kafe24 {

    public static int hitungTotalHarga(int pilihanMenu, int banyakItem, String kodePromo) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int total = hargaItems[pilihanMenu - 1] * banyakItem;

        if (kodePromo.equals("DISKON50")) {
            System.out.println("Kode promo valid! Diskon 50%.");
            total -= total * 50 / 100;
        } else if (kodePromo.equals("DISKON30")) {
            System.out.println("Kode promo valid! Diskon 30%.");
            total -= total * 30 / 100;
        } else {
            System.out.println("Kode promo invalid. Tidak ada diskon.");
        }

        return total;
    }

    public static void Menu() {
        System.out.println("===== MENU RESTO KAFE24 =====");
        System.out.println("1. Kopi Hitam   - Rp 15,000");
        System.out.println("2. Cappuccino   - Rp 20,000");
        System.out.println("3. Latte        - Rp 22,000");
        System.out.println("4. Matcha       - Rp 12,000");
        System.out.println("5. Indomie      - Rp 10,000");
        System.out.println("6. Roti Bakar   - Rp 18,000");
        System.out.println("==============================");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Menu();

        System.out.print("Masukkan nomor menu yang ingin Anda pesan: ");
        int pilihanMenu = sc.nextInt();

        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = sc.nextInt();

        System.out.print("Masukkan kode promo (jika ada): ");
        String kodePromo = sc.next();

        int totalBayar = hitungTotalHarga(pilihanMenu, banyakItem, kodePromo);

        System.out.println("Total harga untuk pesanan Anda adalah: Rp " + totalBayar);
    }
}
