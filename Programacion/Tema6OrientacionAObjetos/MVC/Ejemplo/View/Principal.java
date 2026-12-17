package View;
import Model.*;
import Controller.Funcion;
import java.util.Scanner;

/**
 * Write a description of class Principal here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Principal {
    
    
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        
        Hotel h = crearHotel(sc);
        mostrarHotel(h);
        
        Cliente listaClientes [] = new Cliente [0];
        
        int opcion = 0;
        
        do {
            System.out.println("1. Mostrar lista de clientes");
            System.out.println("2. Crear un nuevo cliente");
            System.out.println("3. Eliminar un cliente existente");
            System.out.println("4. Listado de Clientes con Promocion (+65 años)");
            System.out.println("0. Cerrar programa");
            opcion = Funcion.leerInt(sc, "Introduce la opción");
            
            switch (opcion) {
                    case 1:
                        mostrarClientes(listaClientes);
                        break;
                    case 2:
                        Cliente c = crearCliente(sc);
                        listaClientes = agregarClientes(listaClientes,c);
                        break;
                    case 3:
                        String dniEliminar = Funcion.leerString(sc, "Introduce el dni del cliente a Eliminar");
                        listaClientes = eliminarClientes(listaClientes, dniEliminar);
                        break;
                    case 4:
                        mostrarClientesDescuento(listaClientes);
                        break;
                    case 0:
                        System.out.println("Cerrando Programa");
                        break;
                    default:
                        System.out.println("Opción no valida");
                        break;
            }
            System.out.println();
        } while (opcion != 0);
    }
    
    //Todo esto iria en Hotel
    public static Hotel crearHotel(Scanner sc) {
        String descripcion = Funcion.leerString(sc, "Introduce la descripcion");
        String nombre = Funcion.leerString(sc, "Introduce el nombre");
        int direcPostal = Funcion.leerInt(sc, "Introduce el codigo postal");
        String telefono = Funcion.leerString(sc, "Introduce el telefono");
        String email = Funcion.leerString(sc, "Introduce el email");
                
        Hotel h = new Hotel (descripcion,nombre,direcPostal,telefono,email);
        return h;
    }
    
    public static void mostrarHotel(Hotel h) {
        System.out.println("Datos del Hotel");
        System.out.println("Descripcion: " + h.getDescripcion());
        System.out.println("Nombre: " + h.getNombre());
        System.out.println("Dirección Postal: " + h.getDirecPostal());
        System.out.println("telefono: " + h.getTelefono());
        System.out.println("email: " + h.getEmail());
    }
    
    //Todo esto iria en Cliente
    public static Cliente crearCliente(Scanner sc) {
        String dni = Funcion.leerString(sc, "Introduce el dni");
        String nombre = Funcion.leerString(sc, "Introduce el nombre");
        String apellidos = Funcion.leerString(sc, "Introduce los apellidos");
        String direccion = Funcion.leerString(sc, "Introduce la direccion");
        String email = Funcion.leerString(sc, "Introduce el email");
        String telefono = Funcion.leerString(sc, "Introduce el telefono");
        int edad = Funcion.leerInt(sc, "Introduce la edad (numero --> 23)");
        int fechaNacimiento = Funcion.leerInt(sc, "Introduce la fecha de nacimiento (numero --> 12031998)");
        
        Cliente c = new Cliente (dni,nombre,apellidos,direccion,email,telefono,edad,fechaNacimiento);
        
        return c;
    }
    
    public static Cliente[] agregarClientes(Cliente [] listaClientes, Cliente nuevoCliente) {
        Cliente [] nuevaLista = new Cliente [listaClientes.length + 1];
        
        for(int i = 0; i < listaClientes.length; i++) {
            nuevaLista[i] = listaClientes[i];
        }
        
        nuevaLista[nuevaLista.length - 1] = nuevoCliente;
        
        return nuevaLista;
    }
    
    public static Cliente[] eliminarClientes(Cliente [] listaClientes , String dniEliminar) {
        int clienteAEliminar = -1;
        
        for(int i = 0; i < listaClientes.length; i++) {
            if (listaClientes[i].getDni().equalsIgnoreCase(dniEliminar)) {
                clienteAEliminar = i;
            }
        }
        
        if(clienteAEliminar == -1) {
            System.out.println("Este cliente no existe");
            return listaClientes;
        }
        
        Cliente [] nuevaLista = new Cliente [listaClientes.length - 1];
        int cont = 0;
        
        for(int i = 0; i < listaClientes.length; i++) {
            if (i != clienteAEliminar) {
                nuevaLista[cont] = listaClientes[i];
                cont++;
            }
        }
        System.out.println("Cliente eliminado correctamente");
        return nuevaLista;
    }
    
    public static void mostrarClientesDescuento(Cliente[] listaClientes) {
        for(int i = 0; i < listaClientes.length; i++) {
            Cliente c = listaClientes[i]; //Llamamo a la lista
            
            if(listaClientes[i].getEdad() >= 65) {
                System.out.println();
                System.out.println("Datos del cliente " + (i+1));
                System.out.println("DNI " + c.getDni());
                System.out.println("Nombre " + c.getNombre());
                System.out.println("Apellidos " + c.getApellidos());
                System.out.println("direccion " + c.getDireccion());
                System.out.println("Email " + c.getEmail());
                System.out.println("Telefono " + c.getTelefono());
                System.out.println("Edad " + c.getEdad());
                System.out.println("Fecha de Nacimiento " + c.getFechaNacimiento());
                System.out.println();
            }
            
        }
    }
    
    public static void mostrarClientes(Cliente[] listaClientes) {
        for(int i = 0; i < listaClientes.length; i++) {
            Cliente c = listaClientes[i]; //Llamamo a la lista
            System.out.println();
            System.out.println("Datos del cliente " + (i+1));
            System.out.println("DNI " + c.getDni());
            System.out.println("Nombre " + c.getNombre());
            System.out.println("Apellidos " + c.getApellidos());
            System.out.println("direccion " + c.getDireccion());
            System.out.println("Email " + c.getEmail());
            System.out.println("Telefono " + c.getTelefono());
            System.out.println("Edad " + c.getEdad());
            System.out.println("Fecha de Nacimiento " + c.getFechaNacimiento());
            System.out.println();
        }
    }

}
