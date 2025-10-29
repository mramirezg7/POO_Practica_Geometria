package logica;

public class Cubo extends Cuerpo {

    private Cuadrado base;

    //Constructor
    public Cubo(Cuadrado baseNueva) {
        base = baseNueva;
    }

    //Getters
    public Cuadrado getBase() {
        return base;
    } //Getter

    //Métodos
    public double calcularPerimetro(){
        return 12 * base.getLargo();
    } //Perimetro - 12 aristas

    public double calcularArea (){
        return 6 * base.calcularArea();
    }

    public double calcularVolumen(){
        return Math.pow(base.getLargo(), 3);
        //Pow para elevar
    } //Volumen

    //toString
    public String toString(){
        return "Cubo: " + super.toString() +
                "\nBase: " + base;
    }

    //.equals()
    public boolean equals (Cubo cuboComparar) {
        return base.equals(cuboComparar.base);
    } //.equals


} //Cubo
