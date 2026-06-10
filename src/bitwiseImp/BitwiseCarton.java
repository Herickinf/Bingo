package bitwiseImp;

public class BitwiseCarton {

    private final int[] datos;

    public BitwiseCarton() {
        datos = new int[5];
    }

    public void setNumero(int indice, int valor) {
        if (indice < 0 || indice >= 20) {
            return;
        }

        int inicioBit = indice * 7;

        for (int i = 0; i < 7; i++) {
            int bitValor = (valor >> i) & 1;

            int posicionGlobal = inicioBit + i;
            int entero = posicionGlobal / 32;
            int bit = posicionGlobal % 32;

            if (bitValor == 1) {
                datos[entero] |= (1 << bit);
            } else {
                datos[entero] &= ~(1 << bit);
            }
        }
    }

    public int getNumero(int indice) {
        if (indice < 0 || indice >= 20) {
            return 0;
        }

        int inicioBit = indice * 7;
        int valor = 0;

        for (int i = 0; i < 7; i++) {
            int posicionGlobal = inicioBit + i;
            int entero = posicionGlobal / 32;
            int bit = posicionGlobal % 32;

            int bitValor = (datos[entero] >> bit) & 1;

            valor |= (bitValor << i);
        }

        return valor;
    }
}