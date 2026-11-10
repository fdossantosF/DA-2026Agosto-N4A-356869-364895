package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class EstadoEnPreparacion extends EstadoBatalla {

     public EstadoEnPreparacion(Batalla batalla, String nombre) {
        super(batalla, nombre);

    }
    
    @Override
    public void iniciarCombate() throws BatallaNavalException {
        getBatalla().validarFlotaPosicionada();
        getBatalla().posicionarFlotaMaquina();
        getBatalla().cambiarEstado(TipoEstado.EN_COMBATE);
    }

    @Override
    public void jugarRonda(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya terminó.");
    }

    @Override
    public boolean estaEnPreparacion() {
        return true;
    }
}
