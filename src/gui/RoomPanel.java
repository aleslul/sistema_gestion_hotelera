package gui;

import command.CheckInCommand;
import command.CheckOutCommand;
import command.CommandManager;
import model.Habitacion;
import model.Hotel;
import model.Reserva;
import service.HotelService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class RoomPanel extends JPanel {

    private final Hotel hotel;
    private final HotelService hotelService;
    private final CommandManager commandManager;

    private JTable tabla;
    private DefaultTableModel modelo;

    public RoomPanel(Hotel hotel, HotelService hotelService, CommandManager commandManager) {
        this.hotel = hotel;
        this.hotelService = hotelService;
        this.commandManager = commandManager;

        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titulo = new JLabel("Habitaciones");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 14f));
        add(titulo, BorderLayout.NORTH);

        modelo = new DefaultTableModel(new Object[]{"N°", "Tipo", "Precio", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnCheckIn = new JButton("Check-In");
        JButton btnCheckOut = new JButton("Check-Out");
        JButton btnLimpieza = new JButton("Finalizar limpieza");
        JButton btnUndo = new JButton("Deshacer");
        JButton btnRedo = new JButton("Rehacer");
        JButton btnRefrescar = new JButton("Refrescar");

        btnCheckIn.addActionListener(e -> ejecutarCheckIn());
        btnCheckOut.addActionListener(e -> ejecutarCheckOut());
        btnLimpieza.addActionListener(e -> ejecutarLimpieza());
        btnUndo.addActionListener(e -> { commandManager.undo(); refrescar(); });
        btnRedo.addActionListener(e -> { commandManager.redo(); refrescar(); });
        btnRefrescar.addActionListener(e -> refrescar());

        botones.add(btnCheckIn);
        botones.add(btnCheckOut);
        botones.add(btnLimpieza);
        botones.add(btnUndo);
        botones.add(btnRedo);
        botones.add(btnRefrescar);
        add(botones, BorderLayout.SOUTH);

        refrescar();
    }

    private Habitacion habitacionSeleccionada() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una habitacion en la tabla.",
                    "Sin seleccion", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        int numero = (int) modelo.getValueAt(fila, 0);
        return hotel.buscarHabitacion(numero).orElse(null);
    }

    private Reserva reservaActiva(Habitacion habitacion) {
        List<Reserva> reservas = hotel.getReservas();
        Optional<Reserva> r = reservas.stream()
                .filter(res -> res.getHabitacion() == habitacion)
                .max(Comparator.comparingInt(Reserva::getCodigo));
        return r.orElse(null);
    }

    private void ejecutarCheckIn() {
        Habitacion h = habitacionSeleccionada();
        if (h == null) return;
        Reserva reserva = reservaActiva(h);
        if (reserva == null) {
            JOptionPane.showMessageDialog(this, "Esta habitacion no tiene una reserva registrada.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            commandManager.executeCommand(new CheckInCommand(hotelService, reserva));
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Operacion invalida", JOptionPane.ERROR_MESSAGE);
        }
        refrescar();
    }

    private void ejecutarCheckOut() {
        Habitacion h = habitacionSeleccionada();
        if (h == null) return;
        Reserva reserva = reservaActiva(h);
        if (reserva == null) {
            JOptionPane.showMessageDialog(this, "Esta habitacion no tiene una reserva registrada.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            commandManager.executeCommand(new CheckOutCommand(hotelService, reserva));
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Operacion invalida", JOptionPane.ERROR_MESSAGE);
        }
        refrescar();
    }

    private void ejecutarLimpieza() {
        Habitacion h = habitacionSeleccionada();
        if (h == null) return;
        try {
            hotelService.finalizarLimpieza(h);
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Operacion invalida", JOptionPane.ERROR_MESSAGE);
        }
        refrescar();
    }

    public void refrescar() {
        modelo.setRowCount(0);
        for (Habitacion h : hotel.getHabitaciones()) {
            modelo.addRow(new Object[]{h.getNumero(), h.getTipo(), h.getPrecio(), h.getEstado().getNombre()});
        }
    }
}
