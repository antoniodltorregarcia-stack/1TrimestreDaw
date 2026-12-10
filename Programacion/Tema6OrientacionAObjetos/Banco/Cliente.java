
/**
 * Write a description of class Cliente here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Cliente {
    private String dni;
    private String nombre;
    private double sueldo;
    private int edad;
    private int password;
    
    public Cliente(String dni, String nombre, double sueldo, int edad, int password) {
        this.dni = dni;
        this.nombre = nombre;
        this.sueldo = sueldo;
        this.edad = edad;
        this.password = password;
    }
    
    public String getDni() {
        return dni;
    }
    
    public void setDni(String dni) {
        this.dni = dni;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public double getSueldo() {
        return sueldo;
    }
    
    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
    
    public int getEdad() {
        return edad;
    }
    
    public void setEdad(){
        this.edad = edad;
    }
    
    public int getPassword() {
        return password;
    }
    
    public void setPassword(){
        this.password = password;
    }
}