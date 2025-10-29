package logica;

public class Escaleno extends Triangulo{

    //Constructor
    public Escaleno(String identificadorNuevo, double ladoANuevo,
                    double ladoBNuevo, double ladoCNuevo){
        super(identificadorNuevo, ladoANuevo, ladoBNuevo, ladoCNuevo);
    } //Constructor

    public String toString(){
        return "Triángulo Escaleno: " + super.toString() +
                "\nLado A: " + ladoA +
                "\nLado B: " + ladoB +
                "\nLado C: " + ladoC;
    }//toString
} //Escaleno
