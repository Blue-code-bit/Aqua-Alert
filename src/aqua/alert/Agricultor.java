/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aqua.alert;

/**
 *
 * @author Adán
 */
public class Agricultor {

    // Atributos
    private String nombre;
    private int edad;
    private String cultivo;
    private double hectareas;
    private boolean usaAquaAlert;

    // Constructor
    public Agricultor(String nombre, int edad, String cultivo, double hectareas, boolean usaAquaAlert) {
        this.nombre = nombre;
        this.edad = edad;
        this.cultivo = cultivo;
        this.hectareas = hectareas;
        this.usaAquaAlert = usaAquaAlert;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCultivo() {
        return cultivo;
    }

    public void setCultivo(String cultivo) {
        this.cultivo = cultivo;
    }

    public double getHectareas() {
        return hectareas;
    }

    public void setHectareas(double hectareas) {
        this.hectareas = hectareas;
    }

    public boolean getUsaAquaAlert() {
        return usaAquaAlert;
    }

    public void setUsaAquaAlert(boolean usaAquaAlert) {
        this.usaAquaAlert = usaAquaAlert;
    }

    // Métodos
    public void monitorearCultivo() {
        System.out.println("Monitoreando humedad del cultivo");
    }

    public void recibirAlerta() {
        System.out.println("Alerta recibida: humedad baja");
    }

    // Polimorfismo
    @Override
    public String toString() {
        return "Agricultor: " + nombre +
               ", Cultivo: " + cultivo +
               ", Hectáreas: " + hectareas;
    }

    // Main
    public static void main(String[] args) {

        Agricultor agricultor1 = new Agricultor(
                "Juan",
                45,
                "Maíz",
                12.5,
                true
        );

        agricultor1.monitorearCultivo();
        agricultor1.recibirAlerta();

        System.out.println(agricultor1);
    }
}
