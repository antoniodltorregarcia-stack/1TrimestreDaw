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
        int t[] = new int [0];
        t = introducirSueldo(sc,t,sueldo);
        t = Funcion.ordenarDeMayorAMenor(t);
        
        System.out.println("Sueldos ordenados decrecientemente: ");
        Funcion.pintarArray(t);
        
        System.out.println("Sueldo máximo: " + t[0]);
        
        System.out.println("Sueldo mínimo: "+ t[t.length - 1]);
        
        System.out.println("Media de los sueldos: " + calcularMedia(t));
        
    }
    
    public static int calcularMedia (int t[]) {
        int total = 0;
        
        for(int i = 0; i < t.length; i++) {
            total += t[i];
        }
        
        return total / t.length;
    }
    
    
    public static int [] introducirSueldo(Scanner sc, int t[], int sueldo) {
        int cont = 0;
        
        do {
            sueldo = Funcion.leerInt(sc, "Introduce tu sueldo (-1 finaliza el programa)");
            
            if (sueldo != -1) {
                t = aumentarTamañoArray(t);
                t[cont] = sueldo;
                cont++;
            }
            
        } while (sueldo != -1);
        
        return t;
    }
    
    public static int [] aumentarTamañoArray (int t[]) {
        int t2 [] = new int [t.length + 1];
        
        for(int i = 0; i < t.length; i++) {
            t2[i] = t[i];
        }
        
        return t2;
    }
}