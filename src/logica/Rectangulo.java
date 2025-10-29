package logica;

public class Rectangulo extends Figura {

    private double largo;
    private double ancho;

    //Constructor
    public Rectangulo(String identificadorNuevo, double largoNuevo, double anchoNuevo){
        super(identificadorNuevo);
        largo = largoNuevo;
        ancho = anchoNuevo;
    } //Constructor

    //Getters
    public double getAncho() {
        return ancho;
    } //Getters
    public double getLargo() {
        return largo;
    } //getters

    //Métodos
    public double calcularPerimetro() {
        return 2 * (largo + largo);
    } //Perímetro
    public double calcularArea(){
        return largo * largo;
    } //Area

    //toString
    public String toString(){
        return "Rectángulo: " + super.toString() +
                "\nLargo: " + getLargo() +
                "\nAncho: " + getAncho();
    }//toString

}
