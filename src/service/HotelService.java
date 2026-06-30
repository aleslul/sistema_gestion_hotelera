package service;

import model.Cliente;
import model.Habitacion;
import model.Hotel;
import model.Pago;
import model.Reserva;
import strategy.EstrategiaPago;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class HotelService {

    private Hotel hotel;
    private int codigoReserva;

    public HotelService(Hotel hotel) {
        this.hotel = hotel;
        this.codigoReserva = 1;
    }

    public Reserva reservarHabitacion(
            Cliente cliente,
            Habitacion habitacion,
            LocalDateTime ingreso,
            LocalDateTime salida,
            EstrategiaPago estrategiaPago
    ) {
        if (!ingreso.isBefore(salida)) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de ingreso.");
        }
        habitacion.reservar();

        long noches = ChronoUnit.DAYS.between(ingreso, salida);
        if (noches <= 0) {
            noches = 1;
        }

        double montoBase = noches * habitacion.getPrecio();
        Pago pago = new Pago(montoBase, estrategiaPago);

        Reserva reserva = new Reserva(codigoReserva++, cliente, habitacion, ingreso, salida);
        reserva.setPago(pago);

        hotel.registrarReserva(reserva);

        return reserva;
    }

    public void cancelarReserva(Reserva reserva) {
        reserva.getHabitacion().cancelarReserva();
    }

    public void realizarCheckIn(Reserva reserva) {
        reserva.getHabitacion().checkIn();
    }

    public void realizarCheckOut(Reserva reserva) {
        reserva.getHabitacion().checkOut();
    }

    public void finalizarLimpieza(Habitacion habitacion) {
        habitacion.finalizarLimpieza();
    }

    public Hotel getHotel() {
        return hotel;
    }
}
