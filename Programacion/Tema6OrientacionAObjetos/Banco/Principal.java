import java.util.Scanner;

/**
 * Write a description of class Principal here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Principal {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        
        Cliente [] listaClientes = new Cliente [0];
        
        int menu1 = 0;
        int menu2 = 0;
        int password = 1234;
        
        do {
            System.out.println("1. Menu de Trabajador");
            System.out.println("2. Menu de Cliente");
            System.out.println("0. Cerrar Programa");
            menu1 = Funcion.leerInt(sc, "Introduce la opcion");
            refrescarPantalla();
            switch(menu1) {
                case 1:
                    int intento = Funcion.leerInt(sc, "Introduce la contraseña de trabajador");
                    refrescarPantalla();
                    if (intento == password) {
                        do {
                            System.out.println("1. Mostrar listado de Clientes");
                            System.out.println("2. Dar de Alta a un Cliente");
                            System.out.println("3. Dar de Baja a un Cliente");
                            System.out.println("0. Volver al menu inicial");
                            menu2 = Funcion.leerInt(sc, "Introduce la opcion");
                            refrescarPantalla();
                            
                            switch(menu2) {
                                case 1:
                                    mostrarClientes(listaClientes);
                                    break;
                                case 2:
                                    Cliente c = registrarCliente(sc);
                                    listaClientes = agregarCliente(listaClientes,c);
                                    break;
                                case 3:
                                    String buscador = Funcion.leerString(sc, "Introduce el dni del cliente a Eliminar");
                                    listaClientes = eliminarCliente(listaClientes,buscador);
                                    break;
                                case 0:
                                    break;
                                default:
                                    System.out.println("Opción no válida");
                                    break;
                            }
                        } while(menu2 != 0);
                        break;
                    }
                    System.out.println("Contraseña incorrecta");
                    System.out.println();
                    break;
                case 2:
                    
                    break;
                default:
                    System.out.println("Opcion no válida");
                    break;
                case 0:
                    System.out.println("Cerrando Programa...");
            }
        } while(menu1 != 0);
    }
    
     public static void refrescarPantalla() {
        System.out.print("\f");
        System.out.flush();
    }
    
    public static void mostrarClientes (Cliente listaClientes []) {
        for(int i = 0; i < listaClientes.length; i++) {
            Cliente c = listaClientes [i];
            System.out.println();
            System.out.println("Datos del Cliente " + (i+1));
            System.out.println("DNI: " + c.getDni());
            System.out.println("Nombre: " + c.getNombre());
            System.out.println("Sueldo: " + c.getSueldo());
            System.out.println("Edad: " + c.getEdad());
            System.out.println("Contraseña: " + c.getPassword());
            System.out.println();
        }
    }
    
    public static Cliente registrarCliente (Scanner sc) {
        String dni = Funcion.leerString(sc, "Introduce el dni");
        String nombre = Funcion.leerString(sc, "Introduce el nombre completo");
        double sueldo = Funcion.leerDouble(sc, "Introduce el saldo");
        int edad = Funcion.leerInt(sc, "Introduce la edad");
        int password = Funcion.leerInt(sc, "Introduce la contraseña");
        
        Cliente c = new Cliente (dni,nombre,sueldo, edad, password);
        
        return c;
    }
    
    public static Cliente [] agregarCliente (Cliente listaClientes[], Cliente c) {
        Cliente nuevaLista[] = new Cliente [listaClientes.length + 1];
        
        for(int i = 0; i < listaClientes.length; i++) {
            nuevaLista[i] = listaClientes[i];
        }
        
        nuevaLista[nuevaLista.length - 1] = c;
        
        return nuevaLista;
    }
    
    public static Cliente [] eliminarCliente (Cliente listaClientes[], String buscador) {
        
        Cliente nuevaLista[] = new Cliente [listaClientes.length - 1];
        int posicion = -1;
        
        for (int i = 0; i < listaClientes.length; i++) {
            if (listaClientes[i].getDni().equalsIgnoreCase(buscador)) {
                posicion = i;
            }
        }
        
        if(posicion == -1) {
            System.out.println("No existe este cliente");
            return listaClientes;
        } else {
            int cont = 0;
            for(int i = 0; i < listaClientes.length; i++) {
                if (i != posicion) {
                    nuevaLista[cont] = listaClientes[i];
                    cont++;
                }
            }
            System.out.println("Cliente eliminado");
            return nuevaLista;
        }
    }
}