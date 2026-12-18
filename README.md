# To-Do List in Java (CLI)

Applicazione da riga di comando scritta in Java per gestire una lista di attività salvata su file di testo, con possibilità di aprire direttamente il file nell'editor predefinito del sistema operativo.

## Funzionalità

- **Aggiungi attività** con salvataggio automatico su file
- **Rimuovi attività** selezionandola tramite indice
- **Modifica attività** esistente
- **Visualizza lista** direttamente in console
- **Apri file esterno** (`tasks.txt`) tramite l'editor predefinito del sistema

## Struttura del progetto

```text
todo-list/
├── .gitignore
├── README.md
└── src/
    └── todo/
        ├── Main.java          # Menu interattivo e gestione input/output
        ├── TodoManager.java   # Logica di gestione della lista in memoria
        └── FileStorage.java   # Lettura, scrittura e apertura del file .txt
```

## Requisiti

- **Java JDK 17** o superiore

## Compilazione ed esecuzione

Apri il terminale nella cartella principale del progetto ed esegui:

```bash
javac -d out src/todo/*.java
java -cp out todo.Main
```

Al primo avvio verrà creato automaticamente il file `tasks.txt` nella cartella principale.