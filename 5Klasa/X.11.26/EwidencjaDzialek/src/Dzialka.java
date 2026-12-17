public class Dzialka implements IPowierzchnia {

    public int Numer;
    public int Szerokosc;
    public int Dlugosc;

    public Dzialka(int numer, int szerokosc, int dlugosc){
        Numer = numer;
        Szerokosc = szerokosc;
        Dlugosc = dlugosc;
    }

    @Override
    public int ObliczPole() {
        return Szerokosc * Dlugosc;
    }

    public String Opis(){
        return "Działka nr " + Numer + ": " + Szerokosc + " x " + Dlugosc + " m = " + (Szerokosc * Dlugosc) + " m²";
    }
}
