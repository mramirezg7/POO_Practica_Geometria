package logica;

public abstract class Triangulo extends Figura {

    protected double ladoA;
    protected double ladoB;
    protected double ladoC;

    //Constructor
    protected Triangulo(String identificadorNuevo, double ladoANuevo,
                        double ladoBNuevo, double ladoCNuevo) {
        super(identificadorNuevo);
        ladoA = ladoANuevo;
        ladoB = ladoBNuevo;
        ladoC = ladoCNuevo;
    }

    //Getters
    public double getLadoA() {
        return ladoA;
    }
    public double getLadoB() {
        return ladoB;
    }
    public double getLadoC() {
        return ladoC;
    }

    //Métodos
    //Para saber el tipo de triangulo:
    public static Triangulo crearTriangulo(String identificador,
                                           double ladoA, double ladoB,
                                           double ladoC) {
        if (ladoA == ladoB && ladoB == ladoC) {
            return new Equilatero(identificador, ladoA);
        } //if
        else if (ladoA == ladoB || ladoB == ladoC || ladoA == ladoC) {
            return new Isosceles(identificador, ladoA, ladoB, ladoC);
        } //elif
        else {
            return new Escaleno(identificador, ladoA, ladoB, ladoC);
        } //else
    } //Static Triangulo

    public double calcularPerimetro() {
        return ladoA + ladoB + ladoC;
    } //Perimetro

    public double calcularArea(){
        //Parece que hay una fórmula llamada "Heron"
        double s = calcularPerimetro() / 2;
        return Math.sqrt(s * (s - ladoA) * (s - ladoB) * (s - ladoC));
        //Sqrt: Raíz Cuadrada
    }


} //Abstract Triangulo
