import java.util.Scanner;

public class HitungBalok24 {
    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t;

        System.out.print("Masukkan panjang: ");
        p = input.nextInt();

        System.out.print("Masukkan lebar: ");
        l = input.nextInt();

        System.out.print("Masukkan tinggi: ");
        t = input.nextInt();

        int luas = hitungLuas(p, l);
        int volume = hitungVolume(t, p, l);

        System.out.println("Luas Persegi Panjang adalah = " + luas);
        System.out.println("Volume Balok adalah = " + volume);

        input.close();
    }
}
