package app;

import util.Util;

import java.util.Scanner;

public class Main {

    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CIAN = "\u001B[36m";
    public static final String BLANCO = "\u001B[37m";

    public static void main(String[] args) {


        System.out.println("**************************************");
        System.out.println("* ESTAS EN COMBATE CONTRA UN ENEMIGO *");
        System.out.println("**************************************");
        System.out.println();
        System.out.println("           "+AZUL+"JUGADOR    "+ROJO+"ENEMIGO");
        System.out.println(AZUL+"VIDA:"+RESET+"      123             57");
        System.out.println(MAGENTA+"ENERGIA:"+RESET+"   16               1");
        System.out.println(ROJO+"POC. V.:"+RESET+"   2                0");
        System.out.println(VERDE+"POC. E.:"+RESET+"   5                0");
        System.out.println();
        System.out.println("El jugador ha realizado un "+AZUL+"ATAQUE BASICO"+RESET+" y ha hecho ["+ROJO+"10"+RESET+"] de dano, ¡menudo critico!");
        System.out.println("El enemigo ha realizado un "+AZUL+"ATAQUE POTENTE"+RESET+" y ha hecho ["+ROJO+"0"+RESET+"] de dano, ¡Que pifia!");
        System.out.println();
        System.out.println("1=Ataque Basico (+3E)    2=Ataque Medio (-5E)   3=Ataque Potente (-10E)");
        System.out.println("V=Tomar pocion de vida     E=Tomar pocion de energia");
        System.out.println();
        System.out.print("¿Que accion quieres realizar? ");
        Scanner scanner = new Scanner(System.in);
        scanner.next();
    }

    public static void otro(){
        System.out.println("-----------------------------------------------------------");
        System.out.println("|  "+ Util.BLUE+"VIDA: "+ Util.BLACK+"123  "+MAGENTA+"ENERGIA: "+ Util.BLACK+"16  "+ Util.RED+"POC. VIDA: "+ Util.BLACK+"2  "+ Util.GREEN+"POC. ENERGIA: "+ Util.BLACK+"5  |");
        System.out.println("-----------------------------------------------------------");
        System.out.println("---------------------------------------------------------------------------------");
        System.out.println("| "+ROJO+"E"+RESET+" |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   | "+VERDE+"P"+RESET+" |   |   |   |");
        System.out.println("---------------------------------------------------------------------------------");
        System.out.println("|   |   |   |   | "+AZUL+"J"+RESET+" |   |   | "+ROJO+"E"+RESET+" |   |   |   |   |   |   |   |   |   |   |   |   |");
        System.out.println("---------------------------------------------------------------------------------");
        System.out.println("|   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |");
        System.out.println("---------------------------------------------------------------------------------");
        System.out.println("|   |   |   |   |   |   | "+VERDE+"P"+RESET+" |   |   |   |   |   |   |   | "+VERDE+"P"+RESET+" |   |   |   |   |   |");
        System.out.println("---------------------------------------------------------------------------------");
        System.out.println("|   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |");
        System.out.println("---------------------------------------------------------------------------------");
        System.out.println("|   |   | "+ROJO+"E"+RESET+" |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |   |");
        System.out.println("---------------------------------------------------------------------------------");
        System.out.println();
        System.out.println("W=Arriba    A=Izquierda    S=Abajo    D=Derecha");
        System.out.println("V=Tomar pocion de vida     E=Tomar pocion de energia");
        System.out.println();
        System.out.print("¿Que accion quieres realizar? ");
        Scanner scanner = new Scanner(System.in);
        scanner.next();
    }
}