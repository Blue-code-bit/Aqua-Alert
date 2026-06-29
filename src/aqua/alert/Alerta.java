/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aqua.alert;

/**
*
* @author Jenny
*/

public class Alerta {

    // Atributos
    private String tipo;
    private String ubicacion;
    private boolean activa;

    // Constructor
    public Alerta(String tipo, String ubicacion, boolean activa) {
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.activa = activa;
    }

    // Getters y Setters
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }

    // Métodos
    public void activar() {
        activa = true;
        System.out.println("La alarma ha sido activada.");
    }

    public void desactivar() {
        activa = false;
        System.out.println("La alarma ha sido desactivada.");
    }

    public void mostrarInformacion() {
        System.out.println("Tipo de alarma: " + tipo);
        System.out.println("Ubicación: " + ubicacion);
        System.out.println("Estado: " + (activa ? "Activa" : "Inactiva"));
    }

}   

