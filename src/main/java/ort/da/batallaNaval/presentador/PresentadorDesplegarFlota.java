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
import ort.da.batallaNaval.dtos.InicializarDto;
import ort.da.batallaNaval.dtos.ValorDto;
import ort.da.batallaNaval.excepciones.BatallaNavalException;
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
    private List<TipoOrientacion> orientaciones;
    private TipoOrientacion orientacion;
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
        return Commands.create(inicializar(), lugarCombate(), flotaHumano(), barcosPropios(), orientaciones());
    }

    @PostMapping("/seleccionarOrientacion")
    public Commands seleccionarOrientacion(@RequestParam int posOrientacion) {
        orientacion = orientaciones.get(posOrientacion);
        return Commands.create(orientacionActual());
    }

    @PostMapping("/posicionar")
    public Commands posicionar(@RequestParam int coordenadaVertical, @RequestParam int coordenadaHorizontal)
            throws BatallaNavalException {
        batalla.posicionarBarco(coordenadaVertical, coordenadaHorizontal, orientacion);
        return Commands.create(barcosPropios(), flotaHumano());
    }

    @PostMapping("/volver")
    public Commands volver() {
        return Commands.create(irASalaOperaciones());
    }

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
        batalla.quitarObservador(this);
    }

    // COMMANDS
    private Command inicializar() {
        return new Command("inicializar", new InicializarDto(batalla.getAlto(), batalla.getAncho(),
                "/desplegarFlota/posicionar", "/desplegarFlota/aguasEnemigas"));
    }

    private Command lugarCombate() {
        return new Command("tituloBusqueda", batalla.getLugar());
    }

    private Command flotaHumano() {
        return new Command("flotaHumano", BarcosElegidosDto.listaBarcosDtos(batalla.getFlotaHumanoOrdenada()));
    }

    private Command barcosPropios() {
        return new Command("barcosPropios", ValorDto.barcos(batalla.getCeldasConBarcoHumano()));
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

    private Command orientacionActual() {
        return new Command("orientacionActual", orientacion);
    }

    @Override
    public void actualizar(Observable origen, Object evento) {
        if (evento.equals(Batalla.Eventos.BARCO_POSICIONADO)) {
            conexionNavegador.enviarJSON(Commands.create(barcosPropios(), flotaHumano()));
        }
        if (evento.equals(Batalla.Eventos.CAMBIO_ESTADO)) {
            conexionNavegador.enviarJSON(Commands.create(irALibrarBatalla()));
        }
    }


}
