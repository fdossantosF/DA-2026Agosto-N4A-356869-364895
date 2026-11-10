package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class EstadoEnCombate extends EstadoBatalla {

    public EstadoEnCombate(Batalla batalla, String nombre) {
        super(batalla, nombre);

    }

    @Override
    public void iniciarCombate() throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya comenzó.");
    }

    @Override
    public void jugarRonda(int fila, int columna) throws BatallaNavalException {
       getBatalla().jugarRonda(fila, columna);
       if(getBatalla().esGanada()){
        getBatalla().cambiarEstado(TipoEstado.GANADA);
       }else{
        getBatalla().cambiarEstado(TipoEstado.PERDIDA);
       }
    }

}
