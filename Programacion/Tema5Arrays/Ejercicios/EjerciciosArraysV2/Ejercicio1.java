import java.util.Scanner;

/**
 * Realiza la función: int [] buscarTodos (int t[], int clave), que crea y devuelve una tabla con todos los índices
 * de los elementos donde se encuentra la clave de búsqueda. En el caso de que clave no se encuentre en la tabla t,
 * la función devolverá una tabla vacía.  
 * 
 * @author (Tony) 
 * @version (5.11.V2)
 */
public class Ejercicio1 {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        
        int t[] = Funcion.rellenarArray(sc);
        Funcion.pintarArray(t);
        
        int clave = Funcion.leerInt(sc,"Introduce la clave a buscar");
        t = buscarTodos(t,clave);
        
        System.out.println("Indices en los que aparece la clave");
        Funcion.pintarArray(t);
    }
    
    public static int [] buscarTodos(int t[], int clave) {
        int tamArray = 0;
        
        for(int i = 0; i < t.length; i++) {
            if (clave == t[i]) {
                tamArray++;
            }
        }
        
        int tIndices [] = new int [tamArray];
        int indice = 0;
        
        for (int i = 0; i < t.length; i++) {
            if (clave == t[i]) {
                tIndices[indice] = i;
                indice++;
            }
        }
        
        return tIndices;
    }
    
}