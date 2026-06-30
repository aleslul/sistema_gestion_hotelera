package state;

import model.Habitacion;

public interface EstadoHabitacion {
    void reservar(Habitacion habitacion);
    void cancelarReserva(Habitacion habitacion);
    void checkIn(Habitacion habitacion);
    void checkOut(Habitacion habitacion);
    void finalizarLimpieza(Habitacion habitacion);
    String getNombre();
}
