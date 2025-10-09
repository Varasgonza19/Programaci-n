package Ejercicios_3;

import java.util.Scanner;

public class Ejercicio_14 {
    static void main() {

        Scanner sc = new Scanner(System.in);


        int[] billetes = {500, 200, 100, 50, 20, 10, 5};

        System.out.print("Introduce la cantidad que deseas retirar: ");
        int cantidad = sc.nextInt();

        System.out.println("Cantidad solicitada: " + cantidad + " €");
        System.out.println("Desglose en billetes:");

        for (int b : billetes) {
            int numBilletes = cantidad / b; // cuántos billetes de ese valor
            if (numBilletes > 0) {
                System.out.println(b + " €: " + numBilletes);
                cantidad = cantidad % b; // resto de la cantidad
            }
        }

        if (cantidad > 0) {
            System.out.println("Cantidad restante no se puede entregar en billetes: " + cantidad + " €");
        }

        sc.close();
    }
}





