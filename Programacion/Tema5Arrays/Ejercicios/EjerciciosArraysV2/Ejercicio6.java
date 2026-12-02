import java.util.Scanner;

/**
 * En un juego de rol el mapa puede implementarse como una matriz donde las filas y las columnas representan lugares 
 * (lugar 0, lugar 1, lugar 2, etc.) que estarán conectados. Si desde el lugar X podemos ir hacia el lugar Y,
 * entonces la matriz en la posición [x][y] valdrá cierto; en caso contrario, valdrá falso. Escribe una función que,
 * dada una matriz que representa el mapa y dos lugares, indique si es posible viajar desde el primer lugar al segundo
 * (directamente o pasando por lugares intermedios).
 * 
 * @author (Tony) 
 * @version (5.16.V2)
 */
public class Ejercicio6 {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        
        int filas = 5;
        int columnas = 5;
        int mapa[][] = new int [filas][columnas];
        
        int x = Funcion.leerInt(sc, "Introduce x (0 - 24)");
        int y = Funcion.leerInt(sc, "Introduce y (0 - 24)");
        
        pintarMapa(mapa,filas,columnas,x,y);
        boolean posible = esPosible(x,y);
        int saltos = cantidadDeSaltos(x,y);
        
        if (posible == true) {
            System.out.println("Es posible viajar, necesitaras " + saltos + " saltos");
        } else System.out.println("No es posible viajar, esto en un viaje de no retorno");
    }
    
    public static void pintarMapa (int mapa[][],int filas, int columnas, int x, int y) {
        int cont = 0;
        
        for(int i = 0; i < filas; i++) {
            for(int j = 0; j < columnas; j++) {
                if (cont == x) {
                    System.out.print("x ");
                } else if (cont == y) {
                    System.out.print("y ");
                } else {
                    if (cont > 9) {
                        System.out.print("- " );
                    } else System.out.print("- ");
                }
                cont++;
            }
            System.out.println();
        }
    }
    
    public static boolean esPosible (int x, int y) {
        if (x < y) {
            return true;
        } else return false;
    }
    
    public static int cantidadDeSaltos (int x, int y) {
        int cont = 0;
        
        for(int i = x; i < y; i++) {
            cont++;
        }
        
        return cont;
    }
}