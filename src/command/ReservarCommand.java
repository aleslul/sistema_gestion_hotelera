package command;

import model.Cliente;
import model.Habitacion;
import model.Reserva;
import service.HotelService;
import strategy.EstrategiaPago;

import java.time.LocalDateTime;

public class ReservarCommand implements Command {

    private HotelService hotelService;
    private Cliente cliente;
    private Habitacion habitacion;
    private LocalDateTime ingreso;
    private LocalDateTime salida;
    private EstrategiaPago estrategiaPago;
    private Reserva reserva;

    public ReservarCommand(
            HotelService hotelService,
            Cliente cliente,
            Habitacion habitacion,
            LocalDateTime ingreso,
            LocalDateTime salida,
            EstrategiaPago estrategiaPago
    ) {
        this.hotelService = hotelService;
        this.cliente = cliente;
        this.habitacion = habitacion;
        this.ingreso = ingreso;
        this.salida = salida;
        this.estrategiaPago = estrategiaPago;
    }

    @Override
    public void execute() {
        reserva = hotelService.reservarHabitacion(cliente, habitacion, ingreso, salida, estrategiaPago);
    }

    @Override
    public void undo() {
        hotelService.cancelarReserva(reserva);
    }

    public Reserva getReserva() {
        return reserva;
    }
}
