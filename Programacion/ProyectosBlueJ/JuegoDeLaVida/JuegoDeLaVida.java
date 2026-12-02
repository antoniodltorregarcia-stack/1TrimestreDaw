
/**
 * Write a description of class JuegoDeLaVida here.
 * 
 * @author (Tony) 
 * @version (BlueJ.V1)
 */
public class JuegoDeLaVida {
    public static void main (String[]args) throws InterruptedException {
        int filas = 50;
        int columnas = 50;
        int nGeneraciones = 500;
        int generacion = 0;
        
        int mapa[][] = new int [filas][columnas];
        System.out.println("Generacion nº: " + generacion);
        mapa = primeraGeneracion(mapa,filas,columnas);
        pintarTablero(mapa,filas,columnas);
        
        for(int i = 0; i < nGeneraciones; i++) {
            generacion++;
            mapa = siguienteGeneracion(mapa,filas,columnas);
            System.out.println("Generacion nº: " + generacion);
            pintarTablero(mapa,filas,columnas);
            Thread.sleep(300);
            refrescarPantalla();
        }
    }
    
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
    
    public static int [][] primeraGeneracion(int mapa[][], int filas, int columnas) {
        for(int i = 0; i < filas; i++) {
            for(int j = 0; j < columnas; j++) {
                int Random = (int)(Math.random() * 100 + 1);
                if (Random > 70) {
                    mapa[i][j] = 1;
                } else {
                    mapa[i][j] = 0;
                }
            }
        }
        
        return mapa;
    }
    
    public static int [][] siguienteGeneracion(int mapa[][], int filas, int columnas) {
        int mapa2 [][] = new int [filas][columnas];
        
        for(int i = 0; i < filas; i++) {
            for(int j = 0; j < columnas; j++) {
                int vivir = 0;
                
                if (i > 0 && j > 0 && mapa[i - 1][j - 1] == 1) {
                   vivir++; 
                } // Arriba-Izquierda
                
                if (i > 0 && mapa[i - 1][j] == 1) { 
                    vivir++; 
                } // Arriba        
                
                if (i > 0 && j < columnas - 1 && mapa[i - 1][j + 1] == 1) {
                    vivir++;
                } // Arriba-Derecha
                
                if (j > 0 && mapa[i][j - 1] == 1) {
                    vivir++;
                } // Izquierda
                
                if (j < columnas - 1 && mapa[i][j + 1] == 1) {
                    vivir++;
                } // Derecha
                
                if (i < filas - 1 && j > 0 && mapa[i + 1][j - 1] == 1) {
                   vivir++; 
                } // Abajo-Izquierda
                
                if (i < filas - 1 && mapa[i + 1][j] == 1) {
                   vivir++; 
                } // Abajo
                
                if (i < filas - 1 && j < columnas - 1 && mapa[i + 1][j + 1] == 1) {
                  vivir++;  
                } // Abajo-Derecha


                if (mapa[i][j] == 0 && vivir == 3) {
                    mapa2[i][j] = 1;
                } else if (mapa[i][j] == 1 && vivir > 3 || vivir < 1) {
                    mapa2[i][j] = 0;
                } else if (mapa[i][j] == 1 && vivir == 2 || vivir == 3) {
                    mapa2[i][j] = 1;
                }
            }
        }
        
        return mapa2;
    }
    
    public static void refrescarPantalla() {
        System.out.print("\f");
        System.out.flush();
    }
}