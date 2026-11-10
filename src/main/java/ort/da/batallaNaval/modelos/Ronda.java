package ort.da.batallaNaval.modelos;

import lombok.Getter;

public class Ronda {
    @Getter
    private int numero;
    @Getter
    private Disparo disparoHumano;
    /**
     * Puede quedar null: si el humano gana con su disparo, la máquina no llega a
     * disparar.
     */
    @Getter
    private Disparo disparoMaquina;

    public Ronda(int numero, Disparo disparoHumano) {
        this.numero = numero;
        this.disparoHumano = disparoHumano;
    }

    public void registrarDisparoMaquina(Disparo disparoMaquina) {
        this.disparoMaquina = disparoMaquina;
    }

    public boolean humanoHundioBarco() {
        return disparoHumano.hundioBarco();
    }

    public int getTamanioHundidoPorHumano() {
        return disparoHumano.getTamanioBarco();
    }
}
