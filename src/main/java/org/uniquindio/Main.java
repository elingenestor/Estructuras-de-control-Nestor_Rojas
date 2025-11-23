package org.uniquindio;

import  java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();



        // 1. PROGRAMA: Calcular IMC

        System.out.println("=== CALCULO DE IMC ===");

        System.out.print("Ingrese su peso en kilogramos: ");
        double peso = sc.nextDouble();

        System.out.print("Ingrese su altura en metros: ");
        double altura = sc.nextDouble();

        double imc = peso / (altura * altura);
        System.out.printf("Su IMC es: %.2f%n", imc);

        if (imc < 18.5) {
            System.out.println("Categoría: Bajo peso");
        } else if (imc < 24.9) {
            System.out.println("Categoría: Normal");
        } else if (imc < 29.9) {
            System.out.println("Categoría: Sobrepeso");
        } else {
            System.out.println("Categoría: Obesidad");
        }

        System.out.println();


        // 2. PROGRAMA: Juego de adivinar el número

        System.out.println("=== JUEGO: ADIVINA EL NÚMERO ===");

        int numeroSecreto = rand.nextInt(100) + 1; // número entre 1 y 100
        int intento;
        int maxIntentos = 7;
        boolean acerto = false;

        for (int i = 1; i <= maxIntentos; i++) {
            System.out.print("Intento " + i + ": Adivine el número: ");
            intento = sc.nextInt();

            if (intento == numeroSecreto) {
                System.out.println("¡Correcto! Adivinaste el número.");
                acerto = true;
                break;
            } else if (intento > numeroSecreto) {
                System.out.println("El número es menor.");
            } else {
                System.out.println("El número es mayor.");
            }
        }

        if (!acerto) {
            System.out.println("Se acabaron los intentos. El número era: " + numeroSecreto);
        }

        System.out.println();



        // 3. PROGRAMA: Ventas de la semana

        System.out.println("=== VENTAS DE LA SEMANA ===");

        double[] ventas = new double[7];
        double total = 0;
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        for (int i = 0; i < 7; i++) {
            System.out.print("Ingrese ventas del " + dias[i] + ": ");
            ventas[i] = sc.nextDouble();
            total += ventas[i];
        }

        double promedio = total / 7;

        // encontrar mejor y peor día
        double mayor = ventas[0];
        double menor = ventas[0];
        int diaMayor = 0, diaMenor = 0;

        for (int i = 1; i < 7; i++) {
            if (ventas[i] > mayor) {
                mayor = ventas[i];
                diaMayor = i;
            }
            if (ventas[i] < menor) {
                menor = ventas[i];
                diaMenor = i;
            }
        }

        System.out.println("\nTotal semanal: $" + total);
        System.out.println("Promedio diario: $" + promedio);
        System.out.println("Mejor día: " + dias[diaMayor] + " ($" + mayor + ")");
        System.out.println("Peor día: " + dias[diaMenor] + " ($" + menor + ")");

        sc.close();
    }
}