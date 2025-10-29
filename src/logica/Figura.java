package logica;

public abstract class Figura implements Forma {
    private String identificador;

    //Constructor
    public Figura(String nuevoIdentificador){
        identificador = nuevoIdentificador;
    } //Constructor

    //Getter
    public String getIdentificador() {
        return identificador;
    } //Getter

    //Métodos
    public abstract double calcularPerimetro();
    public abstract double calcularArea();

    //Para imprimir lo que está en toString
    public void imprimirInformacion(){
        System.out.println(this.toString());
    }

    //toString
    public String toString (){
        return "Figura: " + identificador +
                "\nPerímetro: " + String.format("%.2f", calcularPerimetro()) +
                "\nÁrea: " + String.format("%.2f", calcularArea());
    } //toString

    //.equals
    public boolean equals(Figura figuraComparar) {
        return identificador.equals(figuraComparar.identificador);
    } //Equals


} //class Figura
