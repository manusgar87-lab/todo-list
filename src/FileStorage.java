import java.awt.Desktop;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    private final Path filePath;

    public FileStorage(String fileName) {
        this.filePath = Path.of(fileName);
        inizializzaFile();
    }

    private void inizializzaFile() {
        try {
            if (Files.notExists(filePath)) {
                Files.createFile(filePath);
            }
        } catch (IOException e) {
            System.err.println("Errore nella creazione del file: " + e.getMessage());
        }
    }

    public List<String> caricaAttivita() {
        try {
            return new ArrayList<>(Files.readAllLines(filePath));
        } catch (IOException e) {
            System.err.println("Errore durante la lettura del file: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void salvaAttivita(List<String> attivita) {
        try {
            Files.write(filePath, attivita);
        } catch (IOException e) {
            System.err.println("Errore durante il salvataggio: " + e.getMessage());
        }
    }

    public void apriFileEsterno() {
        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(filePath.toFile());
            } else {
                System.out.println("Apertura automatica non supportata. Il file si trova in: " + filePath.toAbsolutePath());
            }
        } catch (IOException e) {
            System.err.println("Impossibile aprire il file: " + e.getMessage());
        }
    }
}
