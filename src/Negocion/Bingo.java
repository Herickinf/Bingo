package Negocion;

import modelo.Bolillero;
import modelo.Carton;

public class Bingo {

    public static void main(String[] args) {

    Bingo bingo = new Bingo(30);

    bingo.jugar();
}

    private Carton[] cartones;
    private Bolillero bolillero;
    private int cantidadCartones;

    public Bingo(int cantCartones) {

        cantidadCartones = cantCartones;

        cartones = new Carton[cantCartones];

        for (int i = 0; i < cantCartones; i++) {
            cartones[i] = new Carton();
        }

        bolillero = new Bolillero();
    }

    public Carton getCarton(int indice) {
        return cartones[indice];
    }

    public Bolillero getBolillero() {
        return bolillero;
    }

    public int getCantidadCartones() {
        return cantidadCartones;
    }

    public void jugar() {

        for (int i = 0; i < cantidadCartones; i++) {
            cartones[i].generarNumeros();
            System.out.println(cartones[i] + "\n");
        }

        boolean esGanador = false;

        while (!esGanador) {

            int num = bolillero.sorteo();

            System.out.println("Salida: " + num);

            for (int i = 0; i < cantidadCartones; i++) {

                cartones[i].marcar(num);

                if (cartones[i].esGanador()) {

                    esGanador = true;

                    System.out.println("GANADOR LA CARTILLA: " + (i + 1));

                    break;
                }
            }
        }

        for (int i = 0; i < cantidadCartones; i++) {
            System.out.println(cartones[i].mostraMarca());
        }
    }
}