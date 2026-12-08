import java.util.Scanner;

/**
 * Implementa la funcion: int [] suma(int t[], int numElementos), que crea y devuelve una tabla con las sumas de los numElementos
 * elementos consecutivos de t. Veamos un ejemplo, sea t = [10, 1, 5, 8, 9, 2]. Si los elementos de t se agrupan de 3 en 3,
 * se harán las sumas: 
 * 10+1+5. Igual a 16. 
 * 1+5+8. Igual a 14. 
 * 5+8+9. Igual a 22. 
 * 8+9+2. Igual a 19. 
 * 
 * Por lo tanto, la función devolverá una tabla con los resultados: [16, 14, 22, 19].
 * 
 * @author (Tony) 
 * @version (5.17.V2)
 */
public class Ejercicio7 {
    public static void main (String[]args) {
        Scanner sc = new Scanner (System.in);
        
        int numElementos = 1;
        int t[] = new int [numElementos];
        int n = 0;
        
        do {
            n = Funcion.leerInt(sc, "Introduce el número a agregar a la tabla (0 finaliza)");
            if (n != 0) {
                t = agregarN(t,n,numElementos);
                numElementos++;
            }
        } while (n != 0);
        
        t = suma(t,numElementos);
        Funcion.pintarArray(t);
    }
    
    public static int [] agregarN (int t[], int n, int numElementos) {
        int t2 []= new int [numElementos];
                
        for(int i = 0; i < t.length; i++) {
            t2[i] = t[i];
        }
        
        t2[numElementos - 1] = n;
        
        return t2;
    }

    public static int [] suma (int t[], int numElementos) {
        int cont = 0;
        int suma = 0;
        int posicionT = 0;
        int tFinal [] = new int [numElementos / 3];
        
        for(int i = 0; i < t.length; i++) {
            suma += t[i];
            cont++;
            if (cont == 3) {
                cont = 0;
                tFinal[posicionT] = suma;
                suma = 0;
                posicionT++;
            }
        }
        
        return tFinal;
    }
    
}