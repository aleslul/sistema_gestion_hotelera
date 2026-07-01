package model;

import strategy.EstrategiaPago;

//Utiliza el patrón Strategy para calcular el monto según el metodo de pago seleccionado
public class Pago {
    private double monto;
    private EstrategiaPago estrategiaPago;

    public Pago(double monto, EstrategiaPago estrategiaPago) {
        this.monto = monto;
        this.estrategiaPago = estrategiaPago;
    }

     // Procesa el pago aplicando la estrategia seleccionada.
    public double procesarPago() {
        return estrategiaPago.calcularPago(monto);
    }

    // Permite cambiar el metodo de pago durante la ejecución.
    public void cambiarMetodo(EstrategiaPago estrategiaPago) {
        this.estrategiaPago = estrategiaPago;
    }

    public EstrategiaPago getEstrategiaPago() {
        return estrategiaPago;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}
