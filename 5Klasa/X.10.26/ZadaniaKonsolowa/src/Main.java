void main() {
    Scanner scanner = new Scanner(System.in);

    int n = scanner.nextInt();

    List<Integer> kierunki = new ArrayList<>();

    
}

int znajdzMobilny(int a){
    int maks = 0;
    int iteracja = 0;
    int indeks = -1;
    while (a > 0){
        int dziesietne = a % 10;
        a = a / 10;
        iteracja++;
        if (dziesietne > maks) {
            maks = dziesietne;
            indeks = iteracja;
        }
    }

    return indeks;
}
