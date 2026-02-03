public class Forma {
    protected String n;

    public Forma(String n) {
        this.n = n;
    }

    public double area() {
        return 0;
    }

    @Override
    public String toString() {
        return n;
    }
}