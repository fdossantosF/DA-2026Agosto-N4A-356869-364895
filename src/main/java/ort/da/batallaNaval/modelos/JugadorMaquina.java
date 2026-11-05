package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class JugadorMaquina {
    private Oceano oceano;
    private Tactica tactica;
    private Flota flota = new Flota();

    public JugadorMaquina(int filas, int columnas, TipoTactica tipoTactica) throws BatallaNavalException {
        this.oceano = new Oceano(filas, columnas);
        this.tactica = FabricaTacticas.crearTactica(tipoTactica);
    }

    /**
     * La máquina no sabe CÓMO elegir la celda: se lo delega a su táctica.
     * Este llamado es polimórfico: cada subclase de Tactica responde distinto.
     */
    public Disparo dispararSegunTactica(JugadorHumano oponente) throws BatallaNavalException {
        Celda elegida = tactica.elegirCelda(oponente.getOceano());
        if (elegida == null) {
            throw new BatallaNavalException("No quedan celdas para disparar");
        }
        return new Disparo(elegida);
    }

    public boolean estaDerrotado() {
        return oceano.todosLosBarcosHundidos();
    }

    public Oceano getOceano() {
        return oceano;
    }

    public Tactica getTactica() {
        return tactica;
    }

    public void validarFlota() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'validarFlota'");
    }
}
