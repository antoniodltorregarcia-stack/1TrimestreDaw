import java.util.Scanner;

/**
 * Modifica la Actividad de aplicación 5.12 para que la función no modifique la tabla que se pasa como parámetro y,
 * en su lugar, cree y devuelva una copia de la tabla donde se han desordenado los valores de los elementos. 
 * 
 * @author (Tony) 
 * @version (5.13.V2)
 */
public class Ejercicio3 {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        
        int t[] = Funcion.rellenarArray(sc);
        
        int t2[] = new int [t.length];
        t2 = copiarArray(t,t2);
        desordenar(t2);
        
        System.out.println("Array original");
        Funcion.pintarArray(t);
        System.out.println("Array desordenado");
        pintarT2(t2);
    }
    
    public static int [] copiarArray (int t[], int t2[]) {
        for(int i = 0; i < t.length; i++) {
            t2[i] = t[i];
        }
        return t2;
    }
    
    public static void pintarT2(int t2[]) {
        for(int i = 0; i < t2.length; i++) {
            System.out.print(t2[i] + " ");
        }
    }
    
    public static void desordenar(int t2[]) {
        int aux = 0;
    
        for(int i = 0; i < t2.length; i++) {
            int nuevaPosicion = (int)(Math.random() * (i+1));
            
            aux = t2[i];
            t2[i] = t2[nuevaPosicion];
            t2[nuevaPosicion] = aux;
        }
    }
}