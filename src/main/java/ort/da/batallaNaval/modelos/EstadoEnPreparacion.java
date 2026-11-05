package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class EstadoEnPreparacion extends EstadoBatalla {

    public EstadoEnPreparacion(Batalla batalla) {
        super(batalla);
        // TODO Auto-generated constructor stub
    }

    @Override
    public void iniciarCombate() throws BatallaNavalException {
        getBatalla().validarFlotaPosicionada();
        getBatalla().cambiarEstado(TipoEstado.EN_COMBATE);
    }

    @Override
    public void jugarRonda(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya terminó.");
    }
}
