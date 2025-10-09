package Tema2;

import java.util.Scanner;

public class PruebaConElSi {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce tu edad");
        int edad = sc.nextInt();

        // IF anidados
        if (edad >= 18) {
            if (edad >= 65) {
                System.out.println("Eres jubilado");
            } else {

                System.out.println("Eres mayor de edad");
            }
        } else {

            System.out.println("Eres menor de edad");
        }

        sc.close();

    }

}
