import java.util.ArrayList;

public class Banda {

    public static final char BLANK = 'B';

    private ArrayList<Character> celule = new ArrayList<>();
    private int pozitieCapului = 0;

    public Banda(String input) {
        for (int i = 0; i < input.length(); i++) {
            celule.add(input.charAt(i));
        }
        celule.add(BLANK);
        pozitieCapului = 0;
    }

    public char citeste() {
        return celule.get(pozitieCapului);
    }

    public void scrie(char simbol) {
        celule.set(pozitieCapului, simbol);
    }

    public void mergeDreapta() {
        pozitieCapului++;
        if (pozitieCapului >= celule.size()) {
            celule.add(BLANK);
        }
    }

    public void mergeStanga() {
        if (pozitieCapului == 0) {
            System.out.println("ATENTIE: capul a ajuns la marginea stanga a benzii!");
            return;
        }
        pozitieCapului--;
    }

    
    public int getPozitieCapului() {
        return pozitieCapului;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < celule.size(); i++) {
            char c = celule.get(i);
            if (i == pozitieCapului) {
                sb.append("[" + c + "]");
            } else {
                sb.append(" " + c + " ");
            }
        }
        return sb.toString();
    }
}