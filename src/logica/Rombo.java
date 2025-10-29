package logica;

public class Rombo extends Figura{

    //Atributos
    private double lado;
    private double diagonalMayor;
    private double diagonalMenor;

    //Constructor
    public Rombo(String identificadorNuevo, double ladoNuevo, double diagonalMayorNueva,
                 double diagonalMenorNueva){
        super(identificadorNuevo);
        lado = ladoNuevo;
        diagonalMayor = diagonalMayorNueva;
        diagonalMenor = diagonalMayorNueva;
    }

    //Getters
    public double getLado() {
        return lado;
    }
    public double getDiagonalMayor() {
        return diagonalMayor;
    }
    public double getDiagonalMenor() {
        return diagonalMenor;
    }

    //Métodos
    public double calcularPerimetro(){
        return 4 * lado;
    } //Perimetro

    public double calcularArea(){
        return (diagonalMayor * diagonalMenor) / 2;
    } //Area

    public String toString (){
        return "Rombo: " + super.toString() +
                "\nLado: " + lado +
                "\nDiagonal Mayor: " + diagonalMayor +
                "\nDiaognal Menor: " + diagonalMenor;
    }//toString

}
