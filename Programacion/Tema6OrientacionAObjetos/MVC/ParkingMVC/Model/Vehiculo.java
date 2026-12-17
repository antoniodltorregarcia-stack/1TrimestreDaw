package Model;


/**
 * Write a description of class Vehiculo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Vehiculo {
    private String matricula;
    private String marca;
    private String modelo;
    private byte diaEntrada;
    private byte mesEntrada;
    private int anioEntrada;
    private byte horaEntrada;
    private byte minutoEntrada;
    
    public Vehiculo (String matricula, String marca, String modelo, byte diaEntrada, byte mesEntrada, int anioEntrada, byte horaEntrada, byte minutoEntrada) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.diaEntrada = diaEntrada;
        this.mesEntrada = mesEntrada;
        this.anioEntrada = anioEntrada;
        this.horaEntrada = horaEntrada;
        this.minutoEntrada = minutoEntrada;
    }
    
    public float getPayment(int minutes) {
        float coste = 0;
        
        //Falta el bucle
        
        if (minutes >= 1440) {
            minutes -= 1440;
            coste += 20;
        } else if (minutes >= 60) {
            minutes -= 60;
            coste += 2;
        } else {
            minutes -= 1;
            coste += 0.04;
        }
        
        return coste;
    }
    
    
    public String getMatricula() {
        return matricula;
    }
    
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    
        public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public byte getDiaEntrada() {
        return diaEntrada;
    }

    public void setDiaEntrada(byte diaEntrada) {
        this.diaEntrada = diaEntrada;
    }

    public byte getMesEntrada() {
        return mesEntrada;
    }

    public void setMesEntrada(byte mesEntrada) {
        this.mesEntrada = mesEntrada;
    }

    public int getAnioEntrada() {
        return anioEntrada;
    }

    public void setAnioEntrada(int anioEntrada) {
        this.anioEntrada = anioEntrada;
    }

    public byte getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(byte horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public byte getMinutoEntrada() {
        return minutoEntrada;
    }

    public void setMinutoEntrada(byte minutoEntrada) {
        this.minutoEntrada = minutoEntrada;
    }


}