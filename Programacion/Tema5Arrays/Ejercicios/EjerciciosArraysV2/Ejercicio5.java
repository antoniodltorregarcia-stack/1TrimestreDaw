import java.util.Scanner;

/**
 * Debes desarrollar una aplicación que ayude a gestionar las notas de un centro educativo. Los alumnos se organizan en grupos
 * compuestos por 5 personas. Leer las notas (números enteros) del primer, segundo y tercer trimestre de un grupo.
 * Debes mostrar al final la nota media del grupo en cada trimestre y la media del alumno que se encuentra en una posición dada
 * (que el usuario introduce por teclado).
 * 
 * @author (Tony) 
 * @version (5.15.V2)
 */
public class Ejercicio5 {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        
        int t [] = new int [0];
        t = rellenarDatos(sc,t);
        mostrarNotasDeUnGrupo(sc,t);
        System.out.println("Media del grupo: " + mediaGrupo(sc,t));
    }
    
    public static int [] rellenarDatos (Scanner sc, int t[]) {
        int nota = 0;
        int cont = 0;
        int trimestre = 1;
        int nAlumno = 1;
        int grupo = 1;
        
        do {
            if (trimestre == 1) {
                nota = Funcion.leerInt(sc, "Introduce la nota del Alumno " + nAlumno + " en el Primer Trimestre");
            } else if (trimestre == 2) {
                nota = Funcion.leerInt(sc, "Introduce la nota del Alumno " + nAlumno + " en el Segundo Trimestre");
            } else if (trimestre == 3) {
                nota = Funcion.leerInt(sc, "Introduce la nota del Alumno " + nAlumno + " en el Tercer Trimestre");
            }
             
            if (nota != -1) {
                t = aumentarTamañoArray(t);
                t[cont] = nota;
                cont++;
                if (trimestre == 3) {
                    trimestre = 1;
                    nAlumno++;
                } else trimestre++;
                
                if (nAlumno == 6) {
                    System.out.println();
                    System.out.println();
                    System.out.println("Grupo " + grupo + " finalizado... (-1 para finalizar)");
                    nAlumno = 1;
                    grupo++;
                }
            }
        } while (nota != -1);
        
        return t;
    }
    
    public static int [] aumentarTamañoArray (int t[]) {
        int t2 [] = new int [t.length + 1];
        
        for(int i = 0; i < t.length; i++) {
            t2[i] = t[i];
        }
        
        return t2;
    }
    
    public static void mostrarNotasDeUnGrupo(Scanner sc, int t[]) {
        System.out.println("Numero de grupos: " + t.length / 15);
        int grupo = Funcion.leerInt(sc, "Seleccione un grupo");
        
        int limite = grupo * 15;
        int posicion = limite - 15;
        int nAlumno = 1;
        int trim = 1;
        
        for(int i = posicion; i < limite; i++) {
            if(trim == 4) {
                trim = 1;
                nAlumno++;
                System.out.println();
            }
            System.out.println("Alumno nº " + nAlumno + " Nota del " + trim +  " Trimestre: " + t[i]);
            trim++;
        }
        System.out.println();
    }
    
    public static int mediaGrupo (Scanner sc, int t[]) {
        System.out.println("Numero de grupos: " + t.length / 15);
        int grupo = Funcion.leerInt(sc, "Seleccione un grupo");
        System.out.println();
        
        int limite = grupo * 15;
        int posicion = limite - 15;
        int total = 0;
        
        for(int i = posicion; i < limite; i++) {
            total += t[i];
        }
        
        return total / 15;
    }
}