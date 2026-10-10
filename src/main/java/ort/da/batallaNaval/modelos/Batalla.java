package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;
import ort.da.batallaNaval.enums.EstadoBatalla;
import ort.da.batallaNaval.excepciones.BatallaNavalException;


public class Batalla {

    private String lugar;
    private EstadoBatalla estado = EstadoBatalla.EN_PREPARACION;
    private Humano humano;
    private Maquina maquina;
    private List<Ronda> rondas = new ArrayList<>();

    public Batalla(String lugar, int filas, int columnas, Tactica tactica) {
        this.lugar = lugar;
        this.humano = new Humano(filas, columnas);
        this.maquina = new Maquina(filas, columnas, tactica);
    }

    /**
     * Una ronda completa (CU03, p. 10): dispara el humano y, si la flota enemiga
     * no quedó hundida, responde la máquina. Para el usuario es una sola operación.
     *
     * TODO: validar que la batalla esté EN_COMBATE antes de dejar disparar.
     */
    public Ronda jugarRonda(int fila, int columna) throws BatallaNavalException {
        Ronda ronda = new Ronda(rondas.size() + 1);
        ronda.agregarDisparo(humano.disparar(maquina, fila, columna));
        rondas.add(ronda);
        if (maquina.estaDerrotado()) {
            estado = EstadoBatalla.GANADA;
            return ronda;
        }
        //ronda.agregarDisparo(maquina.dispararSegunTactica(humano));
        if (humano.estaDerrotado()) {
            estado = EstadoBatalla.PERDIDA;
        }
        return ronda;
    }

    /** Número de ronda que se muestra: empieza en 1 (CU03, p. 10). */
    public int getNumeroDeRonda() {
        return rondas.size() + 1;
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

    public Humano getHumano() {
        return humano;
    }

    public Maquina getMaquina() {
        return maquina;
    }

    public List<Ronda> getRondas() {
        return rondas;
    }
}
