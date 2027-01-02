import java.util.Scanner;

public class potenza {
    
    // Metodo principale

    public static void main(String[] args) {
        
        // Dichiarazione variabili utili al programma

        double num1;
        double num2;

        double result;

        // Creazione oggetto input

        Scanner scanner = new Scanner(System.in);

        // Inserimento primo numero

        System.out.println("Inserisci il primo numero: ");
        num1 = scanner.nextDouble();

        // Inserimento secondo numero

        System.out.println("Inserisci il secondo numero: ");
        num2 = scanner.nextDouble();

        // Risultato

        result = Math.pow(num1,num2);
        System.out.println("Risultato: " + result);

        // Chiusura oggetto scanner

        scanner.close();

    }
}