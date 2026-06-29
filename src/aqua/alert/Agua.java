/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aqua.alert;

/**
*
* @author ok
*/
public class Agua {
    //Atributos
    private double Litrosnecesarios;
    
    //Constructores

    public Agua(double Litrosnecesarios) {
        this.Litrosnecesarios = Litrosnecesarios;
    }
    //Getters and Setters

    public double getLitrosnecesarios() {
        return Litrosnecesarios;
    }

    public void setLitrosnecesarios(double Litrosnecesarios) {
        this.Litrosnecesarios = Litrosnecesarios;
    }
    //Métodos
    public double CalcularAguaParaLlenar(Tanque objetoTanque){
    return objetoTanque.getCapacidadMaximaLitros() - objetoTanque.getNivelActualLitros();
}
    } 
