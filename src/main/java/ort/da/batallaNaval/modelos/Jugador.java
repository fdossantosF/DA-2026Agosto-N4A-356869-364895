package ort.da.batallaNaval.modelos;
import ort.da.batallaNaval.excepciones.BatallaNavalException;
import java.util.ArrayList;
import java.util.List;

public abstract class Jugador {
    private Oceano oceano;
    private Flota flota = new Flota();
    private List<Disparo> disparos = new ArrayList<>();

    public Jugador(int filas, int columnas) {
        this.oceano = new Oceano(filas, columnas);
    }

    /** Dispara a una celda del océano del oponente. */
    public Disparo disparar(Jugador oponente, int fila, int columna) throws BatallaNavalException {
        Celda celda = oponente.getOceano().getCelda(fila, columna);
        if (celda == null) {
            throw new BatallaNavalException("La celda está fuera del océano");
        }
        Disparo disparo = new Disparo(this, celda);
        disparos.add(disparo);
        return disparo;
    }

    /** Experto: un jugador pierde cuando su flota está hundida (p. 4). */
    public boolean estaDerrotado() {
        return flota.estaHundida();
    }

    public Oceano getOceano() {
        return oceano;
    }

    public Flota getFlota() {
        return flota;
    }

    public List<Disparo> getDisparos() {
        return disparos;
    }
}
