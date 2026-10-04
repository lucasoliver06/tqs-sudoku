package test;
import main.modelo.Posicion;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PosicionTest {

    @Test
    void getFila() {
        Posicion posicion = new Posicion(1,2);
        assertEquals(1, posicion.getFila();
    }

    @Test
    void getColumna() {
        Posicion posicion = new Posicion(1,2);
        assertEquals(2, posicion.getColumna());
    }

    @Test
    void setFila() {
        Posicion posicion = new Posicion(1,2);
        posicion.setFila(2);
        assertEquals(2, posicion.getFila());
    }

    @Test
    void setColumna() {
        Posicion posicion = new Posicion(1,2);
        posicion.setColumna(3);
        assertEquals(3, posicion.getColumna());
    }

    @Test
    void esValida() {
    }
}