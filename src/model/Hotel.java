package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Hotel {
    private List<Habitacion> habitaciones;
    private List<Reserva> reservas;
    private List<Cliente> clientes;

    public Hotel() {
        this.habitaciones = new ArrayList<>();
        this.reservas = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }

    public void agregarHabitacion(Habitacion h) {
        habitaciones.add(h);
    }

    public void agregarCliente(Cliente c) {
        clientes.add(c);
    }

    public void registrarReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public List<Habitacion> getHabitaciones() {
        return habitaciones;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public Optional<Habitacion> buscarHabitacion(int numero) {
        return habitaciones.stream().filter(h -> h.getNumero() == numero).findFirst();
    }

    public Optional<Reserva> buscarReserva(int codigo) {
        return reservas.stream().filter(r -> r.getCodigo() == codigo).findFirst();
    }
}
