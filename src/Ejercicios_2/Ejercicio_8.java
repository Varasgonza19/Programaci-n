package Ejercicios_2;

import java.util.Scanner;

public class Ejercicio_8 {
    public static void main(String[] a) {
        {
            Scanner sc = new Scanner(System.in);


            System.out.print("Introduce un número de 3 cifras: ");
            int numero = sc.nextInt();


            int centenas = numero / 100;
            int decenas = (numero / 10) % 10;
            int unidades = numero % 10;


            System.out.println("Centena: " + centenas);
            System.out.println("Decena: " + decenas);
            System.out.println("Unidad: " + unidades);

            sc.close();


        }
    }


}

