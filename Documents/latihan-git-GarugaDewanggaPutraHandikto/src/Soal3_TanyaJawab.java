import java.util.Random;
import java.util.Scanner;

public class Soal3_TanyaJawab {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Untuk minta user masukin kalimat
        System.out.print("Masukkan sebuah kalimat: ");
        String kalimat = sc.nextLine();

        // Kalau kalimatnya terlalu pendek, ya gabisa dibuat substring
        if (kalimat.length() < 2) {
            System.out.println("\u2718 Kalimat terlalu pendek untuk dibuat substring.");
            sc.close();
            return;
        }

        // Untuk random generator buat milih index start dan end substring
        Random r = new Random();
        int start = r.nextInt(kalimat.length() - 1);                      // index awal (0..len-2)
        int end   = start + 1 + r.nextInt(kalimat.length() - start - 1);  // index akhir (start+1..len-1)

        // Untuk nanya ke user substring di range start sampe end (end inklusif)
        System.out.printf("Apa substring dari indeks %d hingga %d? ", start, end);
        String jawaban = sc.nextLine();

        // Untuk ambil substring asli sebagai kunci jawaban
        String kunci = kalimat.substring(start, end + 1);

        // untuk cek jawaban user
        if (jawaban.equals(kunci)) {
            // Kalau bener, kasih apresiasi pake unicode checklist
            System.out.println("\u2714 Benar! Keren, kamu jago string!");
        } else {
            // Kalau salah, kasih tau jawaban yang seharusnya
            System.out.println("\u2717 Kurang tepat. Jawaban yang benar: " + kunci);
        }

        sc.close();
    }
}
