package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class EstadoGanada extends EstadoBatalla {

    public EstadoGanada(Batalla batalla) {
       super(batalla, "Ganada");

    }

    @Override
    public void iniciarCombate() throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya comenzó.");
    }

    @Override
    public void jugarRonda(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException("La batalla aún no comenzó.");

    }

    @Override
    public boolean esGanada() {
        return true;
    }

}
