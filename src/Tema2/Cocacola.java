package Tema2;

import java.util.Scanner;

public class Cocacola {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double dinero;

        System.out.println("Cuánto pasta tienes");
        dinero = sc.nextDouble();

        if (dinero >= 7) {
            System.out.println("Puedes comprar una cocacola y un bocadillo");
        } else if (dinero >= 5) {
            System.out.println("Puedes comprar un agua y un bocadillo");
        } else if (dinero >= 2) {
            System.out.println("Puedes comprar una cocacola");
        } else {
            System.out.println("Solo puedes comprar un agua");
        }

        sc.close();


    }
}
