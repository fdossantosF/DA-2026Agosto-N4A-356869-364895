package ort.da.batallaNaval.modelos;

public class Maquina extends Jugador {

    private Tactica tactica;

    public Maquina(int filas, int columnas, Tactica tactica) {
        super(filas, columnas);
        this.tactica = tactica;
    }

    /**
     * La máquina no sabe CÓMO elegir la celda: se lo delega a su táctica.
     * Este llamado es polimórfico: cada subclase de Tactica responde distinto.
     */
    // public Disparo dispararSegunTactica(Jugador oponente) throws BatallaNavalException {
    //     Celda elegida = tactica.elegirCelda(oponente.getOceano());
    //     return disparar(oponente, elegida.getFila(), elegida.getColumna());
    // }

    public Tactica getTactica() {
        return tactica;
    }
}
