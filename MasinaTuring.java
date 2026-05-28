import java.util.ArrayList;

// Masina Turing determinista.
// Primeste configuratia (stare initiala, stari finale, tranzitii)
// si ruleaza pe un sir de intrare.
public class MasinaTuring {

    private String               stareInitiala;
    private ArrayList<String>    stariFinale;
    private ArrayList<Tranzitie> tranzitii;

    private static final int MAX_PASI = 10000;

    public MasinaTuring(String stareInitiala,
                        ArrayList<String> stariFinale,
                        ArrayList<Tranzitie> tranzitii) {
        this.stareInitiala = stareInitiala;
        this.stariFinale   = stariFinale;
        this.tranzitii     = tranzitii;
    }

    public boolean ruleaza(String input) {

        Banda  banda        = new Banda(input);
        String stareActuala = stareInitiala;
        int    nrPasi       = 0;
        System.out.println("MASINA TURING - Executie");
        System.out.println("Input: \"" + input + "\"");
        System.out.println();

        afiseazaConfiguratie(nrPasi, stareActuala, banda);

        while (true) {

            // 1. Verificam daca suntem intr-o stare finala -> ACCEPTAT
            if (stariFinale.contains(stareActuala)) {
                System.out.println();
                System.out.println("=== MASINA S-A OPRIT ===");
                System.out.println("=> ACCEPTAT in starea: " + stareActuala);
                System.out.println("Banda finala: " + banda);
                return true;
            }

            // 2. Verificam limita de pasi -> TIMEOUT
            if (nrPasi >= MAX_PASI) {
                System.out.println();
                System.out.println("=== MASINA S-A OPRIT ===");
                System.out.println("=> TIMEOUT dupa " + nrPasi + " pasi");
                return false;
            }

            // 3. Citim simbolul de pe banda
            char simbolCitit = banda.citeste();

            // 4. Cautam o tranzitie potrivita
            Tranzitie tranzitieGasita = cautaTranzitie(stareActuala, simbolCitit);

            // 5. Daca nu exista tranzitie -> BLOCAT (respins)
            if (tranzitieGasita == null) {
                System.out.println();
                System.out.println("=== MASINA S-A OPRIT ===");
                System.out.println("=> RESPINS: nu exista tranzitie pentru ("
                    + stareActuala + ", '" + simbolCitit + "')");
                System.out.println("Banda finala: " + banda);
                return false;
            }

            // 6. Aplicam tranzitia
            banda.scrie(tranzitieGasita.simbolScris);

            if (tranzitieGasita.directie == 'L') {
                banda.mergeStanga();
            } else if (tranzitieGasita.directie == 'R') {
                banda.mergeDreapta();
            }
            // daca directia e 'S' nu miscam capul

            stareActuala = tranzitieGasita.stareNoua;
            nrPasi++;

            afiseazaConfiguratie(nrPasi, stareActuala, banda);
        }
    }

    private void afiseazaConfiguratie(int pas, String stare, Banda banda) {
        System.out.println("Pas " + String.format("%2d", pas) +
                           " | Stare: " + String.format("%-6s", stare) +
                           " | Banda: " + banda);
    }

    private Tranzitie cautaTranzitie(String stare, char simbol) {
        for (Tranzitie t : tranzitii) {
            if (t.stareCurenta.equals(stare) && t.simbolCitit == simbol) {
                return t;
            }
        }
        return null;
    }
}