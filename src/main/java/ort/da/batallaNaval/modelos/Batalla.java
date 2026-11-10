package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import ort.da.batallaNaval.excepciones.BatallaNavalException;
import ort.da.batallaNaval.modelos.FabricaEstadosBatalla;

public class Batalla {

    @Getter
    private String lugar;
    @Getter
    private JugadorHumano humano;
    @Getter
    private JugadorMaquina maquina;
    @Getter
    private List<Ronda> rondas = new ArrayList<>();
    private EstadoBatalla estado;

    // crearBatalla("Coral", 8, 8, 0, flota(0, 1, 0, 1, 0));
    public Batalla(String lugar, int filas, int columnas, TipoTactica tipoTactica) throws BatallaNavalException {
        this.lugar = lugar;
        this.humano = new JugadorHumano(filas, columnas);
        this.maquina = new JugadorMaquina(filas, columnas, tipoTactica);
        this.estado = new EstadoEnPreparacion(this);
    }

    public void setEstado(EstadoBatalla estado) {
        this.estado = estado;
    }

    public String getEstado(){
        return this.estado.getNombre();
    }
    public void validar() throws BatallaNavalException {
        if (lugar == null || lugar.isEmpty()) {
            throw new BatallaNavalException("El lugar de la batalla no puede estar vacío");
        }
        humano.validarFlota(); // tamaño 6 a 12 y densidad < 25%
    }

    // STATE
    public void cambiarEstado(TipoEstado tipo) throws BatallaNavalException {
        this.estado = FabricaEstadosBatalla.crearEstado(tipo, this);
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
        // if (maquina.estaDerrotado()) {
        // estado = EstadoBatalla.getGanada();
        // return ronda; // la máquina no llega a disparar: disparoMaquina queda null
        // }
        // ronda.registrarDisparoMaquina(maquina.dispararSegunTactica(humano));
        // if (humano.estaDerrotado()) {
        // estado = EstadoBatalla.getPerdida();
        // }
        return ronda;
    }

    public void validarFlotaPosicionada() throws BatallaNavalException {
        this.humano.validarFlota();
    }

    public void agregarBarcos(TipoDeBarco tipo, int cantidad) throws BatallaNavalException {
        if (cantidad < 0 || cantidad > 6) {
            throw new BatallaNavalException(
                    "La cantidad de " + tipo.getNombre() + " debe estar entre 0 y 6");
        }
        this.humano.agregarBarcos(tipo, cantidad);
        this.maquina.agregarBarcos(tipo, cantidad);
    }

    public Flota getFlotaHumano() {
        return this.humano.getFlota();
    }

    public Oceano getOceanoHumano() {
        return this.humano.getOceano();
    }

    public Oceano getOceanoMaquina() {
        return this.maquina.getOceano();
    }

    public List<Barco> getFlotaHumanoOrdenada() {
        return this.humano.getFlotaOrdenada();
    }

    public void posicionarBarco(Barco barco, int fila, int columna, TipoOrientacion to) throws BatallaNavalException {
        this.humano.posicionarBarco(barco, fila, columna, to);
    }

    public void posicionarFlotaMaquina() throws BatallaNavalException {
        this.maquina.posicionarFlota();
    }

    public void iniciarCombate() throws BatallaNavalException {
        this.estado.iniciarCombate();
    }

    public String getTipoBarco() throws BatallaNavalException {
        return this.humano.getTipoBarco();
    }

    public List<Celda> getCeldasConBarcoHumano() {
        return humano.getCeldasConBarco();
    }

    public boolean esGanada() {
        return estado.esGanada();
    }

    public boolean esPerdida() {
        return estado.esPerdida();
    }

    public int getPartesSanasPropias() {
        return humano.getPartesSanas();
    }

    public int getTamanioFlotaPropia() {
        return humano.getTamanioFlota();
    }

    public int getPartesSanasEnemigas() {
        return maquina.getPartesSanas();
    }

    public int getTamanioFlotaEnemiga() {
        return humano.getTamanioFlota();
    }

    public int getAncho() {
        return humano.getAncho();
    }

    public int getAlto() {
        return humano.getAlto();
    }

    public boolean estaEnPreparacion() {
        return estado.estaEnPreparacion();
    }

    public int getNumeroRonda() {
        return this.rondas.size() + 1;
    }
}
