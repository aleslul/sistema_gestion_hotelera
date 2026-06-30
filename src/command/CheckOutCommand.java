package command;

import model.Reserva;
import service.HotelService;
import state.EstadoOcupada;

public class CheckOutCommand implements Command {
    private HotelService hotelService;
    private Reserva reserva;

    public CheckOutCommand(HotelService hotelService, Reserva reserva) {
        this.hotelService = hotelService;
        this.reserva = reserva;
    }

    @Override
    public void execute() {
        hotelService.realizarCheckOut(reserva);
    }

    @Override
    public void undo() {
        reserva.getHabitacion().setEstado(new EstadoOcupada());
    }
}
