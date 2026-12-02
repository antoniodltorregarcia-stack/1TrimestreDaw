import java.util.Scanner;

/**
 * Write a description of class Main here.
 * 
 * @author (Tony) 
 * @version (JuegoDeLaVidaSeparado)
 */
public class Principal {
    public static void main (String[]args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        int filas = Funcion.leerInt(sc, "Dime el numero de filas");
        int columnas = Funcion.leerInt(sc, "Dime el numero de columnas");
        int nGeneraciones = Funcion.leerInt(sc, "Dime el numero de generaciones");
        int generacion = 0;
        
        int mapa[][] = new int [filas][columnas];
        System.out.println("Generacion nº: " + generacion);
        mapa = Bacteria.primeraGeneracion(mapa,filas,columnas);
        Tablero.pintarTablero(mapa,filas,columnas);
        
        for(int i = 0; i < nGeneraciones; i++) {
            Tablero.refrescarPantalla();
            generacion++;
            mapa = Bacteria.siguienteGeneracion(mapa,filas,columnas);
            System.out.println("Generacion nº: " + generacion);
            Tablero.pintarTablero(mapa,filas,columnas);
            Thread.sleep(250);
        }
    }
}