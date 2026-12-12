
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
    private byte dia;
    private byte mes;
    private int anio;
    private byte horaEntrada;
    private byte minutoEntrada;
    
    public Vehiculo (String matricula, String marca, String modelo, byte dia, byte mes, int anio, byte horaEntrada, byte minutoEntrada) {
        this.matricula=matricula;
        this.marca=marca;
        this.modelo=modelo;
        this.dia=dia;
        this.mes=mes;
        this.anio=anio;
        this.horaEntrada=horaEntrada;
        this.minutoEntrada=minutoEntrada;
    }
    
    public String getMatricula() {
        return matricula;
    }
    
    public void setMatricula(String matricula) {
        this.matricula=matricula;
    }
    
    public String getMarca() {
        return marca;
    }
    
    public void setMarca(String marca) {
        this.marca =marca;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public byte getDia() {
        return dia;
    }
    
    public void setDia(byte dia) {
        this.dia = dia;
    }
    
    public byte getMes() {
        return mes;
    }
    
    public void setMes(byte mes) {
        this.mes = mes;
    }
    
    public int getAnio() {
        return anio;
    }
    
    public void setAnio(int anio) {
        this.anio = anio;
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