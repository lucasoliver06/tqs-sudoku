package src.test;
import src.model.Posicion;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PosicionTest {

    @Test
    void testGetFila() {
        Posicion posicion = new Posicion(1,2);
        assertEquals(1, posicion.getFila();
    }

    @Test
    void testGetColumna() {
        Posicion posicion = new Posicion(1,2);
        assertEquals(2, posicion.getColumna());
    }

    @Test
    void testSetFila() {
        Posicion posicion = new Posicion(1,2);
        posicion.setFila(2);
        assertEquals(2, posicion.getFila());
    }

    @Test
    void testSetColumna() {
        Posicion posicion = new Posicion(1,2);
        posicion.setColumna(3);
        assertEquals(3, posicion.getColumna());
    }

    @Test
    void testEsValida() {
        // Prueba de valores interiores
        assertTrue(Posicion.esValida(4, 4));

        // Valores frontera de la FILA (columna segura en 4)
        assertTrue(Posicion.esValida(0, 4));
        assertTrue(Posicion.esValida(8, 4));

        // Valores frontera de la COLUMNA (fila segura en 4)
        assertTrue(Posicion.esValida(4, 0));
        assertTrue(Posicion.esValida(4, 8));

        // Límites inválidos de la FILA (columna segura en 4)
        assertFalse(Posicion.esValida(-1, 4));
        assertFalse(Posicion.esValida(9, 4));

        // Límites inválidos de la COLUMNA (fila segura en 4)
        assertFalse(Posicion.esValida(4, -1));
        assertFalse(Posicion.esValida(4, 9));
    }
}