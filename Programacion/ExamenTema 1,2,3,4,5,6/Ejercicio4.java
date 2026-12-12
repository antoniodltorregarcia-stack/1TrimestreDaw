import java.util.Scanner;

/**
 * Write a description of class Ejercicio4 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Ejercicio4 {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        
        int filas = Funcion.leerInt(sc, "Dime el número de filas");
        int columnas = Funcion.leerInt(sc, "Dime el número de columnas");
        
        long matriz [][] = generarMatriz(filas,columnas);
        pintarMatriz(matriz,filas,columnas);
    }
    
    public static void pintarMatriz(long matriz [][],int filas, int columnas) {
        for(int i = 0; i < filas; i++) {
            for(int r = 0; r < columnas; r++) {
                System.out.print(matriz[i][r] + " ");
            }
            System.out.println();
        }
    }
    
    public static long [][] generarMatriz (int filas, int columnas) {
        int num1 = 0;
        int num2 = 1;
        
        long t[][] = new long [filas][columnas];
        
        for(int i = 0; i < filas; i++) {
            for(int r = 0; r < columnas; r++) {
                t[i][r] = num1;
                
                int siguiente = num1 + num2;
                
                num1 = num2;
            
                num2 = siguiente;
            }
        }
        
        return t;
    }
}