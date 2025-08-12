package ejerciciosOperadoresLogicos;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita el peso
        System.out.print("Ingresa tu peso en kilogramos: ");
        double peso = scanner.nextDouble();

        // Solicita la altura en centímetros
        System.out.print("Ingresa tu altura en centímetros: ");
        double alturaCm = scanner.nextDouble();

        // Convierte la altura a metros
        double alturaM = alturaCm / 100;

        // Calcula el IMC
        double imc = peso / (alturaM * alturaM);

        // Castea el IMC a entero
        int imcEntero = (int) imc;

        // Muestra los resultados
        System.out.println("Tu IMC exacto es: " + imc);
        System.out.println("Tu IMC entero es: " + imcEntero);
    }
}