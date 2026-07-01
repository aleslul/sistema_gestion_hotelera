package strategy;

//Define el pago utilizado para calcular el monto final según el metodo de pago seleccionado
public interface EstrategiaPago {
    double calcularPago(double montoBase);
    String getNombre();
}