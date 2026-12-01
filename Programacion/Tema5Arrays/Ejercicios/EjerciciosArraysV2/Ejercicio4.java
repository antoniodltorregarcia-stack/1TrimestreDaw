import java.util.Scanner;

/**
 * El ayuntamiento de tu localidad te ha encargado una aplicación que ayude a realizar encuestas estadísticas para conocer el nivel
 * adquisitivo de los habitantes del municipio. Para ello, tendrás que preguntar el sueldo a cada persona encuestada.
 * A priori, no conoces el número de encuestados. Para finalizar la entrada de datos, introduce un sueldo con valor -1.
 * Una vez terminada la entrada de datos, muestra la siguiente información:
 * 
 * • Todos los sueldos introducidos ordenados de forma decreciente.
 * • El sueldo máximo y mínimo.
 * • La media de los sueldos.
 * 
 * @author (Tony) 
 * @version (5.14.V2)
 */
public class Ejercicio4 {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        
        int sueldo = 0;
        int cantSueldos = 0;
        int t[];
        
        do {
            sueldo = Funcion.leerInt(sc, "Introduce tu sueldo");
            
            
        } while (sueldo != -1);
    }
    
    public static int [] introducirSueldo(int t[], int sueldo) {
        return t;
    }
}