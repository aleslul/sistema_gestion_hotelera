package strategy;

//Aplica un recargo al realizar el pago con tarjeta
public class PagoTarjeta implements EstrategiaPago {
    @Override
    public double calcularPago(double montoBase) {
        return montoBase * 1.03;
    }
    @Override
    public String getNombre() {
        return "Tarjeta";
    }
}
