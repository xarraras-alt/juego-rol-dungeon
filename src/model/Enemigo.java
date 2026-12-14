package model;

import java.util.Random;

import static util.Util.*;

public class Enemigo {

    private int fila;
    private int columna;
    private int vida;
    private int energia;
    private boolean enCombate;

    Random random = new Random();

    public Enemigo(int posicionFila, int posicionColumna) {
        this.fila = posicionFila;
        this.columna = posicionColumna;
        vida = random.nextInt(MAX_VIDA / 2, MAX_VIDA);
        energia = random.nextInt(MAX_ENERGIA / 2, MAX_ENERGIA);
        enCombate = false;
    }

    public Enemigo(int posicionFila, int posicionColumna, int vida, int energia) {
        this.fila = posicionFila;
        this.columna = posicionColumna;
        this.vida = vida;
        this.energia = energia;
        enCombate = false;
    }

    public void actualizarPosicion(String haciaDonde) {

    }

    public void realizarAtaque() {

    }

    public void respawn(int fila, int columna) {

    }

}
