package logica;

public class Equilatero extends Triangulo {

    //Constructor
    public Equilatero(String identificadorNuevo, double ladoNuevo){
        super(identificadorNuevo, ladoNuevo, ladoNuevo, ladoNuevo);
    } //Constructor

    public String toString(){
        return "Triángulo Equilátero: " + super.toString() +
                "\nLado: " + ladoA;
    } //toString
}
