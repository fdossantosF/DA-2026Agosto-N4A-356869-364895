package ort.da.batallaNaval.modelos;

import java.util.List;
import java.util.Random;

import lombok.Getter;
import ort.da.batallaNaval.excepciones.BatallaNavalException;

public class JugadorMaquina {
    @Getter
    private Oceano oceano;
    @Getter
    private Tactica tactica;
    @Getter
    private Flota flota = new Flota();

    public JugadorMaquina(int filas, int columnas, TipoTactica tipoTactica) throws BatallaNavalException {
        this.oceano = new Oceano(filas, columnas);
        this.tactica = FabricaTacticas.crearTactica(tipoTactica);
    }

    public Disparo dispararSegunTactica(JugadorHumano oponente) throws BatallaNavalException {
        Celda elegida = tactica.elegirCelda(oponente.getOceano());
        if (elegida == null) {
            throw new BatallaNavalException("No quedan celdas para disparar");
        }
        Disparo disparo = new Disparo(elegida);
        tactica.informarDisparo(disparo);
        return disparo;
    }

    public boolean estaDerrotado() {
        return oceano.todosLosBarcosHundidos();
    }

    public void agregarBarcos(TipoDeBarco tipo, int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            flota.agregarBarco(new Barco(tipo));
        }
    }

    // intentos por barco para que el while nunca quede infinito
    private static final int MAX_INTENTOS = 1000;

    public void posicionarFlota() throws BatallaNavalException {
        Random azar = new Random();

        for (Barco barco : flota.getBarcosDisponiblesOrdenados()) {
            boolean ubicado = false;
            int intentos = 0;

            while (!ubicado && intentos < MAX_INTENTOS) {
                int fila = azar.nextInt(oceano.getFilas()); // fila al azar: 0 .. filas-1
                int columna = azar.nextInt(oceano.getColumnas()); // columna al azar: 0 .. columnas-1

                // Orientación al azar: por defecto horizontal; si la "moneda" da 1, vertical.
                TipoOrientacion orientacion = TipoOrientacion.HORIZONTAL;
                if (azar.nextInt(2) == 1) {
                    orientacion = TipoOrientacion.VERTICAL;
                }

                try {
                    oceano.posicionar(barco, fila, columna, orientacion);
                    ubicado = true;
                } catch (BatallaNavalException e) {
                    intentos++;
                }
            }

            if (!ubicado) {
                throw new BatallaNavalException("La máquina no pudo ubicar su flota");
            }
        }
    }

    public int getPartesSanas() {
        return flota.getPartesSanas();
    }

    public int getTamanioFlota() {
        return flota.getTamanioTotal();
    }

    public List<Celda> getCeldasConBarcoSinDescubrir() {
        return oceano.getCeldasConBarcoSinDescubrir();
    }

    public List<Celda> getCeldasDisparadas() {
        return oceano.getCeldasDisparadas();
    }

    public Celda getCeldaSiExiste(int fila, int columna) {
        return oceano.getCeldaSiExiste(fila, columna);
    }
}
