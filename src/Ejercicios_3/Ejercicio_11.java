package Ejercicios_3;

import java.util.Scanner;

public class Ejercicio_11 {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el radio de la circunferencia: ");
        double radio = sc.nextDouble();

        double longitud = 2 * Math.PI * radio;       // Fórmula: L = 2πr
        double area = Math.PI * Math.pow(radio, 2);  // Fórmula: A = πr²

        System.out.println("La longitud de la circunferencia es: " + longitud);
        System.out.println("El área de la circunferencia es: " + area);

        sc.close();
    }
}





