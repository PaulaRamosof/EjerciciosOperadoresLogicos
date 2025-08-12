package ejerciciosOperadoresLogicos;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar edades
        System.out.print("Ingrese la edad de la primera persona: ");
        int edad1 = scanner.nextInt();

        System.out.print("Ingrese la edad de la segunda persona: ");
        int edad2 = scanner.nextInt();

        // Verificaciones
        boolean ambasMayoresDe18 = edad1 > 18 && edad2 > 18;
        boolean ambasMenoresDe30 = edad1 < 30 && edad2 < 30;
        boolean algunaMayorDe50 = edad1 > 50 || edad2 > 50;

        // Mostrar resultados
        System.out.println("\nResultados de la verificación:");
        System.out.println("¿Ambas personas son mayores de 18 años? " + ambasMayoresDe18);
        System.out.println("¿Ambas personas son menores de 30 años? " + ambasMenoresDe30);
        System.out.println("¿Alguna persona es mayor de 50 años? " + algunaMayorDe50);

        scanner.close();
    }
}