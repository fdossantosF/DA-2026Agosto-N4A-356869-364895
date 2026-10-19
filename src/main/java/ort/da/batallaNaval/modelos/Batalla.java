package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class Batalla {

    private String lugar;
    private Estado estado = Estado.getEnPreparacion();
    private JugadorHumano humano;
    private JugadorMaquina maquina;
    private Flota flota = new Flota();
    private List<Ronda> rondas = new ArrayList<>();

    // crearBatalla("Coral", 8, 8, 0, flota(0, 1, 0, 1, 0));
    public Batalla(String lugar, int filas, int columnas, Tactica tactica) throws BatallaNavalException {
        this.lugar = lugar;
        this.humano = new JugadorHumano(filas, columnas);
        this.maquina = new JugadorMaquina(filas, columnas, tactica);
    }

    /** Número de ronda que se muestra: empieza en 1 (CU03, p. 10). */
    public int getNumeroDeRonda() {
        return rondas.size() + 1;
    }

    public String getLugar() {
        return lugar;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public JugadorHumano getHumano() {
        return humano;
    }

    public JugadorMaquina getMaquina() {
        return maquina;
    }

    public Flota getFlota() {
        return flota;
    }

    public List<Ronda> getRondas() {
        return rondas;
    }

    public void validar() throws BatallaNavalException {
        if (lugar == null || lugar.isEmpty()) {
            throw new BatallaNavalException("El lugar de la batalla no puede estar vacío");
        }
        humano.validarOceano(flota); // tamaño 6 a 12 y densidad < 25%
        flota.validarCantBarcos(); // todos en 0
    }

    /**
     * Una ronda completa (CU03, p. 10): dispara el humano y, si la flota enemiga
     * no quedó hundida, responde la máquina. Para el usuario es una sola operación.
     *
     * TODO: validar que la batalla esté EN_COMBATE antes de dejar disparar.
     */
    public Ronda jugarRonda(int fila, int columna) throws BatallaNavalException {
        Disparo disparoHumano = humano.disparar(maquina, fila, columna);
        Ronda ronda = new Ronda(rondas.size() + 1, disparoHumano);
        rondas.add(ronda);
        if (maquina.estaDerrotado()) {
            estado = Estado.getGanada();
            return ronda; // la máquina no llega a disparar: disparoMaquina queda null
        }
        // ronda.registrarDisparoMaquina(maquina.dispararSegunTactica(humano));
        if (humano.estaDerrotado()) {
            estado = Estado.getPerdida();
        }
        return ronda;
    }

    public void agregarBarcos(TipoDeBarco tipo, int cantidad) throws BatallaNavalException {
        if (cantidad < 0 || cantidad > 6) {
            throw new BatallaNavalException(
                    "La cantidad de " + tipo.getNombre() + " debe estar entre 0 y 6");
        }
        for (int i = 0; i < cantidad; i++) {
            flota.agregarBarco(new Barco(tipo));
        }
    }

}
