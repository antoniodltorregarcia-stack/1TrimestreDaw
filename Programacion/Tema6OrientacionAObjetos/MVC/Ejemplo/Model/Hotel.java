package Model;


/**
 * Write a description of class Hotel here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Hotel {
    private String descripcion;
    private String nombre;
    private int direcPostal;
    private String telefono;
    private String email;
    
    public Hotel (String descripcion, String nombre, int direcPostal, String telefono, String email) {
        this.descripcion = descripcion;
        this.nombre = nombre;
        this.direcPostal = direcPostal;
        this.telefono = telefono;
        this.email = email;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public int getDirecPostal() {
        return direcPostal;
    }
    
    public void setDirecPostal() {
        this.direcPostal = direcPostal;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
}
