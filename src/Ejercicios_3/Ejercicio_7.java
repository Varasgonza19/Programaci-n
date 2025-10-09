package Ejercicios_3;

import java.util.Scanner;

public class Ejercicio_7 {
    static void main() {

        {
            Scanner sc = new Scanner(System.in);

            System.out.print("Introduce un carácter: ");
            char c = sc.next().charAt(0);


            String resultado = (c >= 'A' && c <= 'Z')
                    ? "El carácter '" + c + "' es una letra mayúscula."
                    : "El carácter '" + c + "' NO es una letra mayúscula.";

            System.out.println(resultado);

            sc.close();

        }


    }
}
