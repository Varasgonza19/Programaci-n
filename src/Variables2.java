public class Variables2 {
    public static void main(String[] args) {

        double ahorros = 100;
        double precioVideojuego = 79.90;

        System.out.println("Tengo estos ahorros " + ahorros );
        System.out.println("me voy comprar un vieojuego q vale " + precioVideojuego);
        System.out.println("Me he quedado con " + (ahorros - precioVideojuego));

        ahorros = ahorros - precioVideojuego;
    }
}
