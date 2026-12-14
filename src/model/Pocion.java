package model;

import java.util.Random;
import static util.Util.*;

public class Pocion {

    private int fila;
    private int columna;
    private String tipo;

    Random random = new Random();

    public Pocion(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        if (random.nextInt(0, 101) < 50) {
            tipo = "vida";
        } else {
            tipo = "energia";
        }
    }

    public Pocion(int fila, int columna, String tipo) {
        this.fila = fila;
        this.columna = columna;
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void respawn(int fila, int columna) {

    }

}
