package ort.da.batallaNaval.modelos;

import ort.da.batallaNaval.excepciones.BatallaNavalException;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import lombok.Getter;

/**
 * Guarda las batallas y los datos precargados (tipos de barco y tácticas, p.
 * 4-5).
 *
 * Experto: es la única clase que conoce TODAS las batallas, así que es la única
 * que
 * puede responder "¿ya hay una batalla en este lugar?" (CU02, flujo alternativo
 * 3, p. 9).
 *
 * Más adelante, cuando vean Fachada, la Fachada va a delegar en esta clase.
 * Esta clase no se reemplaza: sigue siendo la experta en la colección de
 * batallas.
 */
public class SistemaBatallas {

    @Getter
    private List<Batalla> batallas = new ArrayList<>();
    @Getter
    private List<TipoDeBarco> tiposDeBarco = new ArrayList<>();
    @Getter
    private List<TipoTactica> tipoTacticas = new ArrayList<>();
    @Getter
    private List<TipoOrientacion> orientaciones = new ArrayList<>();

    /**
     * CU02, pasos 3 y 4 (p. 8). Si alguna validación falla se lanza la excepción y
     * la
     * batalla NO se agrega a la lista: la letra pide que en el primer paso, si no
     * se
     * superan las validaciones, "la información se pierde" (p. 7).
     *
     * cantidades.get(i) es la cantidad del tipo tiposDeBarco.get(i): la vista
     * muestra
     * los tipos en el mismo orden en que los devuelve getTiposDeBarco().
     */

    /**
     * TODO (defensa): recorrer 'batallas' con un for y, si alguna
     * batalla.seLibraEn(lugar),
     * lanzar BatallaNavalException con el mensaje EXACTO de la letra (p. 9):
     * "No se puede librar más de una batalla en el mismo lugar, cambie de nombre"
     *
     * Pregunta típica de defensa: ¿por qué el for pregunta batalla.seLibraEn(lugar)
     * en vez de comparar batalla.getLugar().equals(lugar) acá mismo?
     */
    private void validarLugarLibre(String lugar) throws BatallaNavalException {
        for (Batalla batalla : batallas) {
            if (batalla.getLugar().equals(lugar)) {
                throw new BatallaNavalException(
                        "No se puede librar más de una batalla en el mismo lugar, cambie de nombre");
            }
        }
    }

    /*
     * texto aleatorio de 6 caracteres alfabéticos en mayúsculas".
     * - java.util.Random tiene nextInt(26), que da un número de 0 a 25.
     * - (char) ('A' + numero) convierte ese número en una letra de la A a la Z.
     * - Ir concatenando las letras en un String y devolverlo.
     */
    private String generarLugarAleatorio() {
        Random r = new Random();
        String lugar = "";
        for (int i = 0; i < 6; i++) {
            char letra = (char) ('A' + r.nextInt(26)); // 0..25 -> 'A'..'Z'
            lugar = lugar + letra;
        }
        return lugar;
    }

    public void agregarTipoDeBarco(TipoDeBarco tipo) {
        tiposDeBarco.add(tipo);
    }

    public void agregarTipoTactica(TipoTactica tipoTactica) {
        tipoTacticas.add(tipoTactica);
    }

    public void agregarBatalla(Batalla batalla) throws BatallaNavalException {
        batalla.validar();
        batallas.add(batalla);
    }

    /**
     * cantidades.get(i) es la cantidad del tipo tiposDeBarco.get(i): la vista
     * muestra
     * los tipos en el mismo orden en que los devuelve getTiposDeBarco().
     */
    public Batalla crearBatalla(String lugar, Integer filas, Integer columnas, TipoTactica tt,
            List<Integer> cantidades) throws BatallaNavalException {
        if (filas == null || columnas == null) {
            throw new BatallaNavalException("Debe indicar el tamaño del océano");
        }

        if (lugar == null || lugar.trim().isEmpty()) {
            lugar = generarLugarAleatorio();
        }
        validarLugarLibre(lugar);
        if (cantidades.size() != tiposDeBarco.size() || cantidades.contains(null)) {
            throw new BatallaNavalException("Debe indicar una cantidad para cada tipo de barco");
        }

        Batalla batalla = new Batalla(lugar, filas, columnas, tt);
        for (int i = 0; i < tiposDeBarco.size(); i++) {
            batalla.agregarBarcos(tiposDeBarco.get(i), cantidades.get(i));
        }
        agregarBatalla(batalla); // llama a batalla.validar() y recién ahí la agrega
        return batalla;
    }

    public Batalla buscarBatalla(String lugar) throws BatallaNavalException {
        for (Batalla b : batallas) {
            if (b.getLugar().equals(lugar)) {
                return b;
            }
        }
        throw new BatallaNavalException("La batalla no existe");
    }

    public void agregarOrientacion(TipoOrientacion tipo) {
        orientaciones.add(tipo);
    }

    public int getTotalGanadas() {
        int ganadas = 0;
        for (Batalla batalla : batallas) {
            if (batalla.esGanada()) {
                ganadas++;
            }
        }
        return ganadas;
    }

    public int getTotalPerdidas() {
        int perdidas = 0;
        for (Batalla batalla : batallas) {
            if (batalla.esPerdida()) {
                perdidas++;
            }
        }
        return perdidas;
    }

    public int getPorcentajeExito() {
        if (batallas.isEmpty()) {
            return 0;
        }

        return (getTotalGanadas() * 100) / batallas.size();
    }
}
