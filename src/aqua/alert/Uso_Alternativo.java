/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aqua.alert;

/**
 *
 * @author roman
 */
public class Uso_Alternativo {

    // Atributos
    private String descripcion;
    private double cantidadAgua;
    private String destino;
    private double ahorro;

    // Constructor
    public Uso_Alternativo(String descripcion, double cantidadAgua, String destino) {
        this.descripcion = descripcion;
        this.cantidadAgua = cantidadAgua;
        this.destino = destino;
        this.ahorro = 0;
    }

    // Métodos
    public void reutilizarAgua() {
        System.out.println("Reutilizando " + cantidadAgua +
                           " litros para " + destino);
    }

    public void calcularAhorro() {
        ahorro = cantidadAgua * 0.8;
        System.out.println("Ahorro estimado: " + ahorro + " litros");
    }

    public void registrarUso() {
        System.out.println("Uso registrado: " + descripcion);
    }

    public void mostrarBeneficio() {
        System.out.println("Beneficio: reducción del desperdicio de agua.");
    }
}

