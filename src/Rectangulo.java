// Clase Rectangulo que extiende Forma con los atributos
// base, altura y area (estatico)
public class Rectangulo extends Forma{
    private double base;
    private double altura;
    private static double area;

    // Se desclara un constructor
    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    // Se implementa el metodo calcularArea
    @Override
    public double calcularArea() {
        area = base*altura;
        return area;
    }

    // Se sobreescribe el metodo mostrarDescripcion
    @Override
    public void mostrarDescripcion() {
        System.out.println("El area del Rectangulo es: " + Math.round(area));
    }
}
