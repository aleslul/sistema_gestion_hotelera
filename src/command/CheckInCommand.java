package command;

import model.Reserva;
import service.HotelService;

public class CheckInCommand implements Command {
    private HotelService hotelService;
    private Reserva reserva;

    public CheckInCommand(HotelService hotelService, Reserva reserva) {
        this.hotelService = hotelService;
        this.reserva = reserva;
    }

    @Override
    public void execute() {
        hotelService.realizarCheckIn(reserva);
    }

    @Override
    public void undo() {
        reserva.getHabitacion().cancelarReserva();
    }
}
