package ort.da.batallaNaval.modelos;

public class FabricaEstadosBatalla {
    public static EstadoBatalla crearEstado(TipoEstado tipo, Batalla batalla) {
        switch (tipo.getNombre()){
            case "En preparación":
                return new EstadoEnPreparacion(batalla);
            case "En combate":
                return new EstadoEnCombate(batalla);
            case "Ganada":
                return new EstadoGanada(batalla);
            case "Perdida":
                return new EstadoPerdida(batalla);
            default:
                return new EstadoEnPreparacion(batalla);
        }

    }
}
