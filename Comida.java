public class Comida extends Producto {
    public Comida(String n, double p) { super(n, p); }
    @Override public String getCategoria() { return "Comida"; }
}