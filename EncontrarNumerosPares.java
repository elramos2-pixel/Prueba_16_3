import java.util.Scanner;

public class EncontrarNumerosPares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa el número inicial: ");
        int inicio = scanner.nextInt();
        
        System.out.print("Ingresa el número final: ");
        int fin = scanner.nextInt();
        
        System.out.println("Números pares entre " + inicio + " y " + fin + ":");
        
        for (int i = inicio; i <= fin; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
        
        scanner.close();
    }
}