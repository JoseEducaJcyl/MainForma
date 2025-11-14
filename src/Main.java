// Clase Main con el metodo main para ejecutar el codigo
public class Main {
    public static void main(String[] args) {
        // Se crean dos objectos, circulo y rectangulo
        Forma circulo = new Circulo(5.0);
        Forma rectangulo = new Rectangulo(5.0,4.0);

        // Se invoca al metodo calcularArea
        circulo.calcularArea();
        rectangulo.calcularArea();

        // Se invoca al metodo mostrarDescripcion
        circulo.mostrarDescripcion();
        rectangulo.mostrarDescripcion();
    }
}