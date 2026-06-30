package strategy;

public class PagoYape implements EstrategiaPago {
    @Override
    public double calcularPago(double montoBase) { return montoBase * 0.95; }
    @Override
    public String getNombre() { return "Yape"; }
}
