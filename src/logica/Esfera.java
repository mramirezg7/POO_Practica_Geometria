package logica;

public class Esfera extends Cuerpo{

    //Atributo
    private double radio;

    //Constructor
    public Esfera(double radioNuevo){
        radio = radioNuevo;
    } //constructor

    //Getter
    public double getRadio() {
        return radio;
    } //Getter

    //Métodos
    public double calcularPerimetro(){
        return 0;
    } //Perímetro

    public double calcularArea(){ //De la Superficie
        return 4 * Math.PI * radio * radio;
    } //Area

    public double calcularVolumen(){
        return (4.0 / 3.0) * Math.PI * Math.pow(radio, 3);
    } //Volumen

    //toString
    public String toString() {
        return "Esfera: " + super.toString() +
                "\nRadio: " + String.format("%.2f", radio);
    } //toString

    //equals
    public boolean equals(Esfera esferaComparar){
        return radio == esferaComparar.radio;
    }

} //Esfera
