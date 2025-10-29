package logica;
    import java.util.ArrayList;
    import java.util.List;

public class Coleccion {
    private List<Figura> figuras;
    private List<Cuerpo> cuerpos;

    //Constructor
    public Coleccion(){
        this.figuras = new ArrayList<>();
        this.cuerpos = new ArrayList<>();
    } //constructor

    //Métodos
    public void agregarFigura (Figura figura){
        figuras.add(figura); //Aquí agregro la figura
    } //agregarfigura

    public void agregarCuerpo (Cuerpo cuerpo){
        cuerpos.add(cuerpo); //Aquí agregro el cuerpo
    }//Agregar cuerpo

    public void listarFiguras(){
        if (figuras.isEmpty()){
            System.out.println("ERROR: No hay figuras en la colección.");
        } //if
        else {
            for (Figura f : figuras){
                f.imprimirInformacion();
            } //for
        } //else
    } //listar figuras

    public void listarCuerpos(){
        if (cuerpos.isEmpty()){
            System.out.println("ERROR: No hay cuerpos en la colección.");
        } //if
        else {
            for (Cuerpo c : cuerpos){
                c.imprimirInformacion();
            } //For
        } //Else
    } //ListarCuerpo

    public double calcularAreaTotal(){
        double total = 0;
        for (Figura f : figuras){
            total += f.calcularArea();
        }//for
        for (Cuerpo c : cuerpos) {
            total += c.calcularArea();
        }
        return total;
    } //CacularAreaTotal

    public double calcularPerimetroTotal(){
        double total = 0;
        for (Figura f : figuras){
            total += f.calcularPerimetro();
        } //for Figura
        for (Cuerpo c: cuerpos){
            total += c.calcularPerimetro();
        } // ForCuerpo
        return total;
    } //CalcularPerimetroTotal

    public double calcularVolumentotal(){
        double total = 0;
        for (Cuerpo c : cuerpos){
            total += c.calcularVolumen();
        } //For Cuerpo
        return total;
    } //CalcularVolumenTotal

    public boolean eliminarFigura (String identificador){
        for (int i = 0; i < figuras.size();i++ ){
            if (figuras.get(i).getIdentificador().equals(identificador)){
                figuras.remove(i);
                return true;
            }//if
        } //for
        return false;
    }//Eliminar figura

    public Figura buscarFigura (String identificador){
        for (Figura f: figuras){
            if (f.getIdentificador().equals(identificador)){
                return f;
            }//if
        } //for
        return null;
    }// BuscarFigura
} // Coleccion
