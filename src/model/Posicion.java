package src.model;

public class Posicion {

    private int fila;
    private int columna;

    public Posicion(int fila, int columna) {
    }

    public int getFila() { return fila; }

    public int getColumna() {
        return columna;
    }

    public void setFila(int fila) { this.fila = fila; }

    public void setColumna(int columna) { this.columna = columna; }

    public static boolean esValida(int fila, int columna) {
        return(fila <= 8 || fila >= 0 || columna <= 8 || columna >= 0);
    }
}