package model;

import static util.Util.*;

public class Juego {

    private int altura;
    private int anchura;

    private Jugador jugador;

    private Enemigo enemigo1;
    private Enemigo enemigo2;
    private Enemigo enemigo3;

    private Pocion pocion1;
    private Pocion pocion2;
    private Pocion pocion3;

    public Juego(int altura, int anchura, Jugador jugador) {
        this.altura = altura;
        this.anchura = anchura;
        this.jugador = jugador;
//        enemigo1 = new Enemigo();
//        enemigo2 = new Enemigo();
//        enemigo3 = new Enemigo();
//        pocion1 = new Pocion();
//        pocion2 = new Pocion();
//        pocion3 = new Pocion();
    }

    public void realizarAccion() {

    }

    public void actualizarPosiciones(String tecla) {

    }

    public void actualizarCombate(int tipoAtaque) {

    }

    public void validarPosicion(int fila, int columna) {

    }

    public void estaLejosDelJugador(int fila, int columna) {

    }

    public void mostrarMapa() {

    }
}
