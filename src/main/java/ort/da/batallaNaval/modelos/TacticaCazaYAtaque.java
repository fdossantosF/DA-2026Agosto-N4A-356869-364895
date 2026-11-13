package ort.da.batallaNaval.modelos;


/*  - Caza: dispara a celdas aleatorias hasta lograr un impacto.
    - Ataque: dispara a las celdas adyacentes al impacto hasta hundir el barco,
    y vuelve a Caza.
 Si hay un barco tocado
 que todavía no se hundió, estamos en Ataque; si no, en Caza */
public  class TacticaCazaYAtaque extends Tactica implements ModoCazaYAtaque {

    private ModoCazaYAtaque modo = new ModoCaza();

    public TacticaCazaYAtaque() {
        super("Caza y ataque");
    }

    @Override
    public Celda elegirCelda(Oceano oceanoEnemigo) {
        return modo.elegirCelda(oceanoEnemigo);
    }

    @Override
    public void informarDisparo(Disparo disparo) {
        if (disparo.hundioBarco()) {
            modo = new ModoCaza();
        } else if (disparo.fueImpacto()) {
            modo = new ModoAtaque();
        }
    }
}
