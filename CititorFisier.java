import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class CititorFisier {

    public String               stareInitiala;
    public ArrayList<String>    stariFinale = new ArrayList<>();
    public ArrayList<Tranzitie> tranzitii   = new ArrayList<>();

    public void citeste(String caleFisier) throws Exception {

        BufferedReader reader = new BufferedReader(new FileReader(caleFisier));
        int numarLinie = 0;
        String linie;

        while ((linie = reader.readLine()) != null) {

            linie = linie.trim();

            if (linie.isEmpty()) {
                continue;
            }

            numarLinie++;

            if (numarLinie == 1) {
                stareInitiala = linie;

            } else if (numarLinie == 2) {
                String[] campuri = linie.split("\\s+");
                for (String stare : campuri) {
                    stariFinale.add(stare);
                }

            } else {
                String[] campuri = linie.split("\\s+");

                if (campuri.length != 5) {
                    System.out.println("Eroare la linia: \"" + linie + "\"");
                    System.out.println("O tranzitie trebuie sa aiba exact 5 campuri separate prin spatiu.");
                    reader.close();
                    return;
                }

                String stareCurenta = campuri[0];
                char   simbolCitit  = campuri[1].charAt(0);
                char   simbolScris  = campuri[2].charAt(0);
                String stareNoua    = campuri[3];
                char   directie     = Character.toUpperCase(campuri[4].charAt(0));

                tranzitii.add(new Tranzitie(stareCurenta, simbolCitit, simbolScris, stareNoua, directie));
            }
        }

        reader.close();

        System.out.println("Stare initiala : " + stareInitiala);
        System.out.println("Stari finale   : " + stariFinale);
        System.out.println("Tranzitii      : " + tranzitii.size());
        for (Tranzitie t : tranzitii) {
            System.out.println("  " + t);
        }
        System.out.println("------------------------------");
    }
}