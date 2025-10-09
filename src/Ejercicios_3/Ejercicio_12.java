package Ejercicios_3;

import java.util.Scanner;

public class Ejercicio_12 {
    static void main() {
        {
            final double IVA = 0.21; // constante del 21%
            Scanner sc = new Scanner(System.in);

            System.out.print("Introduce el precio del producto: ");
            double precioBase = sc.nextDouble();

            double precioFinal = precioBase * (1 + IVA);

            System.out.println("Precio base: " + precioBase + " €");
            System.out.println("IVA (21%): " + (precioBase * IVA) + " €");
            System.out.println("Precio final con IVA: " + precioFinal + " €");

            sc.close();
        }
    }


}

