
/**
 * Write a description of class Tablero here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Tablero {
    public static void pintarTablero(int mapa[][], int filas, int columnas) {
        for(int i = 0; i < filas; i++) {
            for(int j = 0; j < columnas; j++) {
                if (mapa[i][j] == 0) {
                    System.out.print(" - ");
                } else {
                    System.out.print(" ■ ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
    
    public static void refrescarPantalla() {
        System.out.print("\f");
        System.out.flush();
    }
}