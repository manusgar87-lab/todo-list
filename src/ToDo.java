import java.util.List;


public class ToDo {
    private final FileStorage storage;
    private final List<String> attivita;
    
    public ToDo(FileStorage storage){
        this.storage = storage;
        this.attivita = storage.caricaAttivita();
    }
    public void aggiungi(String descrizione){
        if(descrizione == null || descrizione.isBlank()){
            System.out.println("L'attività non può essere nulla o vuota!");
            return;
        }
        attivita.add(descrizione.trim());
        storage.salvaAttivita(attivita);
        System.out.println("Attività aggiunta!");
    }
    public boolean rimuovi(int indice){
        if(indice <0 || indice > attivita.size()){
            System.out.println("Indice non valido!");
            return false;
        }
        attivita.remove(indice);
        storage.salvaAttivita(attivita);
        System.out.println("Attività rimossa!");
        return true;
    }
    public boolean modifica(int indice,String descrizione){
        if(indice <0 || indice > attivita.size()){
            System.out.println("Indice non valido!");
            return false;
        }
        if(descrizione == null || descrizione.isBlank()){
            System.out.println("L'attività non può essere nulla o vuota!");
            return false;
        }
        attivita.set(indice,descrizione.trim());
        storage.salvaAttivita(attivita);
        System.out.println("Modifica effettuata!");
        return true;
    }
    public void visualizza(){
        if(attivita.isEmpty()){
            System.out.println("La lista è vuota!");
            return;
        }
        for(int i = 0; i < attivita.size();i++){
            System.out.println((i+1) +")  "+ attivita.get(i));
        }
    }
    public void openFile(){
        storage.apriFileEsterno();
    }
    public boolean isVuota(){
        return attivita.isEmpty();
    }
}
