package Vista;

import Negocion.Bingo;
import modelo.Carton;

public class BingodViewModel {

    private final Bingo bingo;

    public BingodViewModel() {

        bingo = new Bingo(1);

        bingo.getCarton(0).generarNumeros();
    }

    private Carton carton() {
        return bingo.getCarton(0);
    }

    public int getNumeroCarton(int posicion) {
        return carton().getNumero(posicion);
    }

    public boolean estaMarcado(int posicion) {
        return carton().estaMarcado(posicion);
    }

    public boolean contieneNumero(int numero) {
        return carton().contiene(numero);
    }

    public int getCantidadMarcados() {
        return carton().cantidadMarcados();
    }

    public boolean esGanador() {
        return carton().esGanador();
    }

    public int sacarBolilla() {
        return bingo.getBolillero().sorteo();
    }

    public int getCantidadBolillasCantadas() {
        return bingo.getBolillero().getCant();
    }

    public void marcarBolilla(int numero) {
        carton().marcar(numero);
    }

    public void nuevoJuego() {

        bingo.getBolillero().reiniciar();

        carton().generarNumeros();
    }
}