package Negocion;

public class Bingo {

    Carton[] Carton;
    Bolillero Bolillero;
    int Cartones;

    public Bingo(int cantCartones) {

        Carton = new Carton[cantCartones];

        for (int i = 0; i < cantCartones; i++) {
            Carton[i] = new Carton();
        }

        Bolillero = new Bolillero();
        Cartones = cantCartones;
    }

    public void jugar() {

        for (int i = 0; i < Cartones; i++) {
            Carton[i].generarNumeros();
            System.out.println(Carton[i] + "\n");
        }

        boolean esGanador = false;

        while (!esGanador) {

            int num = Bolillero.sorteo();

            System.out.println("Salida: " + num);

            for (int i = 0; i < Cartones; i++) {

                Carton[i].marcar(num);

                if (Carton[i].esGanador()) {

                    esGanador = true;

                    System.out.println("GANADOR LA CARTILLA: " + (i + 1));

                    break;
                }
            }
        }

        for (int i = 0; i < Cartones; i++) {
            System.out.println(Carton[i].mostraMarca());
        }
    }

    public static void main(String[] args) {

        Bingo A = new Bingo(30);

        A.jugar();
    }
}