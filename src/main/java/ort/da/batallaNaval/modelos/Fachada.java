package ort.da.batallaNaval.modelos;

import java.util.ArrayList;
import java.util.List;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class Fachada {
    private static Fachada instancia = null;
    private SistemaBatallas sb = new SistemaBatallas();

    // SINGLETON
    public static Fachada getInstancia() {
        if (instancia == null) {
            instancia = new Fachada();
        }
        return instancia;
    }

    // el constructor tiene que ser privado para que no se pueda instanciar desde
    // afuera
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
        return sb.crearBatalla(lugar, filas, columnas, tt, cantidades);
    }

    public Batalla buscarBatalla(String lugar) throws BatallaNavalException{
        return sb.buscarBatalla(lugar);
    }

    public List<TipoOrientacion> getOrientaciones(){    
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

    
}
