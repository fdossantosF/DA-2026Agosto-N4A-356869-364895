package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;
import ort.da.batallaNaval.excepciones.BatallaNavalException;
import ort.da.batallaNaval.modelos.FabricaEstadosBatalla;




public class Batalla {

    private String lugar;
    private JugadorHumano humano;
    private JugadorMaquina maquina;
    private List<Ronda> rondas = new ArrayList<>();
    private EstadoBatalla estado;


    // crearBatalla("Coral", 8, 8, 0, flota(0, 1, 0, 1, 0));
    public Batalla(String lugar, int filas, int columnas, TipoTactica tipoTactica) throws BatallaNavalException {
        this.lugar = lugar;
        this.humano = new JugadorHumano(filas, columnas);
        this.maquina = new JugadorMaquina(filas, columnas, tipoTactica);
        this.estado = new EstadoEnPreparacion(this);
    }


    public String getLugar() {
        return lugar;
    }

    public EstadoBatalla getEstado() {
        return estado;
    }

    public void setEstado(EstadoBatalla estado) {
        this.estado = estado;
    }

    public JugadorHumano getHumano() {
        return humano;
    }

    public JugadorMaquina getMaquina() {
        return maquina;
    }

    public List<Ronda> getRondas() {
        return rondas;
    }

    public void validar() throws BatallaNavalException {
        if (lugar == null || lugar.isEmpty()) {
            throw new BatallaNavalException("El lugar de la batalla no puede estar vacío");
        }
        humano.validarOceano(); // tamaño 6 a 12 y densidad < 25%
    }

    //STATE
    public void cambiarEstado(TipoEstado tipo) throws BatallaNavalException{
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
        //     estado = EstadoBatalla.getGanada();
        //     return ronda; // la máquina no llega a disparar: disparoMaquina queda null
        // }
        // ronda.registrarDisparoMaquina(maquina.dispararSegunTactica(humano));
        // if (humano.estaDerrotado()) {
        //     estado = EstadoBatalla.getPerdida();
        // }
        return ronda;
    }

    public void validarFlotaPosicionada() throws BatallaNavalException{
        this.maquina.validarFlota();
        this.humano.validarFlota();
    }

    public void agregarBarcos(TipoDeBarco tipo, int cantidad) throws BatallaNavalException {
        if (cantidad < 0 || cantidad > 6) {
            throw new BatallaNavalException(
                    "La cantidad de " + tipo.getNombre() + " debe estar entre 0 y 6");
        }
    }


    public boolean esGanada() {
        return !this.humano.estaDerrotado();
    }

}
