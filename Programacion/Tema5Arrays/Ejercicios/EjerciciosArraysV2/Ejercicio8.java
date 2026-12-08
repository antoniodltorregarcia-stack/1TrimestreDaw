import java.util.Scanner;

/**
 * Escribe un programa que solicite los elementos de una matriz de tamaño 4 x 4. La aplicación debe decidir si la 
 * matriz introducida corresponde a una matriz mágica, que es aquella donde la suma de los elementos de cualquier
 * fila o de cualquier columna valen lo mismo. 
 * 
 * @author (Tony) 
 * @version (5.18.V2)
 */
public class Ejercicio8 {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        
        int tamanio = 3;
        int total = 0;
        int suma = 0;
        
        int t1 [] = new int [tamanio];
        int t2 [] = new int [tamanio];
        int t3 [] = new int [tamanio];
        int t4 [] = new int [tamanio];
        
        boolean magica = true;
        
        for (int i = 0; i < t1.length; i++) {
            t1[i] = Funcion.leerInt(sc, "Introduce el numero");
            suma += t1[i];
        }
        
        total = suma;
        suma = 0;
        
        for (int i = 0; i < t2.length; i++) {
            t2[i] = Funcion.leerInt(sc, "Introduce el numero");
            suma += t2[i];
        }
        
        if (total != suma) {
            magica = false;
        }
        suma = 0;
        
        for (int i = 0; i < t3.length; i++) {
            t3[i] = Funcion.leerInt(sc, "Introduce el numero");
            suma += t3[i];
        }
        
        if (total != suma) {
            magica = false;
        }
        suma = 0;
        
        for (int i = 0; i < t4.length; i++) {
            t4[i] = Funcion.leerInt(sc, "Introduce el numero");
            suma += t4[i];
        }
        
        if (total != suma) {
            magica = false;
        }
        suma = 0;
        
        if (t1[0] + t2[0] + t3[0] + t4[0] != total) {
            magica = false;
        } else if (t1[1] + t2[1] + t3[1] + t4[1] != total) {
            magica = false;
        } else if (t1[2] + t2[2] + t3[2] + t4[2] != total) {
            magica = false;
        } else if (t1[3] + t2[3] + t3[3] + t4[3] != total) {
            magica = false;
        }
        
        if (magica == true) {
            System.out.println("Tu matriz es magica");
        } else System.out.println("Tu matriz es una matriz normal");
    }
}