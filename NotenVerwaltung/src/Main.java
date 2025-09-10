import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Klasse klasse = new Klasse("4AHWII");

        boolean running = true;
        while (running) {
            System.out.println("\n \n --Noten Verwaltung--");
            System.out.println("Zahl eingeben zum auswählen");
            System.out.println("1. Schüler hinzufügen");
            System.out.println("2. Schüler anzeigen");
            System.out.println("3. Durchschnitt berechen");
            System.out.println("4. beenden");
            int auswahl = scanner.nextInt();
            scanner.nextLine();

            switch (auswahl) {
                case 1:
                    System.out.println("Name des Schülers: ");
                    String name = scanner.nextLine();
                    System.out.println("Note (1-5)");

                    try {
                        int note = scanner.nextInt();
                        while (note < 1 || note > 5) {
                            System.out.println("Bitte Gültige zahl eingeben: ");
                            note = scanner.nextInt();
                        }
                        klasse.addSchueler(new Schueler(name, note));
                    } catch (InputMismatchException e) {
                        System.out.println("Es sollte eine zahl sein dummy");
                    }
                    break;
                case 2:
                    klasse.showSchueler();
                    break;
                case 3:
                    System.out.println("Klassendurchschnitt: " + klasse.getDurchschnitt());
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println("Unzulässige eingabe!!!!");
                    break;
            }

        }

    }
}