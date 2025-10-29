package ui;
import logica.*; //Para importar todos lo que está en lógica

import javax.swing.plaf.FileChooserUI;
import  java.util.Scanner;

public class Menu {
    private Coleccion coleccion;
    private Scanner scanner;

    //Constructor
    public Menu(){
        this.coleccion = new Coleccion();
        this.scanner = new Scanner(System.in);
    }//Menu Constructor

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\nMenú" +
                    "\n1. Agregar Figura:" +
                    "\n2. Agregar Cuerpo:" +
                    "\n3. Listar Figuras:" +
                    "\n4. Listar Cuerpos:" +
                    "\n5. Calcular Área Total:" +
                    "\n6. Calcular Perímetro Total:" +
                    "\n7. Calcular Volumen Total:" +
                    "\n8. Eliminar Figura" +
                    "\n9. Modificar Figura" +
                    "\n0. Salir" +
                    "\nElija una opción:");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    agregarFigura();
                    break;
                case 2:
                    agregarCuerpo();
                    break;
                case 3:
                    coleccion.listarFiguras();
                    break;
                case 4:
                    coleccion.listarCuerpos();
                    break;
                case 5:
                    System.out.println("Área total: " + String.format("%.2f", coleccion.calcularAreaTotal()));
                    break;
                case 6:
                    System.out.println("Perímetro Total: " + String.format("%.2f", coleccion.calcularPerimetroTotal()));
                    break;
                case 7:
                    System.out.println("Volumen Total: " + String.format("%.2f", coleccion.calcularVolumentotal()));
                    break;
                case 8:
                    eliminarFigura();
                    break;
                case 9:
                    modificarFigura();
                    break;
                case 0:
                    System.out.println("Gracias, terminando programa.");
                    break;
                default:
                    System.out.println("Opción incorrecta, trate de nuevo.");
            }//Switch case
        } //do - while
        while (opcion != 0); //while
    }//mostrarMenu

    private void agregarFigura(){
        System.out.println("Tipo de Figura: 1-Círculo, 2-Rectángulo, 3-Cuadrado, 4-Rombo, 5-Triángulo");
        int tipo = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Identificador: ");
        String id = scanner.nextLine();

        switch (tipo){
            case 1:
                System.out.println("Radio: ");
                double radio = scanner.nextDouble();
                coleccion.agregarFigura(new Circulo(id, radio));
                break;
            case 2:
                System.out.println("Largo: ");
                double largo = scanner.nextDouble();
                System.out.println("Ancho: ");
                double ancho = scanner.nextDouble();
                coleccion.agregarFigura(new Rectangulo(id, largo, ancho));
                break;
            case 3:
                System.out.println("Lado: ");
                double lado = scanner.nextDouble();
                coleccion.agregarFigura(new Cuadrado(id, lado));
                break;
            case 4:
                System.out.println("Lado: ");
                double ladoR = scanner.nextDouble();
                System.out.println("Diagonal Mayor: ");
                double dMayor = scanner.nextDouble();
                System.out.println("Diagonal Menor: ");
                double dMenor = scanner.nextDouble();
                coleccion.agregarFigura(new Rombo(id, ladoR, dMayor, dMenor));
                break;
            case 5:
                System.out.println("Lado A: ");
                double a = scanner.nextDouble();
                System.out.println("Lado B: ");
                double b = scanner.nextDouble();
                System.out.println("Lado C: ");
                double c = scanner.nextDouble();
                coleccion.agregarFigura(Triangulo.crearTriangulo(id, a, b, c));
                break;
            default:
                System.out.println("Tipo de figura inválido.");
        }//Switch
    }//Agregar figura

    private void agregarCuerpo(){
        System.out.println("Tipo de Cuerpo: 1-Cubo, 2-Cilindro, 3-Tetraedro, 4=Esfera");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        switch (tipo){
            case 1:
                System.out.println("Identificador para cuadrado base: ");
                String idCuadrado = scanner.nextLine();
                System.out.println("Lado del Cuadrado: ");
                double ladoCuadrao = scanner.nextDouble();
                coleccion.agregarCuerpo(new Cubo(new Cuadrado(idCuadrado, ladoCuadrao)) );
                break;
            case 2:
                System.out.println("Identificador para Círculo base: ");
                String idCirculo = scanner.nextLine();
                System.out.println("Radio del círculo: ");
                double radioCirculo = scanner.nextDouble();
                System.out.println("Altura: ");
                double altura = scanner.nextDouble();
                coleccion.agregarCuerpo(new Cilindro(new Circulo(idCirculo, radioCirculo), altura));
                break;
            case 3:
                System.out.println("Identificador para Triángulo base: ");
                String idTriangulo = scanner.nextLine();
                System.out.println("Lado del Equilátero: ");
                double ladoEquilatero = scanner.nextDouble();
                coleccion.agregarCuerpo(new Tetraedro(new Equilatero(idTriangulo, ladoEquilatero)));
                break;
            case 4:
                System.out.println("Radio: ");
                double radioEsfera = scanner.nextDouble();
                coleccion.agregarCuerpo(new Esfera(radioEsfera));
                break;
            default:
                System.out.println("Tipo de figura inválido.");
        }//Switch
    }//Agregar Cuerpo

    private void eliminarFigura(){
        System.out.println("Escriba el ID de la figura a eliminar: ");
        String id = scanner.nextLine();

        if (coleccion.eliminarFigura(id)) {
            System.out.println("Figura eliminada.");
        } // if
        else {
            System.out.println("No se encontró la figura con el ID: " + id);
        } // else
    }//Eliminar Figura

    private void modificarFigura(){
        System.out.println("Escriba el ID de la figura a modificar: ");
        String id = scanner.nextLine();

        Figura figura = coleccion.buscarFigura(id);
        if (figura == null) {
            System.out.println("No se encontró la figura con el ID: " + id);
            return;
        }//if

        //Para mostrar la figura que se quiere modificar
        System.out.println("Figura localizada: " + figura.getClass().getSimpleName());
        figura.imprimirInformacion();

        //Valores nuevos
        if (figura instanceof Circulo){
            System.out.println("Nuevo radio: ");
            double nuevoRadio = scanner.nextDouble();
            coleccion.eliminarFigura(id);
            coleccion.agregarFigura(new Circulo(id, nuevoRadio));
            System.out.println("El círculo fue modificado.");
        }//if

        else if (figura instanceof Rectangulo && !(figura instanceof Cuadrado)){
            System.out.println("Nuevo largo: ");
            double largo = scanner.nextDouble();
            System.out.println("Nuevo ancho: ");
            double ancho = scanner.nextDouble();
            coleccion.eliminarFigura(id);
            coleccion.agregarFigura(new Rectangulo(id, largo, ancho));
            System.out.println("El rectángulo fue modificado.");
        } //else if cuadrado

        else if (figura instanceof Cuadrado){
            System.out.println("Nuevo lado: ");
            double lado = scanner.nextDouble();
            coleccion.eliminarFigura(id);
            coleccion.agregarFigura(new Cuadrado(id, lado));
            System.out.println("El cuadrado fue modificado");
        }//else if

        else if (figura instanceof Rombo) {
            System.out.println("Nuevo lado: ");
            double lado = scanner.nextDouble();
            System.out.println("Nueva diagonal Mayor: ");
            double dMayor = scanner.nextDouble();
            System.out.println("Nueva diagonal Menor: ");
            double dMenor = scanner.nextDouble();
            coleccion.eliminarFigura(id);
            coleccion.agregarFigura(new Rombo(id, lado, dMayor, dMenor));
            System.out.println("El Rombo fue modificado.");
        }//elif rombo

        else if (figura instanceof Triangulo) {
            System.out.println("Nuevo lado A: ");
            double a = scanner.nextDouble();
            System.out.println("Nuevo lado B: ");
            double b = scanner.nextDouble();
            System.out.println("Nuevo lado C: ");
            double c = scanner.nextDouble();
            coleccion.eliminarFigura(id);
            coleccion.agregarFigura(Triangulo.crearTriangulo(id, a, b, c));
            System.out.println("El triángulo fue modificado.");
        } // elif Triangulo
    } //Modificar figura
} //Class Menu
