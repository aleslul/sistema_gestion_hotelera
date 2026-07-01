package state;

import model.Habitacion;

public class EstadoDisponible implements EstadoHabitacion {

    //Cambia la habitación al estado Reservada
    @Override
    public void reservar(Habitacion habitacion) {
        habitacion.setEstado(new EstadoReservada());
    }

    @Override
    public void cancelarReserva(Habitacion habitacion) {
        throw new IllegalStateException("La habitacion no esta reservada.");
    }

    @Override
    public void checkIn(Habitacion habitacion) {
        throw new IllegalStateException("Debe reservar antes de hacer check-in.");
    }

    @Override
    public void checkOut(Habitacion habitacion) {
        throw new IllegalStateException("La habitacion no esta ocupada.");
    }

    @Override
    public void finalizarLimpieza(Habitacion habitacion) {
        throw new IllegalStateException("La habitacion ya esta disponible.");
    }

    @Override
    public String getNombre() { return "Disponible"; }
}
