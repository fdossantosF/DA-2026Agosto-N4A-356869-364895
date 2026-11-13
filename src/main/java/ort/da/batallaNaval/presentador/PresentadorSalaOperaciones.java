package ort.da.batallaNaval.presentador;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import jakarta.servlet.http.HttpSession;
import ort.da.batallaNaval.dtos.BatallaDto;
import ort.da.batallaNaval.dtos.BatallaSalaDto;
import ort.da.batallaNaval.excepciones.BatallaNavalException;
import ort.da.batallaNaval.modelos.Batalla;
import ort.da.batallaNaval.modelos.Fachada;
import ort.da.batallaNaval.observador.Observable;
import ort.da.batallaNaval.observador.Observador;

@RestController
@RequestMapping("/salaOperaciones")
@Scope("session")

public class PresentadorSalaOperaciones implements Observador {

    private Fachada f;
    private ConexionNavegador conexionNavegador;

    public PresentadorSalaOperaciones(Fachada fachada, ConexionNavegador conexion) {
        this.f = fachada;
        this.conexionNavegador = conexion;
    }

    @GetMapping(value = "/registrarSSE", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter registrarSSE() {
        conexionNavegador.conectarSSE();
        return conexionNavegador.getConexionSSE();
    }

    @PostMapping("/vistaConectada")
    public Commands vistaConectada() {
        f.agregarObservador(this);
        return Commands.create(batallasGanadas(), batallasPerdidas(), porcentajeExito(), listaBatallas());
    }

    @PostMapping("/nuevaBatalla")
    public Commands nuevaBatalla() {
        return Commands.create(irAPrepararBatalla());
    }

    @PostMapping("/entrar")
    public Commands entrar(@RequestParam String lugar, HttpSession session) throws BatallaNavalException {
        Batalla batalla = f.buscarBatalla(lugar);
        session.setAttribute("batalla", new BatallaDto(batalla));
        if (batalla.estaEnPreparacion()) {
            return Commands.create(irADesplegarFlota());
        }
        return Commands.create(irAEntrarJugada());
    }

    @PostMapping("/vistaDesconectada")
    public void vistaDesconectada() {
        f.quitarObservador(this);
    }

    // COMMANDS
    private Command batallasGanadas() {
        return new Command("batallasGanadas", f.getTotalGanadas());
    }

    private Command batallasPerdidas() {
        return new Command("batallasPerdidas", f.getTotalPerdidas());
    }

    private Command porcentajeExito() {
        return new Command("porcentajeExito", f.getPorcentajeExito());
    }

    private Command listaBatallas() {
        return new Command("listadoBatallas", BatallaSalaDto.lista(f.getBatallas()));
    }

    private Command irAPrepararBatalla() {
        return new Command("prepararBatalla", "prepararBatalla.html");

    }

    private Command irAEntrarJugada() {
        return new Command("entrarJugada", "librarBatalla.html");// COMPLETAR CUANDO ESTE LA VISTA
    }

    private Command irADesplegarFlota() {
        return new Command("desplegarFlota", "desplegarFlota.html");

    }

    private Command mensaje(String mensaje) {
        return new Command("mensaje", mensaje);
    }

    @Override
    public void actualizar(Observable origen, Object evento) {
        if (evento.equals(Fachada.Eventos.CAMBIO_ESTADO)) {
            conexionNavegador.enviarJSON(Commands.create(batallasGanadas(), batallasPerdidas(),
                    porcentajeExito(), listaBatallas()));
        }
        if (evento.equals(Fachada.Eventos.RONDA_JUGADA)) {
            conexionNavegador.enviarJSON(Commands.create(listaBatallas())); // solo cambia las integridades de flota
        }
    }



}
