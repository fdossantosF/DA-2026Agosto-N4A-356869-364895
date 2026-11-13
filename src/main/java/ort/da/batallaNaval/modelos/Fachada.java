package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;
import ort.da.batallaNaval.observador.Observable;
import ort.da.batallaNaval.observador.Observador;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class Fachada extends Observable implements Observador {
    private static Fachada instancia = null;
    private SistemaBatallas sb = new SistemaBatallas();

    // SINGLETON
    public static Fachada getInstancia() {
        if (instancia == null) {
            instancia = new Fachada();
        }
        return instancia;
    }

    public enum Eventos {
        CAMBIO_ESTADO, 
        RONDA_JUGADA //integridades
    }

    private Fachada() {
        sb = new SistemaBatallas();
    }

    public void agregarTipoDeBarco(TipoDeBarco tipo) {
        sb.agregarTipoDeBarco(tipo);
    }

    public void agregarTactica(TipoTactica tactica) {
        sb.agregarTipoTactica(tactica);
    }

    public void agregarBatalla(Batalla batalla) throws BatallaNavalException {
        sb.agregarBatalla(batalla);
        batalla.agregarObservador(this);
    }

    public List<Batalla> getBatallas() {
        return sb.getBatallas();
    }

    public List<TipoDeBarco> getTiposDeBarco() {
        return sb.getTiposDeBarco();
    }

    public List<TipoTactica> getTacticas() {
        return sb.getTipoTacticas();
    }

    public Batalla crearBatalla(String lugar, int filas, int columnas, TipoTactica tt,
            List<Integer> cantidades) throws BatallaNavalException {
        Batalla batalla = sb.crearBatalla(lugar, filas, columnas, tt, cantidades);
        batalla.agregarObservador(this);
        avisar(Eventos.CAMBIO_ESTADO);
        return batalla;
    }

    public Batalla buscarBatalla(String lugar) throws BatallaNavalException {
        return sb.buscarBatalla(lugar);
    }

    public List<TipoOrientacion> getOrientaciones() {
        return sb.getOrientaciones();
    }

    public void agregarOrientacion(TipoOrientacion tipo) {
        sb.agregarOrientacion(tipo);
    }

    public List<TipoTactica> getTipoTacticas() {
        return sb.getTipoTacticas();
    }

    public int getTotalGanadas() {
        return sb.getTotalGanadas();
    }

    public int getTotalPerdidas() {
        return sb.getTotalPerdidas();
    }

    public int getPorcentajeExito() {
        return sb.getPorcentajeExito();
    }

    @Override
    public void actualizar(Observable origen, Object evento) {
        if (evento.equals(Batalla.Eventos.CAMBIO_ESTADO)) {
            avisar(Fachada.Eventos.CAMBIO_ESTADO);
        }
        if(evento.equals(Batalla.Eventos.RONDA_JUGADA)){
            avisar(Fachada.Eventos.RONDA_JUGADA);
        }
    }

}
