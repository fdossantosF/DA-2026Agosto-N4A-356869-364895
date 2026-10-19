package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class JugadorMaquina {
    private Oceano oceano;
    private Tactica tactica;

    public JugadorMaquina(int filas, int columnas, Tactica tactica) throws BatallaNavalException {
        this.oceano = new Oceano(filas, columnas);
        this.tactica = tactica;
    }

    /**
     * La máquina no sabe CÓMO elegir la celda: se lo delega a su táctica.
     * Este llamado es polimórfico: cada subclase de Tactica responde distinto.
     */
    // public Disparo dispararSegunTactica(JugadorHumano oponente) throws BatallaNavalException {
    //     Celda elegida = tactica.elegirCelda(oponente.getOceano());
    //     return new Disparo(elegida);
    // }

    /**
     * Un jugador pierde cuando todos sus barcos están hundidos (p. 4). Se le pregunta
     * a su propio océano, que conoce sus celdas.
     */
    public boolean estaDerrotado() {
        return oceano.todosLosBarcosHundidos();
    }

    public Oceano getOceano() {
        return oceano;
    }

    public Tactica getTactica() {
        return tactica;
    }
}
