package gui;

import command.CommandManager;
import model.Cliente;
import model.Habitacion;
import model.Hotel;
import service.HotelService;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        super("Sistema de Gestion Hotelera");

        Hotel hotel = new Hotel();
        HotelService hotelService = new HotelService(hotel);
        CommandManager commandManager = new CommandManager();

        NotificationPanel notificationPanel = new NotificationPanel();
        datosDeEjemplo(hotel, notificationPanel);

        RoomPanel roomPanel = new RoomPanel(hotel, hotelService, commandManager);
        ReservationPanel reservationPanel = new ReservationPanel(hotel, hotelService, commandManager);
        PaymentPanel paymentPanel = new PaymentPanel(hotel);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Habitaciones", roomPanel);
        tabs.addTab("Reservas", reservationPanel);
        tabs.addTab("Pagos", paymentPanel);
        tabs.addTab("Notificaciones", notificationPanel);

        tabs.addChangeListener(e -> {
            roomPanel.refrescar();
            reservationPanel.refrescar();
            paymentPanel.refrescar();
        });

        setLayout(new BorderLayout());
        add(tabs, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
    }

    private void datosDeEjemplo(Hotel hotel, NotificationPanel notificationPanel) {
        Habitacion h1 = new Habitacion(101, "Simple", 90.0);
        Habitacion h2 = new Habitacion(102, "Doble", 140.0);
        Habitacion h3 = new Habitacion(201, "Suite", 250.0);
        Habitacion h4 = new Habitacion(202, "Doble", 140.0);

        for (Habitacion h : new Habitacion[]{h1, h2, h3, h4}) {
            h.agregarObservador(notificationPanel);
            hotel.agregarHabitacion(h);
        }

        hotel.agregarCliente(new Cliente(1, "Ana Torres", "70011223", 987654321));
        hotel.agregarCliente(new Cliente(2, "Luis Mendoza", "70022334", 912345678));
    }
}
