package state;

import model.Habitacion;

public class EstadoReservada implements EstadoHabitacion {
    @Override
    public void reservar(Habitacion habitacion) {
        throw new IllegalStateException("La habitacion ya esta reservada.");
    }

    @Override
    public void cancelarReserva(Habitacion habitacion) {
        habitacion.setEstado(new EstadoDisponible());
    }

    @Override
    public void checkIn(Habitacion habitacion) {
        habitacion.setEstado(new EstadoOcupada());
    }

    @Override
    public void checkOut(Habitacion habitacion) {
        throw new IllegalStateException("El cliente todavia no ha realizado el check-in.");
    }

    @Override
    public void finalizarLimpieza(Habitacion habitacion) {
        throw new IllegalStateException("La habitacion no esta en limpieza.");
    }

    @Override
    public String getNombre() { return "Reservada"; }
}
