package logica;

public class Cilindro extends Cuerpo{
    //Atributos
    private Circulo base;
    private double altura;

    //Constructor
    public Cilindro (Circulo baseNueva, double alturaNueva){
        base = baseNueva;
        altura = alturaNueva;
    }

    //Getter
    public double getAltura() {
        return altura;
    }
    public Circulo getBase() {
        return base;
    }

    //Métodos
    public double calcularPerimetro(){
        return 2 * base.calcularPerimetro();
    } //Perimetro

    public double calcularArea(){
        double areaLateral = base.calcularPerimetro() * altura;
        return 2 * base.calcularArea() + areaLateral;
    } //Area

    public double calcularVolumen(){
        return base.calcularArea() * altura;
    } //Volumen

    //toString
    public String toString() {
        return "Cilindro: " + super.toString() +
                "\nBase: " + base +
                "\nAltura: " + altura;
    } //toString

    //equals
    public boolean equals(Cilindro cilindroComparar){
        return base.equals(cilindroComparar.base) && altura == cilindroComparar.altura;
    } //Equals
} //Cilindro
