import java.util.Scanner;

/**
 * Write a description of class Parking here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Parking {
    private String nombre;
    private String codigo;
    private String direccion;
    
    public Parking (String nombre, String codigo, String direccion) {
        Scanner sc = new Scanner(System.in);
        this.nombre=nombre;
        this.codigo=codigo;
        this.direccion=direccion;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre=nombre;
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        this.codigo=codigo;
    }
    
    public String getDireccion() {
        return direccion;
    }
    
    public void setDireccion(String direccion) {
        this.direccion=direccion;
    }
}