package aqua.alert;

public class Tanque {

    // Atributos
    private double capacidadMaximaLitros;
    private double nivelActualLitros;
    private double radio;
    private double altura;
    private static final double PI = Math.PI;

    // Constructor
    public Tanque(double capacidadMaximaLitros, double nivelActualLitros, 
                  double radio, double altura) {
        this.capacidadMaximaLitros = capacidadMaximaLitros;
        this.nivelActualLitros = nivelActualLitros;
        this.radio = radio;
        this.altura = altura;
    }

    // Getters y Setters
    public double getCapacidadMaximaLitros() { return capacidadMaximaLitros; }
    public void setCapacidadMaximaLitros(double capacidadMaximaLitros) { 
        this.capacidadMaximaLitros = capacidadMaximaLitros; 
    }

    public double getNivelActualLitros() { return nivelActualLitros; }
    public void setNivelActualLitros(double nivelActualLitros) { 
        this.nivelActualLitros = nivelActualLitros; 
    }

    public double getRadio() { return radio; }
    public void setRadio(double radio) { this.radio = radio; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }
}