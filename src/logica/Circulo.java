package logica;

public class Circulo extends Figura {
    private double radio;

    //Constructor
    public Circulo (String identificadorNuevo, double radioNuevo){
        super(identificadorNuevo);
        radio = radioNuevo;
    } //Constructor

    //Getters
    public double getRadio() {
        return radio;
    }

    //Métodos
    public double calcularPerimetro(){
        return 2 * Math.PI * radio;
    } //Perímertro

    public double calcularArea(){
        return Math.PI * radio * radio;
    }


    //toString
    public String toString(){
        return "Círculo: " + super.toString() + "\nRadio: " + String.format("%.2f", radio);
    } //toString
} //Class Circulo

