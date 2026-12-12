import java.util.Scanner;

/**
 * Write a description of class Ejercicio3 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Ejercicio3 {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        
        int dias = Funcion.leerInt(sc, "Introduce el número de dias que vamos a calcular");
        int temperaturas [] = new int [dias];
        int umbral = Funcion.leerInt(sc, "Introduce el umbral de temperaturas");
        
        temperaturas = rellenarTemperaturas(temperaturas,sc);
        int calurosos [] = contarDiasCalurosos(temperaturas,umbral);
        int variaciones [] = calcularVariaciones(temperaturas);
        
        
        
        pintarArrays(variaciones,calurosos);
    }
    
    public static  void pintarArrays (int variaciones [], int calurosos []) {
        System.out.println("Variaciones:");
        for(int i = 0; i < variaciones.length; i++) {
            System.out.print(variaciones[i] + " ");
        }
        System.out.println();
        
        System.out.println("Dias calurosos:");
        for(int i = 0; i < calurosos.length; i++) {
            System.out.print(calurosos[i] + " ");
        }
    }
    
    public static int [] rellenarTemperaturas (int temperaturas [], Scanner sc) {
        for(int i = 0; i < temperaturas.length; i++) {
            temperaturas[i] = Funcion.leerInt(sc, "Introduce la temperatura " + (i+1));
        }
        
        return temperaturas;
    }
    
    public static int [] calcularVariaciones(int temperaturas[]) {
        int t [] = new int [temperaturas.length - 1];
        
        for (int i = 0; i < t.length; i++) {
            if(temperaturas[i] > temperaturas[i + 1]) {
                t[i] = temperaturas[i] - temperaturas[i + 1];
            } else {
                t[i] = temperaturas[i + 1] - temperaturas[i];
            }
        }
        
        return t;
    }
    
    public static int [] contarDiasCalurosos (int temperaturas [], int umbral) {
        
        int cont = -1;
        
        for(int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i] > umbral) {
                cont++;
            }
        }
        
        if(cont == -1) {
            System.out.println("No existen temperaturas calurosas");
            int t [] = new int [0];
            return t;
        } 
        
        int t [] = new int [cont];
        
        for (int i = 0; i < cont; i++) {
            if (temperaturas[i] > umbral) {
                t[i] = temperaturas[i];
            }
        }
        
        return t;
    }
}