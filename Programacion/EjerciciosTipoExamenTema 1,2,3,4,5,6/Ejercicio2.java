import java.util.Scanner;

/**
 * Escribe una función que utilizando dos arrays de números int, de 15 posiciones cada uno,
 * (en total 30 valores), obtenga y devuelva un array de String de 15 posiciones con el resultado de la “Quiniela”
 * resultado de cada pareja de números correspondiente al resultado de los goles almacenados en los arrays de entrada.
 * Cada pareja de valores de entrada en una posición “n” representará los goles 
 * pertenecientes a un equipo de una competición de fútbol.
 * Es decir, cuando se lee la posición 0, dos valores: 3 y 2, por ejemplo, significa que un equipo consiguió 3 goles y el adversario 2,
 * y el resultado de la quiniela en la posición 0 es “1”.
 * Si hay empate de goles, “x” y si el segundo resultado es mayor que el primero,
 * un “2”.
 * 
 * Probar la función desde un método main leyendo los valores de entrada con el Scanner.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Ejercicio2 {
    public static void main (String[]args) {
        Scanner sc = new Scanner (System.in);
        
        int Equipo1 [] = new int [15];
        int Equipo2 [] = new int [15];
        
        rellenarAmbos(Equipo1,Equipo2,sc);
        
        String Resultado [] = devolverResultado(Equipo1,Equipo2);
        pintarResultado(Resultado);
    }
    
    public static void rellenarAmbos (int Equipo1 [], int Equipo2 [], Scanner sc) {
        int cont = 0;
        int goles = 0;
        
        do {
            goles = Funcion.leerInt(sc, "Dime cuantos goles marco el Equipo 1 en el partido nº: " + (cont + 1));
            Equipo1[cont] = goles;
            goles = Funcion.leerInt(sc, "Dime cuantos goles marco el Equipo 2 en el partido nº: " + (cont + 1));
            Equipo2[cont] = goles;
            cont++;
        } while (cont != 15);
    }
    
    public static String [] devolverResultado(int Equipo1 [], int Equipo2 []) {
        String [] nuevaLista = new String [15];
        
        for(int i = 0; i < nuevaLista.length; i++) {
            if (Equipo1[i] > Equipo2[i]) {
                nuevaLista[i] = "1";
            } else if (Equipo1[i] < Equipo2[i]) {
                nuevaLista[i] = "2";
            } else nuevaLista[i] = "x";
        }
        
        return nuevaLista;
    }
    
    public static void pintarResultado(String Resultado []) {
        for(int i = 0; i < Resultado.length; i++) {
            System.out.println("Resultado nº " + (i+1) + "--> " + Resultado[i]);
        }
    }
}