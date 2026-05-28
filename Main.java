import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        
        String caleFisier = "configuratie anbn.txt";

        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Sir de intrare: ");
        String input = scanner.nextLine().trim();

        
        CititorFisier cititor = new CititorFisier();
        cititor.citeste(caleFisier);

        
        MasinaTuring masina = new MasinaTuring(
            cititor.stareInitiala,
            cititor.stariFinale,
            cititor.tranzitii
        );

        boolean acceptat = masina.ruleaza(input);

        System.out.println("\nCuvantul este: " + (acceptat ? "ACCEPTAT" : "RESPINS"));
    }
}