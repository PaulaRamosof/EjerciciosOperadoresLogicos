package ejerciciosOperadoresLogicos;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita la edad de Pepito
        System.out.print("Ingresa la edad de Pepito: ");
        int edadPepito = scanner.nextInt();

        // Solicita la edad de Juan
        System.out.print("Ingresa la edad de Juan: ");
        int edadJuan = scanner.nextInt();

        // Comparaciones
        System.out.println("¿Pepito es mayor que Juan? " + (edadPepito > edadJuan));
        System.out.println("¿Pepito es menor que Juan? " + (edadPepito < edadJuan));
        System.out.println("¿Pepito tiene la misma edad que Juan? " + (edadPepito == edadJuan));
    }
}

