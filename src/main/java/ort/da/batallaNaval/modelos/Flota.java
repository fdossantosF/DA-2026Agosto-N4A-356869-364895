package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import lombok.Getter;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

/**
 * La flota de la batalla (Batalla 1 — 1 Flota). Modelo conceptual: compuesta
 * por 1..* Barcos.
 */
public class Flota {

    @Getter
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

    public void validarCantBarcos() throws BatallaNavalException {
        if (barcos.isEmpty()) {
            throw new BatallaNavalException("La flota debe tener al menos un barco");
        }
    }

    public boolean flotaEstaPosicionada() {
        return getBarcosSinPosicionar().isEmpty();
    }

    /*
     * compareTo: Collections.sort compara los barcos de a dos.
     * Si el número da negativo, this va antes; si da positivo, va después;
     * si da 0, quedan como estaban. Por ejemplo, con this = Portaaviones (5)
     * y otro = Destructor (2) da 2 - 5 = -3, negativo, así que el Portaaviones
     * va primero. Por eso la resta es otro - this: así queda de mayor a menor.
     * Si la ponen al revés, ordena de menor a mayor.
     */
    public List<Barco> getBarcosDisponiblesOrdenados() {
        List<Barco> resultado = new ArrayList<>();
        for (Barco barco : barcos) {
            if (!barco.estaPosicionado()) {
                resultado.add(barco);
            }
        }
        Collections.sort(resultado);
        return resultado;
    }

    public String getTipoBarco() throws BatallaNavalException{
        for(Barco b: this.getBarcosDisponiblesOrdenados()){
            return b.getNombreBarco();
        }
        throw new BatallaNavalException("Batalla preparada");
    }
}