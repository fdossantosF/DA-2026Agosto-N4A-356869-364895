package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class EstadoEnPreparacion extends EstadoBatalla {

    public EstadoEnPreparacion(Batalla batalla) {
        super(batalla, "En preparación");

    }

    @Override
    public void iniciarCombate() throws BatallaNavalException {
        getBatalla().validarFlotaPosicionada();
        getBatalla().posicionarFlotaMaquina();
        getBatalla().cambiarEstado(new EstadoEnCombate(getBatalla()));
    }

    @Override
    public void jugarRonda(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException("La batalla aún no empezó.");
    }

    @Override
    public boolean estaEnPreparacion() {
        return true;
    }
}
