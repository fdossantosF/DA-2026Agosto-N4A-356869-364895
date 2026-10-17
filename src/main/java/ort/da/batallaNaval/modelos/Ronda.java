package ort.da.batallaNaval.modelos;

public class Ronda {
    private int numero;
    private Disparo disparoHumano;
    /** Puede quedar null: si el humano gana con su disparo, la máquina no llega a disparar. */
    private Disparo disparoMaquina;

    public Ronda(int numero, Disparo disparoHumano) {
        this.numero = numero;
        this.disparoHumano = disparoHumano;
    }

    public void registrarDisparoMaquina(Disparo disparoMaquina) {
        this.disparoMaquina = disparoMaquina;
    }

    public int getNumero() {
        return numero;
    }

    public Disparo getDisparoHumano() {
        return disparoHumano;
    }

    public Disparo getDisparoMaquina() {
        return disparoMaquina;
    }
}
