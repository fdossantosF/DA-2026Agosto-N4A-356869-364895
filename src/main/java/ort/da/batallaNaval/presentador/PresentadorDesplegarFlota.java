package ort.da.batallaNaval.presentador;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import ort.da.batallaNaval.dtos.BarcosElegidosDto;
import ort.da.batallaNaval.dtos.BatallaDto;
import ort.da.batallaNaval.dtos.tipoDeBarcoDto;
import ort.da.batallaNaval.excepciones.BatallaNavalException;
import ort.da.batallaNaval.modelos.Barco;
import ort.da.batallaNaval.modelos.Batalla;
import ort.da.batallaNaval.modelos.Fachada;
import ort.da.batallaNaval.modelos.TipoOrientacion;
import ort.da.batallaNaval.observador.Observable;
import ort.da.batallaNaval.observador.Observador;

@RestController
@RequestMapping("/desplegarFlota")
@Scope("session")
public class PresentadorDesplegarFlota implements Observador {
    private Fachada f;
    private Batalla batalla;
    private List<Barco> barcos;
    private List<TipoOrientacion> orientaciones;
    private ConexionNavegador conexionNavegador;

    public PresentadorDesplegarFlota(Fachada fachada, ConexionNavegador conexion) {
        this.f = fachada;
        this.conexionNavegador = conexion;
    }

    @GetMapping(value = "/registrarSSE", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter registrarSSE() {
        conexionNavegador.conectarSSE();
        return conexionNavegador.getConexionSSE();
    }

    @PostMapping("/vistaConectada")
    public Commands vistaConectada(@SessionAttribute(name = "batalla", required = false) BatallaDto batallaDto)
            throws BatallaNavalException {
        if (batallaDto != null) {
            batalla = f.buscarBatalla(batallaDto.getLugar());

        }
        batalla.agregarObservador(this);
        return Commands.create(lugarCombate(), flotaHumano(), oceanoHumano(), oceanoMaquina(), orientaciones());
    }

    @PostMapping("/posicionar")
    public Commands posicionar(@RequestParam int posBarco, @RequestParam int fila,
            @RequestParam int columna, @RequestParam int posOrientacion) throws BatallaNavalException {
        Barco barco = barcos.get(posBarco);
        TipoOrientacion to = orientaciones.get(posOrientacion);
        batalla.posicionarBarco(barco, fila, columna, to);
        return Commands.create(oceanoHumano());
    }

    @PostMapping("/volver")
    public Commands volver() {
        return Commands.create(irASalaOperaciones());
    }

    // @PostMapping("/seleccionarOrientacion")
    // public Commands seleccionarOrientacion(@RequestParam int posOrientacion) {
    // //orientacion = f.getOrientaciones().get(posOrientacion);
    // return Commands.create(leyenda());
    // }

    @PostMapping("/aguasEnemigas")
    public Commands aguasEnemigas() throws BatallaNavalException {
        throw new BatallaNavalException("No puede ubicar barcos en aguas enemigas");
    }

    @PostMapping("/librarBatalla")
    public Commands librarBatalla() throws BatallaNavalException {
        batalla.iniciarCombate();
        return Commands.create(irALibrarBatalla());
    }

    @PostMapping("/vistaDesconectada")
    public void vistaDesconectada() {
        f.quitarObservador(this);
    }

    private Command lugarCombate() {
        return new Command("tituloBusqueda", "Lugar de combate " + batalla.getLugar());
    }

    private Command flotaHumano() {
        barcos = batalla.getFlotaHumanoOrdenada();
        return new Command("flotaHumano", BarcosElegidosDto.listaBarcosDtos(barcos));
    }

    private Command oceanoHumano() {
        return new Command("oceanoMaquina", batalla.getOceanoHumano());
    }

    private Command oceanoMaquina() {
        return new Command("oceanoMaquina", batalla.getOceanoMaquina());
    }

    private Command orientaciones() {
        orientaciones = f.getOrientaciones();
        return new Command("orientaciones", orientaciones);
    }

    private Command irALibrarBatalla() {
        return new Command("librarBatalla", "librarBatalla.html");

    }

    private Command irASalaOperaciones() {
        return new Command("salaOperaciones", "index.html");
    }

    @Override
    public void actualizar(Observable origen, Object evento) {
        if (evento.equals(Batalla.Eventos.BARCO_POSICIONADO)) {
            conexionNavegador.enviarJSON(Commands.create(oceanoHumano(), flotaHumano()));
        }
        if (evento.equals(Batalla.Eventos.CAMBIO_ESTADO)) {
        conexionNavegador.enviarJSON(Commands.create(irALibrarBatalla()));
    }
    }

    // private Command leyenda() {
    // List<Barco> disponibles = batalla.getFlotaHumanoOrdenada();
    // if (disponibles.isEmpty()) {
    // return new Command("leyenda", "Batalla preparada");
    // }
    // //return new Command("leyenda", "Posicione su " + batalla.getTipoBarco() + "
    // en forma " /*orientacion.getTipo().toLowerCase()*/);
    // }

}
