package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

/**
 * La flota de la batalla (Batalla 1 — 1 Flota). Modelo conceptual: compuesta
 * por 1..* Barcos.
 */
public class Flota {

    private List<Barco> barcos = new ArrayList<>();

    public void agregarBarco(Barco barco) {
        barcos.add(barco);
    }

    /**
     * La flota está hundida cuando todos sus barcos lo están (p. 4, "Fin de la
     * batalla").
     */
    public boolean estaHundida() {
        for (Barco barco : barcos) {
            if (!barco.isHundido()) {
                return false;
            }
        }
        return true;
    }

    /** "Integridad de la flota": partes sanas / tamaño total (CU01, p. 6). */
    public int getPartesSanas() {
        int sanas = 0;
        for (Barco barco : barcos) {
            sanas += barco.getPartesSanas();
        }
        return sanas;
    }

    public int getTamanioTotal() {
        int total = 0;
        for (Barco barco : barcos) {
            total += barco.getTamanio();
        }
        return total;
    }

    /** Barcos que todavía están en la lista de "disponibles" del CU02. */
    public List<Barco> getBarcosSinPosicionar() {
        List<Barco> resultado = new ArrayList<>();
        for (Barco barco : barcos) {
            if (!barco.estaPosicionado()) {
                resultado.add(barco);
            }
        }
        return resultado;
    }

    public List<Barco> getBarcos() {
        return barcos;
    }

    public void validarCantBarcos() throws BatallaNavalException {
        if (barcos.isEmpty()) {
            throw new BatallaNavalException("La flota debe tener al menos un barco");
        }
    }
//cambio
    public boolean flotaEstaPosicionada() {
        return getBarcosSinPosicionar().isEmpty();
    }
}