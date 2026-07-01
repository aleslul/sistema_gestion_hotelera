package strategy;

//Se aplica un descuento al realizar el pago mediante Yape.
public class PagoYape implements EstrategiaPago {
    @Override
    public double calcularPago(double montoBase) {
        return montoBase * 0.95;
    }
    @Override
    public String getNombre() {
        return "Yape";
    }
}