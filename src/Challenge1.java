import java.util.Scanner;

public class Challenge1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Entrez le nombre d’unités consommées: ");
        float facturation = s.nextFloat();
        float montant;

        if (facturation <= 100) {
            montant = facturation * 0.8f;
        } else if (facturation <= 300) {
            montant = facturation * 1.2f;
        } else {
            montant = facturation * 1.5f;
        }

        float taxe = montant * 0.1f;
        float total = montant + taxe;

        System.out.println("Détail de la facture :");
        System.out.println("Facture avant taxe : " + montant + " dh");
        System.out.println("Taxe (10%) : " + taxe + " dh");
        System.out.println("Facture totale : " + total + " dh");

        s.close();
    }
}
