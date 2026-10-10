package ort.da.batallaNaval.modelos;
import ort.da.batallaNaval.enums.Orientacion;
import ort.da.batallaNaval.enums.ResultadoDisparo;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

import java.util.ArrayList;
import java.util.List;

/**
 * Guarda las batallas y los datos precargados (tipos de barco y tácticas, p. 4-5).
 *
 * Experto: es la única clase que conoce TODAS las batallas, así que es la única que
 * puede responder "¿ya hay una batalla en este lugar?" (CU02, flujo alternativo 3, p. 9).
 *
 * Más adelante, cuando vean Fachada, la Fachada va a delegar en esta clase.
 * Esta clase no se reemplaza: sigue siendo la experta en la colección de batallas.
 */
public class SistemaBatallas {

    private List<Batalla> batallas = new ArrayList<>();
    private List<TipoDeBarco> tiposDeBarco = new ArrayList<>();
    private List<Tactica> tacticas = new ArrayList<>();

    public Tactica buscarTactica(String nombre) throws BatallaNavalException {
        for (Tactica t : tacticas) {
            if (t.getNombre().equals(nombre)) {
                return t;
            }
        }
        throw new BatallaNavalException("No se encontró la táctica: " + nombre);

    }
//cambio
    /**
     * CU02, pasos 3 y 4 (p. 8). Si alguna validación falla se lanza la excepción y la
     * batalla NO se agrega a la lista: la letra pide que en el primer paso, si no se
     * superan las validaciones, "la información se pierde" (p. 7).
     *
     * cantidades.get(i) es la cantidad del tipo tiposDeBarco.get(i): la vista muestra
     * los tipos en el mismo orden en que los devuelve getTiposDeBarco().
     */
    // public Batalla crearBatalla(String lugar, int filas, int columnas, int indiceTactica,
    //         List<Integer> cantidades) throws BatallaNavalException {
    //     if (lugar == null || lugar.isBlank()) {
    //         lugar = generarLugarAleatorio();
    //     }
    //     validarLugarLibre(lugar);
    //     Batalla batalla = new Batalla(lugar, filas, columnas, tacticas.get(indiceTactica));
    //     for (int i = 0; i < tiposDeBarco.size(); i++) {
    //         batalla.agregarBarcos(tiposDeBarco.get(i), cantidades.get(i));
    //     }
    //     batalla.validarFlota();
    //     batallas.add(batalla);
    //     return batalla;
    // }

    /**
     * TODO (defensa): recorrer 'batallas' con un for y, si alguna batalla.seLibraEn(lugar),
     * lanzar BatallaNavalException con el mensaje EXACTO de la letra (p. 9):
     * "No se puede librar más de una batalla en el mismo lugar, cambie de nombre"
     *
     * Pregunta típica de defensa: ¿por qué el for pregunta batalla.seLibraEn(lugar)
     * en vez de comparar batalla.getLugar().equals(lugar) acá mismo?
     */
    private void validarLugarLibre(String lugar) throws BatallaNavalException {
        // TODO
    }

    /**
     * CU02, flujo alternativo 3 (p. 9): "un texto aleatorio de 6 caracteres alfabéticos
     * en mayúsculas".
     *
     * TODO (defensa): implementar con un for de 6 vueltas.
     *  - java.util.Random tiene nextInt(26), que da un número de 0 a 25.
     *  - (char) ('A' + numero) convierte ese número en una letra de la A a la Z.
     *  - Ir concatenando las letras en un String y devolverlo.
     */
    private String generarLugarAleatorio() {
        return "XXXXXX"; // TODO: reemplazar
    }

    public void agregarTipoDeBarco(TipoDeBarco tipo) {
        tiposDeBarco.add(tipo);
    }

    public void agregarTactica(Tactica tactica) {
        tacticas.add(tactica);
    }

    public void agregarBatalla(Batalla batalla) {
        batallas.add(batalla);
    }

    public List<Batalla> getBatallas() {
        return batallas;
    }

    public List<TipoDeBarco> getTiposDeBarco() {
        return tiposDeBarco;
    }

    public List<Tactica> getTacticas() {
        return tacticas;
    }
}
