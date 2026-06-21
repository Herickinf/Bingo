package modelo;

import java.util.Random;

import bitwiseImp.Bitwise;
import bitwiseImp.BitwiseCarton;

public class Carton {

    BitwiseCarton numero;
    Bitwise marca;

    public Carton() {
        numero = new BitwiseCarton();
        marca = new Bitwise();
    }

    public void generarNumeros() {
        Random r = new Random();

        for (int i = 0; i < 20; i++) {
            int g = r.nextInt(1, 71);

            if (!pertenece(g)) {
                numero.setNumero(i, g);
            } else {
                while (pertenece(g)) {
                    g = r.nextInt(1, 71);
                }
                numero.setNumero(i, g);
            }
        }
    }

    public void marcar(int bolilla) {
        for (int i = 0; i < 20; i++) {
            if (bolilla == numero.getNumero(i)) {
                marca.Setbit1(i + 1);
                return;
            }
        }
    }

    public String mostraMarca() {
        int cant = 0;
        String S = "";

        for (int i = 0; i < 20; i++) {
            cant++;
            S += marca.GetBit(i + 1) + "\t";

            if (cant == 5) {
                S += "\n";
                cant = 0;
            }
        }

        return S;
    }

    public boolean esGanador() {
        boolean esGanador = true;

        for (int i = 1; i <= 20; i++) {
            if (marca.GetBit(i) == 0) {
                esGanador = false;
            }
        }

        return esGanador;
    }

    public boolean pertenece(int ele) {
        int i = 0;

        while (i < 20 && numero.getNumero(i) != ele) {
            i++;
        }

        return i < 20;
    }

    @Override
    public String toString() {
        String S = "";
        int cant = 0;

        for (int i = 0; i < 20; i++) {
            cant++;
            S += numero.getNumero(i) + "\t";

            if (cant == 5) {
                S += "\n";
                cant = 0;
            }
        }

        return S;
    }

    public static void main(String[] args) {
        Carton A = new Carton();

        A.generarNumeros();

        A.marcar(5);

        System.out.println(A.mostraMarca());
        System.out.println(A.toString());
    }

    public int getNumero(int posicion) {
    return numero.getNumero(posicion);
    }

    public boolean contiene(int valor) {
        return pertenece(valor);
    }

    public boolean estaMarcado(int posicion) {
        return marca.GetBit(posicion + 1) == 1;
    }

    public int cantidadMarcados() {
        int c = 0;

        for (int i = 1; i <= 20; i++) {
            if (marca.GetBit(i) == 1) {
                c++;
            }
        }

        return c;
    }
}