package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class Oceano {
    @Getter
    private int filas;
    @Getter
    private int columnas;
    @Getter
    private Celda[][] celdas;

    public Oceano(int filas, int columnas) throws BatallaNavalException {
        if (filas < 6 || filas > 12 || columnas < 6 || columnas > 12) {
            throw new BatallaNavalException(
                    "Las celdas horizontales y verticales deben estar entre 6 y 12");
        }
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

    public Celda getCeldaSiExiste(int fila, int columna) {
        if (!estaDentro(fila, columna)) {
            return null;
        }
        return celdas[fila][columna];
    }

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

    /* Celdas a las que todavía se puede disparar -> tacticas */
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

    public void posicionar(Barco barco, int fila, int columna, TipoOrientacion orientacion)
            throws BatallaNavalException {
        // que celdas ocuparia (si alguna cae afuera, error)
        List<Celda> celdasDelBarco = calcularCeldas(barco.getTamanio(), fila, columna, orientacion);

        // revisar cada una
        for (Celda celda : celdasDelBarco) {
            validarCelda(celda);
        }

        // si todas están bien: ubicar el barco
        for (Celda celda : celdasDelBarco) {
            barco.agregarCelda(celda);
        }
    }

    /* arranca en la proa */
    private List<Celda> calcularCeldas(int tamanio, int fila, int columna, TipoOrientacion orientacion)
            throws BatallaNavalException {
        List<Celda> resultado = new ArrayList<>();
        for (int i = 0; i < tamanio; i++) {
            Celda celda;
            if (orientacion == orientacion.HORIZONTAL) {
                celda = getCeldaSiExiste(fila, columna + i); // hacia la derecha
            } else {
                celda = getCeldaSiExiste(fila + i, columna); // hacia arriba
            }
            if (celda == null) { // si esta fuera del oceano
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

    private boolean tieneVecinoConBarco(Celda celda) {
        for (int f = celda.getFila() - 1; f <= celda.getFila() + 1; f++) {
            for (int c = celda.getColumna() - 1; c <= celda.getColumna() + 1; c++) {
                Celda vecina = getCeldaSiExiste(f, c);
                if (vecina != null && vecina.tieneBarco()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void validarDensidad(Flota flota) throws BatallaNavalException {
        double densidad = (double) flota.getTamanioTotal() / getCantidadCeldas();
        if (densidad >= 0.25) {
            throw new BatallaNavalException(
                    "La flota no entra en el océano: los barcos deben ocupar menos del 25% de las celdas");
        }
    }

    // para mostrar siempre los barcos ubicados en la vista
    public List<Celda> getCeldasConBarco() {
        List<Celda> resultado = new ArrayList<>();
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (celdas[f][c].tieneBarco()) {
                    resultado.add(celdas[f][c]);
                }
            }
        }
        return resultado;
    }

    public List<Celda> getCeldasConBarcoSinDescubrir() {
        List<Celda> resultado = new ArrayList<>();
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (celdas[f][c].tieneBarco() && !celdas[f][c].fueDisparada()) {
                    resultado.add(celdas[f][c]);
                }
            }
        }
        return resultado;
    }

    public List<Celda> getCeldasDisparadas() {
        List<Celda> resultado = new ArrayList<>();
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (celdas[f][c].fueDisparada()) {
                    resultado.add(celdas[f][c]);
                }
            }
        }
        return resultado;
    }
}
