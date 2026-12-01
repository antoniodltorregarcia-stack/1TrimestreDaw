import java.util.Scanner;

/**
 * Escribe la función void desordenar (int t[]), que cambia de forma aleatoria los elementos contenidos en la tabla t.
 * Si la tabla estuviera ordenada, dejaría de estarlo.
 * 
 * @author (Tony) 
 * @version (5.12.V2)
 */
public class Ejercicio2 {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        
        int t[] = Funcion.rellenarArray(sc);
        Funcion.pintarArray(t);
        
        desordenar(t);
        Funcion.pintarArray(t);
        
    }
    
    public static void desordenar(int t[]) {
        int aux = 0;
        
        for(int i = 0; i < t.length; i++) {
            int nuevaPosicion = (int)(Math.random() * (i+1));
            
            aux = t[i];
            t[i] = t[nuevaPosicion];
            t[nuevaPosicion] = aux;
        }
    }
}