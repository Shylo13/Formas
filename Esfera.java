public class Esfera extends Forma {
    private double r;

    public Esfera(double r) {
        super("Esfera");
        this.r = r;
    }

    @Override
    public double area() {
        return 4 * Math.PI * Math.pow(r, 2);
    }
}