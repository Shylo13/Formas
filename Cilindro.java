public class Cilindro extends Forma {
    private double r;
    private double h;

    public Cilindro(double r, double h) {
        super("Cilindro");
        this.r = r;
        this.h = h;
    }

    @Override
    public double area() {
        return Math.PI * Math.pow(r, 2) * h;
    }
}