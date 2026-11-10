package ort.da.batallaNaval.modelos;

public class FabricaEstadosBatalla {
    public static EstadoBatalla crearEstado(TipoEstado tipo, Batalla batalla) {
        switch (tipo.getNombre()){
            case "En preparación":
                return new EstadoEnPreparacion(batalla, tipo.getNombre());
            case "En combate":
                return new EstadoEnCombate(batalla, tipo.getNombre());
            case "Ganada":
                return new EstadoGanada(batalla, tipo.getNombre());
            case "Perdida":
                return new EstadoPerdida(batalla, tipo.getNombre());
            default:
                return new EstadoEnPreparacion(batalla, tipo.getNombre());
        }

    }
}
