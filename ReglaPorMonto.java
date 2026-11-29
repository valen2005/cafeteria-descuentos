public class ReglaPorMonto implements ReglaDescuento {
    // Expresión lambda: si total > 10 → 15 %, si no → 0 %
    private final CalculadorDescuento calculador = total -> total > 10 ? total * 0.15 : 0;

    @Override
    public double aplicar(double total) {
        return total - calculador.calcular(total);
    }
}