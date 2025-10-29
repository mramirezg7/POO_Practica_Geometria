package logica;

public abstract class Cuerpo implements Forma{

    //Métodos
    public abstract double calcularVolumen();
    public abstract double calcularPerimetro();
    public abstract double calcularArea();

    public void imprimirInformacion() {
        System.out.println(this.toString());
        //Para poder imprimir mas fácilmente toString
    } //imprimir

    //toString
    public String toString (){
        return "Cuerpo: Perímetro: " + String.format("%.2f", calcularPerimetro()) +
                "\nÁrea Superficial: " + String.format("%.2f", calcularArea()) +
                "\nVolumen: " + String.format("%.2f", calcularVolumen());
    } //toString

} //Cuerpo
