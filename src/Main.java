import java.util.Scanner;

public class Main{
    public static void main(String[] argv){
        FileStorage storage = new FileStorage("tasks.txt");
        ToDo manager = new ToDo(storage);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Benvenuto nella tua to-do list!");
        int comando = -1;
        do{
            stampaMenu();
            comando = leggiNumero(scanner);
            switch(comando){
                case 0 -> {
                    System.out.print("Inserisci la nuova attività: ");
                    String testo = scanner.nextLine().trim();
                    manager.aggiungi(testo);
                }
                case 1 -> {
                    if (manager.isVuota()) {
                        System.out.println("Niente da rimuovere!");
                        break;
                    }
                    manager.visualizza();
                    System.out.print("Numero dell'attività da rimuovere: ");
                    int indice = leggiNumero(scanner) - 1;
                    if (!manager.rimuovi(indice)) {
                        System.out.println("Numero non valido!");
                    }
                }
                case 2 -> {
                    if (manager.isVuota()) {
                        System.out.println("Niente da modificare!");
                        break;
                    }
                    manager.visualizza();
                    System.out.print("Numero dell'attività da modificare: ");
                    int indice = leggiNumero(scanner) - 1;
                    System.out.print("Nuovo testo: ");
                    String nuovoTesto = scanner.nextLine().trim();
                    if (!manager.modifica(indice, nuovoTesto)) {
                        System.out.println("Numero o testo non valido.");
                    }
                }
                case 3 -> manager.visualizza();
                case 4 -> {
                    System.out.println("Apertura del file in corso...");
                    manager.openFile();
                }
                case 5 -> System.out.println("Uscita in corso. A presto!");
                default -> System.out.println("Comando non riconosciuto, riprova.");
            }
        } while (comando != 5);
        scanner.close();
    }
        
    private static int leggiNumero(Scanner scanner){
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    private static void stampaMenu() {
        System.out.println("""
                
                Seleziona il comando da eseguire:
                0 - Aggiungi attività
                1 - Rimuovi attività
                2 - Modifica attività
                3 - Visualizza lista in console
                4 - Apri il file di testo esterno
                5 - Esci""");
        System.out.print("> ");
    }
}
    