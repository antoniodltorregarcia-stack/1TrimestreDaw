package View;
import java.util.Scanner;
import Controller.*;


/**
 * Write a description of class Main here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Main {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        
        do {
            System.out.println("PARKING MUNICIPAL - CONTROL DE VEHICULOS");
            System.out.println("1. Registrar entrada de vehiculo");
            System.out.println("2. Registrar salida de vehiculo (matricula) ");
            System.out.println("3. Mostrar lista de vehiculos estacionados (todos)");
            System.out.println("4. Calcular tarifa (matricula y minutos)");
            System.out.println("0. Salir");
            opcion = Funcion.leerInt(sc, "Introduce una opción");
            
            switch(opcion) {
                case 0:
                    System.out.println("Saliendo...");
                    break;
                case 1:
                    //Registrar vehiculos
                    break;
                case 2:
                    //Eliminar vehiculos
                    break;
                case 3:
                    //mostrar todos
                    break;
                case 4:
                    //calcular tarifa
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcion != 0);
    }
}