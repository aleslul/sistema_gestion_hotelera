package state;

import model.Habitacion;
//Define las operaciones que puede realizar una habitación según su estado actual
public interface EstadoHabitacion {
    void reservar(Habitacion habitacion);
    void cancelarReserva(Habitacion habitacion);
    void checkIn(Habitacion habitacion);
    void checkOut(Habitacion habitacion);
    void finalizarLimpieza(Habitacion habitacion);
    String getNombre();
}
