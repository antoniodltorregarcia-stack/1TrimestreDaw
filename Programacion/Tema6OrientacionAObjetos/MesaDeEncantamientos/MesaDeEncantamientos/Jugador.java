
/**
 * Write a description of class Jugador here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Jugador {
    private int nivel;
    private int nEstanterias = 15;
    private int nLapis; //max 64
    
    public Jugador (int nivel, int nEstanerias, int nLapis) {
        this.nivel = nivel;
        this.nEstanterias = nEstanterias;
        this.nLapis = nLapis;
    }
    
    public int getNivel() {
        return nivel;
    }
    
    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
    
    public int getNEstanterias() {
        return nEstanterias;
    }
    
    public void setNEstaterias(int nEstanterias) {
        this.nEstanterias = nEstanterias;
    }
    
    public int getNLapis() {
        return nLapis;
    }
    
    public void setNLapis(int nLapis) {
        this.nLapis = nLapis;
    }
    
    public static int restarNiveles (int nivel, int fuerzaEncantamiento) {
        switch(fuerzaEncantamiento) {
            case 1:
                if (nivel < 10) {
                    System.out.println("No dispones de suficiente niveles");
                    break;
                }
                nivel -= 1;
                return nivel;
            case 2:
                if (nivel < 21) {
                    System.out.println("No dispones de suficiente niveles");
                    break;
                }
                nivel -= 2;
                break;
            case 3:
                if (nivel < 30) {
                    System.out.println("No dispones de suficiente niveles");
                    break;
                }
                nivel -= 3;
                break;
        }
        
        return nivel;
    }
    
    public static int restarLapis (int nLapis, int fuerzaEncantamiento) {
        switch(fuerzaEncantamiento) {
            case 1:
                if (nLapis < 1) {
                    System.out.println("No dispones de suficiente Lapislázuli ");
                    break;
                }
                nLapis -= 1;
                return nLapis;
            case 2:
                if (nLapis < 2) {
                    System.out.println("No dispones de suficiente Lapislázuli ");
                    break;
                }
                nLapis -= 2;
                break;
            case 3:
                if (nLapis < 3) {
                    System.out.println("No dispones de suficiente Lapislázuli ");
                    break;
                }
                nLapis -= 3;
                break;
        }
        
        return nLapis;
    }
}