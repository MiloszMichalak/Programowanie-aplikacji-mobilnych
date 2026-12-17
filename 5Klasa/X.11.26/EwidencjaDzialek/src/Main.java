import java.util.ArrayList;
import java.util.Random;

void main() {
    Random random = new Random();
    List<Dzialka> dzialki = new ArrayList<>();;

    for (int i = 1; i <= 10; i++) {
        dzialki.add(new Dzialka(i, random.nextInt(10,51), random.nextInt(10,51)));
    }

    int suma = 0;
    for (Dzialka dzialka:dzialki) {
        System.out.println(dzialka.Opis());
        suma += dzialka.ObliczPole();
    }

    System.out.println("Łaczna: " + suma);
}
