package command;

import model.Reserva;
import service.HotelService;
import state.EstadoReservada;
//Aplica el mismo criterio que ReservarCommand
public class CancelarReservaCommand implements Command {

    private HotelService hotelService;
    private Reserva reserva;

    public CancelarReservaCommand(HotelService hotelService, Reserva reserva) {
        this.hotelService = hotelService;
        this.reserva = reserva;
    }

    @Override
    public void execute() {
        hotelService.cancelarReserva(reserva);
    }

    @Override
    public void undo() {
        reserva.getHabitacion().setEstado(new EstadoReservada());
    }
}
