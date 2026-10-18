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
     * y si fue disparada. Si no queda ninguna parte de barco sin disparar, están
     * todos hundidos.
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

    // public void validarPosicionamiento(Barco barco, int fila, int columna,
    // Orientacion orientacion)
    // throws BatallaNavalException {
    // for (int i = 0; i < barco.getTamanio(); i++) {
    // int f = fila;
    // int c = columna;
    // if (orientacion == Orientacion.HORIZONTAL) {
    // c = columna + i; // la proa es el extremo izquierdo: crece hacia la derecha
    // } else {
    // f = fila - i; // la proa es el extremo inferior: crece hacia arriba
    // }
    // if (!estaDentro(f, c)) {
    // throw new BatallaNavalException("El barco queda fuera del océano");
    // }
    // if (celdas[f][c].tieneBarco()) {
    // throw new BatallaNavalException("El barco se superpone con otro barco");
    // }
    // if (tieneVecinoConBarco(f, c)) {
    // throw new BatallaNavalException("El barco no puede tocar a otro barco");
    // }
    // }
    // }

    // Oceano
    public void posicionar(Barco barco, int fila, int columna, Orientacion orientacion)
            throws BatallaNavalException {
        // Paso 1: qué celdas ocuparía (si alguna cae afuera, error)
        List<Celda> celdasDelBarco = calcularCeldas(barco.getTamanio(), fila, columna, orientacion);

        // Paso 2: revisar cada una
        for (Celda celda : celdasDelBarco) {
            validarCelda(celda);
        }

        // Paso 3: si llegamos acá, todas están bien: ubicar el barco
        for (Celda celda : celdasDelBarco) {
            barco.agregarCelda(celda);
        }
    }

    /** Regla 1: arranca en la proa y avanza "tamanio" celdas. */
    private List<Celda> calcularCeldas(int tamanio, int fila, int columna, Orientacion orientacion)
            throws BatallaNavalException {
        List<Celda> resultado = new ArrayList<>();
        for (int i = 0; i < tamanio; i++) {
            Celda celda;
            if (orientacion == Orientacion.HORIZONTAL) {
                celda = getCelda(fila, columna + i); // hacia la derecha
            } else {
                celda = getCelda(fila + i, columna); // hacia arriba
            }
            if (celda == null) { // getCelda devuelve null si está fuera del océano
                throw new BatallaNavalException("El barco queda fuera del océano");
            }
            resultado.add(celda);
        }
        return resultado;
    }

    private void validarCelda(Celda celda) throws BatallaNavalException {
        if (celda.tieneBarco()) {
            throw new BatallaNavalException("El barco se superpone con otro barco");
        }
        if (tieneVecinoConBarco(celda)) {
            throw new BatallaNavalException("El barco no puede tocar a otro barco");
        }
    }

    /** Mira el cuadrado de 3x3 alrededor de la celda. */
    private boolean tieneVecinoConBarco(Celda celda) {
        for (int f = celda.getFila() - 1; f <= celda.getFila() + 1; f++) {
            for (int c = celda.getColumna() - 1; c <= celda.getColumna() + 1; c++) {
                Celda vecina = getCelda(f, c);
                if (vecina != null && vecina.tieneBarco()) {
                    return true;
                }
            }
        }
        return false;
    }

    // /** Las 8 celdas de alrededor, diagonales incluidas. */
    // private boolean tieneVecinoConBarco(int fila, int columna) {
    //     for (int f = fila - 1; f <= fila + 1; f++) {
    //         for (int c = columna - 1; c <= columna + 1; c++) {
    //             Celda vecina = getCelda(f, c); // getCelda devuelve null si está fuera
    //             if (vecina != null && vecina.tieneBarco()) {
    //                 return true;
    //             }
    //         }
    //     }
    //     return false;
    // }

    public void validarDensidad(Flota flota) throws BatallaNavalException {
        double densidad = (double) flota.getTamanioTotal() / getCantidadCeldas();
        if (densidad >= 0.25) {
            throw new BatallaNavalException(
                    "La flota no entra en el océano: los barcos deben ocupar menos del 25% de las celdas");
        }
    }

    /** Letra p. 9: cada dimensión del océano entre 6 y 12. */
    public void validarTamanio() throws BatallaNavalException {
        if (filas < 6 || filas > 12 || columnas < 6 || columnas > 12) {
            throw new BatallaNavalException(
                    "Las celdas horizontales y verticales deben estar entre 6 y 12");
        }
    }
}
