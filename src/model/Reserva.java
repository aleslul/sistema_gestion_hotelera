package model;

import java.time.LocalDateTime;

public class Reserva {
    private int codigo;
    private Cliente cliente;
    private Habitacion habitacion;
    private LocalDateTime fechaIngreso;
    private LocalDateTime fechaSalida;
    private double total;
    private Pago pago;

    public Reserva(int codigo, Cliente cliente, Habitacion habitacion, LocalDateTime fechaIngreso, LocalDateTime fechaSalida) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.habitacion = habitacion;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
    }

    public int getCodigo() { return codigo; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public Cliente getCliente() { return cliente; }
    public Habitacion getHabitacion() { return habitacion; }
    public Pago getPago() { return pago; }
    public LocalDateTime getFechaIngreso() { return fechaIngreso; }
    public LocalDateTime getFechaSalida() { return fechaSalida; }

    public void setPago(Pago pago) {
        this.pago = pago;
        this.total = pago.procesarPago();
    }
}
