import java.util.Scanner;

public class Consomation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrer la consommation : ");
        int consomation = scanner.nextInt();

        double totalavanttaxe = 0.0;
        double taxe = 0.0;
        double TTC = 0.0;

        if (consomation <= 100) {
            totalavanttaxe = consomation * 0.8;
        } else if (consomation <= 300) {
            totalavanttaxe = 100 * 0.8;
            totalavanttaxe += (consomation - 100) * 1.2;
        } else {
            totalavanttaxe = 100 * 0.8;
            totalavanttaxe += 200 * 1.2;
            totalavanttaxe += (consomation - 300) * 1.5;
        }

        taxe = totalavanttaxe * 0.1;
        TTC = totalavanttaxe + taxe;

        System.out.println("Total avant taxe : " + totalavanttaxe);
        System.out.println("Taxe : " + taxe);
        System.out.println("Montant TTC : " + TTC);

        scanner.close();
    }
}
