package util;

import java.util.Random;
import java.util.Scanner;

public class Util {

    public static final String	RESET				= "\u001B[0m";
    public static final String	BLACK				= "\u001B[30m";
    public static final String	RED					= "\u001B[31m";
    public static final String	GREEN				= "\u001B[32m";
    public static final String	YELLOW				= "\u001B[33m";
    public static final String	BLUE				= "\u001B[34m";
    public static final String	MAGENTA				= "\u001B[35m";
    public static final String	CYAN				= "\u001B[36m";
    public static final String	WHITE				= "\u001B[37m";

    public static final String	BACKGROUND_BLACK	= "\u001B[40m";
    public static final String	BACKGROUND_RED		= "\u001B[41m";
    public static final String	BACKGROUND_GREEN	= "\u001B[42m";
    public static final String	BACKGROUND_YELLOW	= "\u001B[43m";
    public static final String	BACKGROUND_BLUE		= "\u001B[44m";
    public static final String	BACKGROUND_MAGENTA	= "\u001B[45m";
    public static final String	BACKGROUND_CYAN		= "\u001B[46m";
    public static final String	BACKGROUND_WHITE	= "\u001B[47m";

    public static int generarAleatorio(int minimo, int maximo) {
        Random r = new Random();
        return r.nextInt(minimo, maximo+1);
    }

    public static char leerTecla() {
        Scanner scanner = new Scanner(System.in);
        char letra = scanner.next().charAt(0);
        scanner.nextLine();
        return letra;
    }

    public static void continuar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Pulse una tecla para continuar...");
        scanner.nextLine();
    }


}
