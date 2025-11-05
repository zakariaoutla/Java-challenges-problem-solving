import java.util.Scanner;

public class challenge2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int x = 0;
        int y = 0;
        String num;

        System.out.println("Entrez une série de commandes (UP, DOWN, LEFT, RIGHT). Tapez STOP pour arrêter.");

        while (true) {
            System.out.print("> ");
            num = s.next().toLowerCase();

            if (num.equals("stop")) {
                break; // on sort de la boucle
            }

            switch (num) {
                case "up":
                    y += 1;
                    break;
                case "down":
                    y -= 1;
                    break;
                case "left":
                    x -= 1;
                    break;
                case "right":
                    x += 1;
                    break;
                default:
                    System.out.println("Commande invalide : " + num);
            }
        }

        System.out.println("\nPosition finale du robot : (" + x + ", " + y + ")");
        if (x == 0 && y == 0) {
            System.out.println("Le robot est revenu à la position initiale (0, 0).");
        } else {
            System.out.println("Le robot n'est pas revenu à la position initiale.");
        }

        s.close();
    }
}
