package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class EstadoGanada extends EstadoBatalla {

    public EstadoGanada(Batalla batalla, String nombre) {
        super(batalla, nombre);

    }

    @Override
    public void iniciarCombate() throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya comenzó.");
    }

    @Override
    public void jugarRonda(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya terminó.");

    }

    @Override
    public boolean esGanada() {
        return true;
    }

}
