package logica;

public class Tetraedro extends Cuerpo{

    private Equilatero base;

    //Constructor
    public Tetraedro(Equilatero baseNueva){
        base = baseNueva;
    } //Constructor

    //Getter
    public Equilatero getBase() {
        return base;
    } //Getter

    //Métodos
    public double calcularPerimetro(){
        return 6 * base.ladoA;
    } //Perímetro

    public double calcularArea(){
        return 4 * base.calcularArea();
    } //Area

    public double calcularVolumen(){
        double a = base.ladoA;
        return (a * a * a * Math.sqrt(2)) / 12;
    } //Volumen

    public String toString (){

        return "Tetraedro: " + super.toString() +
                "\n Base: " + base;
    }//toString

    //.equals
    public boolean equals (Tetraedro tetraedroComparar) {
        return base.equals(tetraedroComparar.base);
    } //.equals
}//Tetraedro
