import java.util.Scanner;

public class eccesso {
    
    // Metodo principale

    public static void main(String[] args) {
        
        // Dichiarazione variabili utili al programma

        double num;
        double result;

        // Creazione oggetto input

        Scanner scanner = new Scanner(System.in);

        // Inserimento numero

        System.out.println("Inserisci un numero: ");
        num = scanner.nextDouble();

        // Risultato

        result = Math.ceil(num);
        System.out.println("Arrotondamento per eccesso: " + result);

        // Chiusura oggetto scanner

        scanner.close();
        
    }
}
