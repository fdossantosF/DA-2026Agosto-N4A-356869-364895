package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;
import ort.da.batallaNaval.enums.Orientacion;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class Oceano {
    private int filas;
    private int columnas;
    private Celda[][] celdas;

    public Oceano(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.celdas = new Celda[filas][columnas];
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                celdas[f][c] = new Celda(f, c);
            }
        }
    }

    public boolean estaDentro(int fila, int columna) {
        return fila >= 0 && fila < filas && columna >= 0 && columna < columnas;
    }

    public Celda getCelda(int fila, int columna) {
        if (!estaDentro(fila, columna)) {
            return null;
        }
        return celdas[fila][columna];
    }

    /**
     * Experto: el océano conoce todas sus celdas, entonces es quien puede validar
     * y ubicar un barco. La celda indicada es la proa (CU02, paso 6, p. 9).
     *
     * TODO: implementar las tres validaciones del flujo alternativo 5 (p. 9):
     * 1. ninguna parte del barco cae fuera del océano (usar estaDentro)
     * 2. ninguna celda ya está ocupada
     * 3. ninguna celda vecina (incluidas diagonales) está ocupada
     * Si alguna falla, lanzar BatallaNavalException con un mensaje claro.
     * Si todas pasan, llamar barco.agregarCelda(...) para cada celda.
     */
    public void posicionar(Barco barco, int fila, int columna, Orientacion orientacion)
            throws BatallaNavalException {
        throw new BatallaNavalException("Posicionar barcos todavía no está implementado");
    }

    /**
     * Experto: el océano conoce todas sus celdas y cada celda sabe si tiene barco
     * y si fue disparada. Si no queda ninguna parte de barco sin disparar, están todos hundidos.
     */
    public boolean todosLosBarcosHundidos() {
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (celdas[f][c].tieneBarco() && !celdas[f][c].fueDisparada()) {
                    return false;
                }
            }
        }
        return true;
    }

    public int getCantidadCeldas() {
        return filas * columnas;
    }

    /** Celdas a las que todavía se puede disparar (útil para las tácticas). */
    public List<Celda> getCeldasNoDisparadas() {
        List<Celda> resultado = new ArrayList<>();
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (!celdas[f][c].fueDisparada()) {
                    resultado.add(celdas[f][c]);
                }
            }
        }
        return resultado;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }
}
