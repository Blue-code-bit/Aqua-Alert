/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aqua.alert;

/**
 *
 * @author ricar
 */
public class Sensor_Ph{
    
    
    private String tipo;
    private boolean estado;
    private double valorDetectado;

    public Sensor_Ph(String tipo, boolean estado, double valorDetectado) {
        this.tipo = tipo;
        this.estado = estado;
        this.valorDetectado = valorDetectado;
    }

    public String getTipo() {
        return tipo;
    }

    public boolean isEstado() {
        return estado;
    }

    public double getValorDetectado() {
        return valorDetectado;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public void setValorDetectado(double valorDetectado) {
        this.valorDetectado = valorDetectado;
    }
    
    // Metodos
    
    private void Activado(){
        estado = true;
        System.out.println("Sensor Activo");
    }
    
    private void Desactivado(){
        estado = false;
        System.out.println("Sensor Apagado");
    }
    
    private void Valores(){
        System.out.println("Se detectaron: " + valorDetectado);
    }
    
}

