
public class Tranzitie {

    String stareCurenta;
    char   simbolCitit;
    char   simbolScris;
    String stareNoua;
    char   directie;    // 'L' = stanga, 'R' = dreapta, 'S' = stai pe loc

    public Tranzitie(String stareCurenta, char simbolCitit,
                     char simbolScris, String stareNoua, char directie) {
        this.stareCurenta = stareCurenta;
        this.simbolCitit  = simbolCitit;
        this.simbolScris  = simbolScris;
        this.stareNoua    = stareNoua;
        this.directie     = directie;
    }

    public String toString() {
        return "(" + stareCurenta + ", " + simbolCitit + ") -> "
             + "(" + stareNoua + ", " + simbolScris + ", " + directie + ")";
    }
}