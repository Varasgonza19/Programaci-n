package Tema2;

import java.util.Scanner;

public class Ejercicio_20 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número entero: ");
        int numero = sc.nextInt();

        int suma = 0;

        for (int i = numero; i < numero + 100; i++) {
            suma += i;
            System.out.println("Sumamos" + i);


        }
        System.out.println("La suma de los siguientes 100 número serián" + suma);

        sc.close();
    }


}
