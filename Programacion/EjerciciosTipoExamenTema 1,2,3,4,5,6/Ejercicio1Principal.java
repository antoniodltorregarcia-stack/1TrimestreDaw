import java.util.Scanner;

/**
 * Ejercicio 1. Proyecto “Carrera popular”. Tenemos un proyecto donde necesitamos implementar un prototipo.
 * 
 * Se trata de un sistema de control de inscripciones de personas en una carrera popular urbana. La carrera tendrá como máximo 100 participantes.
 * Un participante puede inscribirse en la carrera dando su dni, el nombre y apellidos, fecha de nacimiento (en formato texto “DD/MM/AAAA”), email
 * y teléfono, siempre que tengamos inscripciones disponibles (tengamos menos de 100 inscritos en el momento de la inscripción), siendo el dorsal
 * de esa persona inscrita el índice de ocupación en el array que usaremos para la inscripción + 1. Es decir, si una persona está en el array en
 * el índice 10, si dorsal es el 11.
 * 
 * Tareas a realizar ejercicio 1 (Java):
 * 
 * 1. La aplicación tendrá como interfaz base el menú que tenga las opciones:
 * 
 * CARRERAS URBANAS
 * 
 * Sistema de control de participantes:
 * Inscribir participante.
 * Borrar participante (por DNI)
 * Mostrar lista participantes (todos los datos + dorsal)
 * (o cualquier otra tecla) Salir
 * 
 * 2. Realizar el proyecto incluyendo el menú en una clase Principal con método main, programar a su vez una clase “Participante”.
 * La gestión de las inscripciones se realizará sobre un array de “Participantes”. 
 * 
 * @author (Tony) 
 * @version (Ejercicio1.TipoExamen)
 */
public class Ejercicio1Principal {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        
        Participante [] listaParticipantes = new Participante [0];
        
        int opcion = 0;
        
        do {
            System.out.println();
            System.out.println("CARRERAS URBANAS");
            
            System.out.println("Sistema de control de participantes:");
            System.out.println("1. Inscribir participante.");
            System.out.println("2. Borrar participante (por DNI)");
            System.out.println("3. Mostrar lista participantes (todos los datos + dorsal)");
            System.out.println("(0 o cualquier otra tecla) Salir");
            
            opcion = Funcion.leerInt(sc, "Introduce la opcion");
            
            switch (opcion) {
                default:
                    System.out.println("Saliendo...");
                    opcion = 0;
                    break;
                case 1:
                    Participante p = inscribirParticipante(sc);
                    listaParticipantes = agregarParticipante(listaParticipantes, p);
                    break;
                case 2:
                    String clave = Funcion.leerString(sc, "Introduce el dni a eliminar");
                    listaParticipantes = eliminarParticipante(listaParticipantes, clave);
                    break;
                case 3:
                    mostrarListaParticipantes(listaParticipantes);
                    break;
            }
        } while (opcion != 0);
    }
    
    public static Participante inscribirParticipante (Scanner sc) {
        String dni = Funcion.leerString(sc, "Introduce el dni");
        String nombre = Funcion.leerString(sc, "Introduce el nombre");
        String apellidos = Funcion.leerString(sc, "Introduce los apellidos");
        String fechaNacimiento = Funcion.leerString(sc, "Introduce la fecha de nacimiento");
        String email = Funcion.leerString(sc, "Introduce el email");
        String telefono = Funcion.leerString(sc, "Introduce el telefono");
        
        Participante p = new Participante(dni,nombre,apellidos,fechaNacimiento,email,telefono);
        
        return p;
    }
    
    public static Participante [] agregarParticipante (Participante listaParticipantes [], Participante p) {
        if (listaParticipantes.length == 100) {
            System.out.println("Limite de participantes alcanzado");
            return listaParticipantes;
        }
        Participante nuevaLista [] = new Participante [listaParticipantes.length+ 1];
        
        for(int i = 0; i < listaParticipantes.length; i++) {
            nuevaLista[i] = listaParticipantes[i];
        }
        
        nuevaLista [nuevaLista.length - 1] = p;
        
        return nuevaLista;
    }
    
    public static Participante [] eliminarParticipante (Participante listaParticipantes [], String clave) {
        int posicion = -1;
        
        for(int i = 0; i < listaParticipantes.length; i++) {
            if(listaParticipantes[i].getDni().equalsIgnoreCase(clave)) {
                posicion = i;
            }
        }
        
        if (posicion == -1) {
            System.out.println("Participante no existente");
            return listaParticipantes;
        } else {
            Participante nuevaLista [] = new Participante [listaParticipantes.length - 1];
            int cont = 0;
            
            for(int i = 0; i < listaParticipantes.length; i++) {
                if (i != posicion) {
                    nuevaLista[cont] = listaParticipantes[i];
                    cont++;
                }
            }
            System.out.println("Participante eliminado");
            return nuevaLista;
        }
    }
    
    public static void mostrarListaParticipantes (Participante listaParticipantes []) {
        if (listaParticipantes.length == 0) {
            System.out.println("Todavia no exiten participantes");
        } else {
            for(int i = 0; i < listaParticipantes.length; i++) {
                Participante p = listaParticipantes [i];
                
                System.out.println();
                System.out.println("Participante nº: " + (i+1));
                System.out.println("DNI: " + p.getDni());
                System.out.println("Nombre: " + p.getNombre());
                System.out.println("Apellidos: " + p.getApellidos());
                System.out.println("Fecha de Nacimiento: " + p.getFechaNacimiento());
                System.out.println("Email: " + p.getEmail());
                System.out.println("Telefono: " + p.getTelefono());
                System.out.println();
            }
        }
        
        
    }
}