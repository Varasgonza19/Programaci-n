package Ejercicios_2;

public class Ejercicio_2 {
    public static void main(String[] args) {

        int A = 10;

        System.out.println("El número " + A + " es " + (A % 2 == 0 ? "par" : "impar"));
        System.out.println("El número " + A + " es " + (A >= 0 ? "positivo" : "negativo"));
        System.out.println("El número " + A + " es " + (A >= 100 ? "mayor que 100" : "menor que 100"));
        System.out.println("El número " + A + " es " + (A % 5 == 0? "sí es múltiplo de 5" : "no es múltiplo de 5"));
        System.out.println("El número " + A + " es " + (A % 10 == 0? "sí es múltiplo de 10" : "no es múltiplo de 10"));
    }
}
