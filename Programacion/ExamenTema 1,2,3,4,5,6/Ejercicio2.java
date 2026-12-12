import java.util.Scanner;

/**
 * Write a description of class Ejercicio2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Ejercicio2 {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        
        int presupuesto [] = new int [12];
        int gastado [] = new int [12];
        
        rellenarDatos(presupuesto,gastado,sc);
        
        String estadoFinanciero [] = evaluarPresupuesto(presupuesto,gastado);
        pintarResultado(estadoFinanciero);
        
    }
    
    public static void rellenarDatos(int presupuesto [], int gastado [], Scanner sc) {
        for(int i = 0; i < presupuesto.length; i++) {
            presupuesto[i] = Funcion.leerInt(sc, "Introduce el prespuesto del mes " + (i + 1));
            gastado[i] = Funcion.leerInt(sc, "Introduce el gasto del mes " + (i + 1));
        }
    }
    
    public static String[] evaluarPresupuesto (int [] presupuesto, int [] gastado) {
        String nuevaLista [] = new String [12];
        
        for(int i = 0; i < presupuesto.length; i++) {
            if (gastado[i] < presupuesto[i]) {
                nuevaLista[i] = "AHORRO";
            } else if (gastado[i] > presupuesto[i]) {
                nuevaLista[i] = "DEFICIT";
            } else if (gastado[i] == presupuesto[i]) {
                nuevaLista[i] = "EXACTO";
            }
        }
        
        return nuevaLista;
    }
    
    public static void pintarResultado(String estadoFinanciero []) {
        for(int i = 0; i < estadoFinanciero.length; i++) {
            System.out.println("mes " + (i + 1) + ": " + estadoFinanciero[i]);
        }
    }
}