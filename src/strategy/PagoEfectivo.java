package strategy;

public class PagoEfectivo implements EstrategiaPago {
    @Override
    public double calcularPago(double montoBase) { return montoBase * 0.90; }
    @Override
    public String getNombre() { return "Efectivo"; }
}
