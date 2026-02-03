public class Rectangulo extends Forma {
    private double l;
    private double w;

    public Rectangulo(double l, double w) {
        super("Rectangulo");
        this.l = l;
        this.w = w;
    }

    @Override
    public double area() {
        return l * w;
    }
}