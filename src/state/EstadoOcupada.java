package state;

import model.Habitacion;

public class EstadoOcupada implements EstadoHabitacion {
    @Override
    public void reservar(Habitacion habitacion) {
        throw new IllegalStateException("La habitacion esta ocupada.");
    }

    @Override
    public void cancelarReserva(Habitacion habitacion) {
        throw new IllegalStateException("No se puede cancelar una habitacion ocupada.");
    }

    @Override
    public void checkIn(Habitacion habitacion) {
        throw new IllegalStateException("El check-in ya fue realizado.");
    }
// Finaliza la estancia del cliente y cambia la habitación al estado Limpieza
    @Override
    public void checkOut(Habitacion habitacion) {
        habitacion.setEstado(new EstadoLimpieza());
    }

    @Override
    public void finalizarLimpieza(Habitacion habitacion) {
        throw new IllegalStateException("La habitacion todavia esta ocupada.");
    }

    @Override
    public String getNombre() { return "Ocupada"; }
}
