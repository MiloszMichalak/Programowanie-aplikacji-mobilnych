import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Zadania {

    //1. Napisz program, który wczytuje dwie liczby całkowite i wypisuje ich sumę, różnicę, iloczyn oraz iloraz.
    public static void zadanie1() {
        Scanner scanner = new Scanner(System.in);

        int liczba1 = scanner.nextInt();
        int liczba2 = scanner.nextInt();

        System.out.println("Suma: " + (liczba1 + liczba2));
        System.out.println("Różnica: " + (liczba1 - liczba2));
        System.out.println("Iloczyn: " + (liczba1 * liczba2));
        System.out.println("Iloraz: " + (liczba1 / liczba2));
    }

    public static void zadanie4() {
        // 4. Napisz program obliczający największy wspólny dzielnik dwóch liczb za pomocą algorytmu Euklidesa.
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        IO.println("NWD: " + nwd(a, b));
    }

    private static int nwd(int a, int b){
        while (a != b){
            if (a > b){
                a -= b;
            } else {
                b -= a;
            }
        }
        return b;
    }

    public static void zadanie5(){
        // 5. Napisz program obliczający najmniejszą wspólną wielokrotność dwóch liczb.
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        IO.println("NWW" + (a * b)/nwd(a, b));
    }

    public static void zadanie9(){
        // 9. Napisz program wypisujący wszystkie liczby pierwsze z podanego zakresu.
        // Sito eratostenesa
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        boolean[] jestZlozona = new boolean[n + 1];
        List<Integer> liczbyPierwsze = new ArrayList<>();

        for (int i = 2; i <= n; i++) {
            if (!jestZlozona[i]) {
                liczbyPierwsze.add(i);
                for (long j = (long) i * i; j <= n; j += i) {
                    jestZlozona[(int) j] = true;
                }
            }
        }

        liczbyPierwsze.forEach(liczba -> IO.println(liczba + ", "));
    }

    public static void zadanie11(){
        // 11. Napisz program generujący n początkowych wyrazów ciągu Fibonacciego.
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        int a = 0;
        int b = 1;

        for (int i = 0; i < n; i++) {
            int suma = a + b;
            a = b;
            b = suma;
            IO.println(a);
        }
    }
}
