import java.util.Scanner;

public class moltiplicazione {
    
    // Metodo principale

    public static void main(String[] args) {
        
        // Dichiarazione variabili utili al programma

        int num1;
        int num2;

        int result;

        // Creazione oggetto scanner

        Scanner scanner = new Scanner(System.in);

        // Inserimento primo numero

        System.out.println("Inserisci il primo numero: ");
        num1 = scanner.nextInt();

        // Inserimento secondo numero

        System.out.println("Inserisci il secondo numero: ");
        num2 = scanner.nextInt();

        // Risultato

        result = num1 * num2;
        System.out.println("Risultato: " + result);

        // Chiusura oggetto scanner

        scanner.close();

    }
}