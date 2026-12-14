package model;

import static util.Util.*;

public class Jugador {

    private String nombre;
    private int fila;
    private int columna;
    private int vida;
    private int energia;
    private boolean enCombate;
    private int enemigosDerrotados;
    private int pocionesVida;
    private int pocionesEnergia;

    public Jugador(String nombre) {
        this.nombre = nombre;
        fila = 0;
        columna = 0;
    }

    public void actualizarPosicion(String tecla) {

    }

    public void realizarAtaque(String tipoAtaque) {

    }

    public void usarPocion(String tipo) {

    }

    public void recogerPocion(Pocion pocion) {

    }

    public void pintarInfo() {

    }
}
