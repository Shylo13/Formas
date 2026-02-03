public class Main {
    public static void main(String[] args) {
        Pintura p = new Pintura(250);

        Rectangulo rec = new Rectangulo(20, 35);
        Esfera esf = new Esfera(15);
        Cilindro cil = new Cilindro(10, 30);

        System.out.println("cantidad para " + rec + ": " + p.cantPintura(rec));
        System.out.println("Cantidad para " + esf + ": " + p.cantPintura(esf));
        System.out.println("cantidad para " + cil + ": " + p.cantPintura(cil));
    }
}