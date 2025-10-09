package Ejercicios_2;

import java.util.Scanner;

public class Ejercicio_4 {
    public static void main(String[] a) {


        {
            Scanner sc = new Scanner(System.in);


            System.out.print("Introduce un número entero: ");
            int numero = sc.nextInt();


            int doble = numero * 2;
            int triple = numero * 3;


            System.out.println("El doble de " + numero + " es: " + doble);
            System.out.println("El triple de " + numero + " es: " + triple);


        }
    }


}

