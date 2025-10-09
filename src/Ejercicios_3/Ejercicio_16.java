package Ejercicios_3;

import java.util.Scanner;

public class Ejercicio_16 {
    static void main() {


        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número para mostrar su tabla de multiplicar: ");
        int numero = sc.nextInt();

        System.out.println("Tabla de multiplicar del " + numero + ":");

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        sc.close();
    }
}







