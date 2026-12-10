import java.util.Scanner;

public class Ejercicio3 {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        
        int semilla = 0;
        int alto = 0;
        
        do {
            semilla = Funcion.leerInt(sc,"Introduce la semilla");
            alto = Funcion.leerInt(sc,"Introduce el alto");
            
            if (alto < 1) {
                System.out.println("Programa finalizado");
                break;
            }
            
            String matriz = pintarResultado(semilla,alto);
            System.out.println(matriz);
        } while (alto > 0);
    }
    
    public static String pintarResultado (int semilla, int alto) {
        String resultado = "";
        
        int nSemilla = semilla;  
        
        for(int i = 1; i <= alto; i++) {
            resultado = resultado + i + " " +  nSemilla + " " + i;
            
            if (i < alto) {
                resultado = resultado + "\n";
            }
            
            nSemilla = nSemilla + i + i;
        }
        
        return resultado;
    }
}