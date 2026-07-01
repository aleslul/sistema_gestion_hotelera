package command;

import model.Reserva;
import service.HotelService;
import state.EstadoOcupada;
// Aplica el mismo criterio de ReservarCommand con execute y undo
public class CheckOutCommand implements Command {
    private HotelService hotelService;
    private Reserva reserva;

    public CheckOutCommand(HotelService hotelService, Reserva reserva) {
        this.hotelService = hotelService;
        this.reserva = reserva;
    }
// Ejecuta el proceso de check-out
    @Override
    public void execute() {
        hotelService.realizarCheckOut(reserva);
    }
// Revierte el check-out restaurando el estado anterior de la habitación
    @Override
    public void undo() {
        reserva.getHabitacion().setEstado(new EstadoOcupada());
    }
}
