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
        
        int opcion = 0;
        Vehiculo plazasOcupadas[] = new Vehiculo [0];
        
        do {
            System.out.println("PARKING MUNICIPAL");
            System.out.println("1. Registrar entrada de vehiculo");
            System.out.println("2. Registrar salida de vehiculo(matricula)");
            System.out.println("3. Mostrar lista de vehiculos aparcados");
            System.out.println("4. Calcular Tarifa");
            System.out.println("0. Salir");
            opcion = Funcion.leerInt(sc, "Introduce la opcion");
            
            switch(opcion) {
                case 1:
                    Vehiculo nuevoVehiculo = registrarVehiculo(sc, plazasOcupadas);
                    plazasOcupadas = agregarCoches(plazasOcupadas, nuevoVehiculo);
                    break;
                case 2:
                    String matriculaRetirar = Funcion.leerString(sc, "Introduce la matricula a buscar");
                    plazasOcupadas = eliminarCoches (plazasOcupadas,matriculaRetirar);
                    break;
                case 3:
                    mostrarVehiculos(plazasOcupadas);
                    break;
                case 4:
                    int minutes = Funcion.leerInt(sc, "Introduce los minutos que estuvo dentro el vehiculo");
                    float dinero = getPayment(minutes);
                    String matriculaBuscar = Funcion.leerString(sc, "Introduce la matricula a buscar");
                    mostrarVehiculo(plazasOcupadas,matriculaBuscar);
                    System.out.println("Precio del estacionamiento: " + dinero);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
                    
            }
        } while (opcion != 0);
        System.out.println("Cerrando Programa...");
    }
    
    public static Vehiculo registrarVehiculo (Scanner sc, Vehiculo plazasOcupadas[] ) {
         String matricula = "";
         boolean existente = false;
         
         do {
             matricula = Funcion.leerString(sc, "Introduce la matricula");
             for(int i = 0; i < plazasOcupadas.length; i++) {
                 if (plazasOcupadas[i].getMatricula().equalsIgnoreCase(matricula)) {
                     System.out.println("Matricula ya existente pruebe de nuevo");
                     existente = true;
                 }
             }
         } while (existente == true);
         
         String marca = Funcion.leerString(sc, "Introduce la marca");
         String modelo = Funcion.leerString(sc, "Introduce el modelo");
         byte dia = Funcion.leerByte(sc, "Introduce el dia");
         byte mes = Funcion.leerByte(sc, "Introduce el mes");
         int anio = Funcion.leerInt(sc, "Introduce el año");
         byte horaEntrada = Funcion.leerByte(sc, "Introduce la hora de entrada");
         byte minutoEntrada = Funcion.leerByte(sc, "Introduce el minuto de entrada");
         
         Vehiculo v = new Vehiculo (matricula,marca,modelo,dia,mes,anio,horaEntrada,minutoEntrada);
         
         return v;
    }
    
    public static Vehiculo[] agregarCoches (Vehiculo [] plazasOcupadas, Vehiculo nuevoVehiculo) {
        if (plazasOcupadas.length == 50) {
            System.out.println("Parking Completo");
            return plazasOcupadas;
        }
        
        Vehiculo [] t = new Vehiculo [plazasOcupadas.length + 1];
        
        for(int i = 0; i < plazasOcupadas.length; i++) {
            t[i] = plazasOcupadas[i];
        }
        
        t[t.length - 1] = nuevoVehiculo;
        
        return t;
    }
    
    public static Vehiculo [] eliminarCoches (Vehiculo [] plazasOcupadas, String matriculaRetirar) {
        int vehiculoEliminar = -1;
        
        for(int i = 0; i < plazasOcupadas.length; i++) {
            if (plazasOcupadas[i].getMatricula().equalsIgnoreCase(matriculaRetirar)) {
                vehiculoEliminar = i;
            }
        }
        
        if (vehiculoEliminar == -1) {
            System.out.println("Este vehiculo no existe");
            return plazasOcupadas;
        }
        
        Vehiculo [] t = new Vehiculo [plazasOcupadas.length - 1];
        int cont = 0;
        
        for(int i = 0; i < plazasOcupadas.length; i++) {
            if (i != vehiculoEliminar) {
                t[cont] = plazasOcupadas[i];
                cont++;
            }
        }
        System.out.println("Vehiculo eliminado correctamente");
        return t;
    }
    
    public static void mostrarVehiculos(Vehiculo[] plazasOcupadas) {
        if (plazasOcupadas.length == 0) {
            System.out.println("No existen vehiculos");
        } else {
            for(int i = 0; i < plazasOcupadas.length; i++) {
                Vehiculo v = plazasOcupadas[i]; 
                System.out.println();
                
                System.out.println("Matricula " + v.getMatricula());
                System.out.println("Marca " + v.getMarca());
                System.out.println("Modelo " + v.getModelo());
                System.out.println("Dia " + v.getDia());
                System.out.println("Mes " + v.getMes());
                System.out.println("Año " + v.getAnio());
                System.out.println("Hora de entrada " + v.getHoraEntrada());
                System.out.println("Minuto de salida " + v.getMinutoEntrada());
                System.out.println();
            }
        }
    }
    
    public static void mostrarVehiculo (Vehiculo [] plazasOcupadas, String matriculaBuscar) {
        if (plazasOcupadas.length == 0) {
            System.out.println("No existen vehiculos");
        } else {
            for(int i = 0; i < plazasOcupadas.length; i++) {
                if(plazasOcupadas[i].getMatricula().equalsIgnoreCase(matriculaBuscar)) {
                    Vehiculo v = plazasOcupadas[i]; 
                    System.out.println();
                    
                    System.out.println("Matricula " + v.getMatricula());
                    System.out.println("Marca " + v.getMarca());
                    System.out.println("Modelo " + v.getModelo());
                    System.out.println("Dia " + v.getDia());
                    System.out.println("Mes " + v.getMes());
                    System.out.println("Año " + v.getAnio());
                    System.out.println("Hora de entrada " + v.getHoraEntrada());
                    System.out.println("Minuto de salida " + v.getMinutoEntrada());
                    System.out.println();
                }
            }
        }
    }
    
    public static float getPayment(int minutes) {
        float precio = 0;
        
        do {
            if (minutes <= 0) {
                break;
            }
            
            if (minutes >= 1440) {
                precio += 20;
                minutes -= 1440;
            } else if (minutes >= 60) {
                precio += 2;
                minutes -= 60;
            } else {
                precio += 0.04;
                minutes -= 1;
            }
        } while (minutes != 0);
        
        return precio;
    }
}