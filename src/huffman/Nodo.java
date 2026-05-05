package huffman;

class Nodo implements Comparable<Nodo> {
    char caracter;
    int frecuencia;
    Nodo izquierda, derecha;

    public Nodo(char caracter, int frecuencia) {
        this.caracter = caracter;
        this.frecuencia = frecuencia;
    }

    public Nodo(Nodo izquierda, Nodo derecha) {
        this.caracter = '\0';
        this.frecuencia = izquierda.frecuencia + derecha.frecuencia;
        this.izquierda = izquierda;
        this.derecha = derecha;
    }

    @Override
    public int compareTo(Nodo o) {
        return this.frecuencia - o.frecuencia;
    }
}
