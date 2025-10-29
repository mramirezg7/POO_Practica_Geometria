package logica;

public class Cuadrado extends Rectangulo{

    //Constructor
    public Cuadrado (String identificadorNuevo, double ladoNuevo) {
        super(identificadorNuevo, ladoNuevo, ladoNuevo);
    }

    //toString
    public String toString(){
        return "Cuadrado: " + super.toString() +
                "\nLado: " + getLargo();
    }

}
