import java.util.Scanner;

/**
 * Diseña una aplicación para gestionar la llegada a meta de los participantes de una carrera.
 * Cada uno de ellos dispone de un dorsal (un número entero) que los identifica. En la aplicación se introduce el número de dorsal
 * de cada corredor cuando este llega a la meta. Para indicar que la carrera ha finalizado (han llegado todos los corredores a la meta),
 * se introduce como dorsal el número -1. 
 * 
 * A continuación, la aplicación solicita información extra de los corredores. En primer lugar,
 * se introducen los dorsales de todos los corredores menores de edad;para premiarlos por su esfuerzo se les avanza un puesto en el
 * ranking general de la carrera, es decir, es como si hubieran adelantado al corredor que llevaban delante. En Segundo lugar,
 * se introducen los dorsales de los corredores que han dado positivo en el test antidopaje, lo que provoca su expulsión inmediata.
 * 
 * Para finalizar, se introducen los dorsales de los corredores que no han pagado su inscripción en la carrera,
 * lo que provoca que se releguen a los últimos puestos del ranking general. La aplicación debe mostrar los dorsales de los corredores
 * que han conseguido las medallas de oro, plata y bronce. 
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Ejercicio9 {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        
        int dorsales [] = new int [0];
        
        int dorsal = 0;
        
        do {
            if (dorsal != -1) {
                dorsal = Funcion.leerInt(sc, "Introduce el dorsal del corredor que ha llegado a la meta (-1 finaliza)");
                dorsales = agregarCorredor(dorsales,dorsal);
            }
        } while (dorsal != -1);
        
        pintarArray(dorsales);
        
        System.out.println("Dorsales de menores de Edad");
        
        do {
            if (dorsal != -1) {
                dorsal = Funcion.leerInt(sc, "Introduce el dorsal del menor (-1 finaliza)");
                dorsales = adelantarMenores(dorsales,dorsal);
            }
        } while(dorsal != -1);
        
        System.out.println("Dorsales de Dopados");
        
        do {
            if (dorsal != -1) {
                dorsal = Funcion.leerInt(sc, "Introduce el dorsal del dopado (-1 finaliza)");
                dorsales = eliminarDopados(dorsales,dorsal);
            }
        } while(dorsal != -1);
        
        System.out.println("Dorsales de Morosos");
        
        do {
            if (dorsal != -1) {
                dorsal = Funcion.leerInt(sc, "Introduce el dorsal del moroso (-1 finaliza)");
                dorsales = atrasarMorosos(dorsales,dorsal);
            }
        } while(dorsal != -1);
        
        System.out.println("Resultado Final");
        pintarArray(dorsales);
    }
    
    public static void pintarArray(int dorsales[]) {
        for (int i = 0; i < dorsales.length; i++) {
            if (i == 0) {
                System.out.println("Oro: " + dorsales[i] + " ");
            } else if (i == 1) {
                System.out.println("Plata: " + dorsales[i] + " ");
            } else if (i == 2) {
                System.out.println("Bronce: " + dorsales[i] + " ");
            } else System.out.print(dorsales[i] + " ");
        }
    }
    
    public static int [] agregarCorredor(int dorsales[], int dorsal) {
        
        int nuevaLista [] = new int [dorsales.length + 1];
        
        for (int i = 0; i < dorsales.length; i++) {
            nuevaLista[i] = dorsales[i];
        }
        
        nuevaLista[nuevaLista.length - 1] = dorsal;
        
        return nuevaLista;
    }
    
    public static int [] adelantarMenores (int dorsales[], int dorsal) {
        int posicion = -1;
        
        for(int i = 0; i < dorsales.length; i++) {
            if (dorsal == dorsales[i]) {
                posicion = i;
            }
        }
        
        if (posicion == -1) {
            System.out.println("El corredor no existe");
            return dorsales;
        } else if (posicion == 0) {
            System.out.println("El corredor ya está el primero");
            return dorsales;
        } else {
            int aux = dorsales[posicion - 1];
            dorsales[posicion - 1] = dorsal;
            dorsales[posicion] = aux;
            
            return dorsales;
        }
    }
    
    public static int [] eliminarDopados (int dorsales[], int dorsal) {
        int posicion = -1;
        
        for(int i = 0; i < dorsales.length; i++) {
            if (dorsal == dorsales[i]) {
                posicion = i;
            }
        }
        
        if (posicion == -1) {
            System.out.println("El corredor no existe");
            return dorsales;
        } else {
            int nuevaLista [] = new int [dorsales.length - 1];
            int cont = 0;
            for (int i = 0; i < dorsales.length; i++) {
                if (dorsales[i] != dorsal) {
                    nuevaLista[i] = dorsales[i];
                    cont++;
                }
            }
            return nuevaLista;
        }
    }
    
    public static int [] atrasarMorosos (int dorsales[], int dorsal) {
        int posicion = -1;
        
        for(int i = 0; i < dorsales.length; i++) {
            if (dorsal == dorsales[i]) {
                posicion = i;
            }
        }
        
        if (posicion == -1) {
            System.out.println("El corredor no existe");
            return dorsales;
        } else {
            for(int i = dorsal; i < dorsales.length - 1; i++) {
                int aux = dorsales[i + 1];
                dorsales[i + 1] = dorsal;
                dorsales[i] = aux;
            }
            return dorsales;
        }
    }
}