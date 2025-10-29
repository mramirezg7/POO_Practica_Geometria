package logica;

public class Isosceles extends Triangulo{

    //Constructor
    public Isosceles(String identificadorNuevo, double ladoANuevo, double ladoBNuevo,
                     double ladoCNuevo){
        super(identificadorNuevo, ladoANuevo, ladoBNuevo, ladoCNuevo);
    } //Constructor

    public String toString(){
        return "Triángulo Isósceles: " + super.toString() +
                "\nLado A: " + ladoA +
                "\nLado B: " + ladoB +
                "\nLado C: " + ladoC;
    } //toString
} //Isosceles
