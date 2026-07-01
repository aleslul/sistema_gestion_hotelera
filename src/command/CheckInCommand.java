package command;

import model.Reserva;
import service.HotelService;
// Aplica el mismo criterio de ReservarCommand con execute y undo
public class CheckInCommand implements Command {
    private HotelService hotelService;
    private Reserva reserva;

    public CheckInCommand(HotelService hotelService, Reserva reserva) {
        this.hotelService = hotelService;
        this.reserva = reserva;
    }
    //Ejecuta el proceso de check-in
    @Override
    public void execute() {
        hotelService.realizarCheckIn(reserva);
    }
    //Revierte el check-in realizado
    @Override
    public void undo() {
        reserva.getHabitacion().cancelarReserva();
    }
}
