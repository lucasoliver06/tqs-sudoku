package main.modelo;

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

    public boolean esValida() {
        return false;
    }
}