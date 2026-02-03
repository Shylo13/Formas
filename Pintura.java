public class Pintura {
    private double cobertura;

    public Pintura(double c) {
        this.cobertura = c;
    }

    public double cantPintura(Forma f) {
        return f.area() / cobertura;
    }
}