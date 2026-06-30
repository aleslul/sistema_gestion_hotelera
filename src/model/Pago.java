package model;

import strategy.EstrategiaPago;

public class Pago {
    private double monto;
    private EstrategiaPago estrategiaPago;

    public Pago(double monto, EstrategiaPago estrategiaPago) {
        this.monto = monto;
        this.estrategiaPago = estrategiaPago;
    }

    public double procesarPago() {
        return estrategiaPago.calcularPago(monto);
    }

    public void cambiarMetodo(EstrategiaPago estrategiaPago) {
        this.estrategiaPago = estrategiaPago;
    }

    public EstrategiaPago getEstrategiaPago() { return estrategiaPago; }
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
}
