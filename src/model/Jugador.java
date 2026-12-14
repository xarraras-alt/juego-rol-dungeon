package model;

import java.util.Random;
import java.util.Scanner;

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

    public Jugador(String nombre, int fila, int columna) {
        this.nombre = nombre;
        this.fila = fila;
        this.columna = columna;
        vida = MAX_VIDA;
        energia = MAX_ENERGIA;
        enCombate = false;
        enemigosDerrotados = 0;
        pocionesVida = 0;
        pocionesEnergia = 0;
    }

    public int actualizarPosicion(String tecla) {
        if (!enCombate) {
            return switch (tecla) {
                case "W" -> columna -= 1;
                case "A" -> fila -= 1;
                case "S" -> columna += 1;
                case "D" -> fila += 1;
                default -> 0;
            };
        }
        return 0;
    }

    public void realizarAtaque(String tipoAtaque) {
        // TODO
        Random random = new Random();
        int numero = random.nextInt(0, 101);
        if (numero >= 0 || numero <= 25) {

        } else if (numero > 25 || numero <= 50) {

        } else {

        }
        switch (tipoAtaque) {
            case "Potente":
                if (energia > 10) {
                    int daño = random.nextInt(4, 21);
                    energia -= 10;
                } else {
                    System.out.println("No hay energia suficiente para este ataque.");
                }
            case "Medio":
                if (energia > 5) {
                    int daño = random.nextInt(2, 13);
                    energia -= 5;
                } else {
                    System.out.println("No hay energia suficiente para este ataque.");
                }
            case "Simple":
                int daño = random.nextInt(1, 7);
                energia += 3;
        }
    }

    public void usarPocion(String tipo) {
        Random random = new Random();
        switch (tipo) {
            case "vida":
                if (pocionesVida > 0) {
                    int sumaVida = random.nextInt(1, PUNTOS_POCION_VIDA + 1);
                    vida += sumaVida;
                    pocionesVida--;
                } else {
                    System.out.println("No tienes pociones de vida.");
                }
            case "energia":
                if (pocionesEnergia > 0) {
                    int sumaEnergia = random.nextInt(1, PUNTOS_POCION_ENERGIA + 1);
                    vida += sumaEnergia;
                    pocionesEnergia--;
                } else {
                    System.out.println("No tienes pociones de energia.");
                }
        }
    }

    public void recogerPocion(Pocion pocion) {
        // TODO
        if (pocion.getTipo().equals("vida")) {
            pocionesVida++;
        } else {
            pocionesEnergia++;
        }
//        Pocion pocion1 = new Pocion()
    }

    public void pintarInfo() {
        System.out.println("-".repeat(57));
        String txt = String.format("VIDA: %d ENERGIA: %d POC. VIDA: %d POC. ENERGIA: %d",
                vida, energia, pocionesVida, pocionesEnergia);
        System.out.printf("| %53s |",
                txt);
        System.out.println("-".repeat(57));
    }
}
