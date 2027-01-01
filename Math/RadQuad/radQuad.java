import java.util.Scanner;

public class radQuad {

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

        result = Math.sqrt(num);
        System.out.println("Radice quadrata: " + result);

        // Chiusura oggetto scanner

        scanner.close();
        
    }
}