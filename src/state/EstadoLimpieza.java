package state;

import model.Habitacion;

public class EstadoLimpieza implements EstadoHabitacion {
    @Override
    public void reservar(Habitacion habitacion) {
        throw new IllegalStateException("La habitacion esta siendo limpiada.");
    }

    @Override
    public void cancelarReserva(Habitacion habitacion) {
        throw new IllegalStateException("La habitacion no tiene una reserva.");
    }

    @Override
    public void checkIn(Habitacion habitacion) {
        throw new IllegalStateException("La habitacion aun no esta disponible.");
    }

    @Override
    public void checkOut(Habitacion habitacion) {
        throw new IllegalStateException("El cliente ya realizo el check-out.");
    }
// Finaliza la limpieza y vuelve a dejar la habitación disponible
    @Override
    public void finalizarLimpieza(Habitacion habitacion) {
        habitacion.setEstado(new EstadoDisponible());
    }

    @Override
    public String getNombre() { return "Limpieza"; }
}
