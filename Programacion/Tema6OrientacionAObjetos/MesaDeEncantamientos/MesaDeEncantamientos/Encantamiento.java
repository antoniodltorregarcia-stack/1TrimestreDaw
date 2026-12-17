
/**
 * Write a description of class Encantamiento here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Encantamiento {
    private String nombre;
    private int nivelMax;
    private String tipoCompatible; // "GLOBAL", "ESPADA", "HERRAMIENTA", "ARMADURA", "ARCO"

    private static Encantamiento[] catalogo;

    public Encantamiento(String nombre, int nivelMax, String tipoCompatible) {
        this.nombre = nombre;
        this.nivelMax = nivelMax;
        this.tipoCompatible = tipoCompatible;
    }

    public static void inicializarCatalogo() {
        catalogo = new Encantamiento[] {
            new Encantamiento("Irrompibilidad", 3, "GLOBAL"),
            new Encantamiento("Filo", 5, "ESPADA"),
            new Encantamiento("Aspecto igneo", 2, "ESPADA"),
            new Encantamiento("Botin", 3, "ESPADA"),
            new Encantamiento("Eficiencia", 5, "HERRAMIENTA"),
            new Encantamiento("Fortuna", 3, "HERRAMIENTA"),
            new Encantamiento("Toque de seda", 1, "HERRAMIENTA"),
            new Encantamiento("Proteccion", 4, "ARMADURA"),
            new Encantamiento("Espinas", 3, "ARMADURA"),
            new Encantamiento("Poder", 5, "ARCO"),
            new Encantamiento("Infinidad", 1, "ARCO")
        };
    }

    public String getNombre() {
        return nombre; 
    }
    
    public int getNivelMax() {
        return nivelMax; 
    }
    
    public String getTipoCompatible() {
        return tipoCompatible; 
    }
    
    public static Encantamiento[] getCatalogo() {
        return catalogo; 
    }
}