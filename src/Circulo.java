// Clase Circulo que extiende Forma con los atributos
// radio y area (estatico)
public class Circulo extends Forma{
    private double radio;
    private static double area;

    // Se declara un constructor
    public Circulo(double radio){
        this.radio = radio;
    }

    // Se implementa el metodo calcularArea
    @Override
    public double calcularArea() {
        area = this.radio * this.radio;
        return area;
    }

    // Se sobreescribe el metodo mostrarDescripcion
    @Override
    public void mostrarDescripcion() {
        System.out.println("El area del Circulo es: " + Math.round(area));
    }
}
