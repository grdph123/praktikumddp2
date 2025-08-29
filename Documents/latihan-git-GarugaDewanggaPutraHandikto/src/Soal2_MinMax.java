import java.util.Scanner;

public class Soal2_MinMax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Untuk input 4 bilangan bulat
        System.out.print("Masukkan bilangan ke-1: ");
        int a = input.nextInt();

        System.out.print("Masukkan bilangan ke-2: ");
        int b = input.nextInt();

        System.out.print("Masukkan bilangan ke-3: ");
        int c = input.nextInt();

        System.out.print("Masukkan bilangan ke-4: ");
        int d = input.nextInt();

        // Untuk mencari bilangan terkecil dan terbesar
        int min = a;
        int max = a;

        if (b < min) min = b;
        if (c < min) min = c;
        if (d < min) min = d;

        if (b > max) max = b;
        if (c > max) max = c;
        if (d > max) max = d;

        // Untuk output hasil
        System.out.println("Bilangan terkecil: " + min);
        System.out.println("Bilangan terbesar: " + max);

        // Untuk nutup program 
        input.close();
    }
}


//Catatan:
// Misalkan kita masukkan bilangan Ke-1: 7, Ke-2: 5, Ke-3: 19, Ke-4: 23, maka outputnya adalah bilangan terkecilnya itu 5 dan bilangan terbesarnya itu 23. 
