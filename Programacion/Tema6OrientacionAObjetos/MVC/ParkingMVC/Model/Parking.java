package Model;


/**
 * Write a description of class Parking here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Parking {
    private static Parking [] plazas = new Parking [50]; //50 plazas disponibles
    private String nombre;
    private String codigo;
    private String direccion;
    
    public Parking (String nombre, String codigo, String direccion) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.direccion = direccion;
        
        Parking miParking = new Parking ("Parking Los Rubios", "29738AJ", "Los rubios nº34");
    }
    
    
}