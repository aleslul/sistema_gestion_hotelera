package gui;

import command.CancelarReservaCommand;
import command.CommandManager;
import command.ReservarCommand;
import model.Cliente;
import model.Habitacion;
import model.Hotel;
import model.Reserva;
import service.HotelService;
import strategy.EstrategiaPago;
import strategy.PagoEfectivo;
import strategy.PagoTarjeta;
import strategy.PagoYape;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public class ReservationPanel extends JPanel {

    private final Hotel hotel;
    private final HotelService hotelService;
    private final CommandManager commandManager;

    private JComboBox<Cliente> comboCliente;
    private JComboBox<Habitacion> comboHabitacion;
    private JComboBox<String> comboPago;
    private JSpinner spinnerIngreso;
    private JSpinner spinnerSalida;
    private JTextArea resultado;

    public ReservationPanel(Hotel hotel, HotelService hotelService, CommandManager commandManager) {
        this.hotel = hotel;
        this.hotelService = hotelService;
        this.commandManager = commandManager;

        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titulo = new JLabel("Nueva reserva");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 14f));
        add(titulo, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        comboCliente = new JComboBox<>();
        comboHabitacion = new JComboBox<>();
        comboPago = new JComboBox<>(new String[]{"Efectivo", "Tarjeta", "Yape"});

        spinnerIngreso = new JSpinner(new SpinnerDateModel());
        spinnerIngreso.setEditor(new JSpinner.DateEditor(spinnerIngreso, "yyyy-MM-dd"));
        spinnerSalida = new JSpinner(new SpinnerDateModel());
        spinnerSalida.setEditor(new JSpinner.DateEditor(spinnerSalida, "yyyy-MM-dd"));

        int fila = 0;
        gbc.gridx = 0; gbc.gridy = fila; form.add(new JLabel("Cliente:"), gbc);
        gbc.gridx = 1; form.add(comboCliente, gbc);
        JButton btnNuevoCliente = new JButton("+ Nuevo");
        btnNuevoCliente.addActionListener(e -> nuevoCliente());
        gbc.gridx = 2; form.add(btnNuevoCliente, gbc);

        fila++;
        gbc.gridx = 0; gbc.gridy = fila; form.add(new JLabel("Habitacion:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; form.add(comboHabitacion, gbc); gbc.gridwidth = 1;

        fila++;
        gbc.gridx = 0; gbc.gridy = fila; form.add(new JLabel("Fecha ingreso:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; form.add(spinnerIngreso, gbc); gbc.gridwidth = 1;

        fila++;
        gbc.gridx = 0; gbc.gridy = fila; form.add(new JLabel("Fecha salida:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; form.add(spinnerSalida, gbc); gbc.gridwidth = 1;

        fila++;
        gbc.gridx = 0; gbc.gridy = fila; form.add(new JLabel("Metodo de pago:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; form.add(comboPago, gbc); gbc.gridwidth = 1;

        add(form, BorderLayout.WEST);

        resultado = new JTextArea();
        resultado.setEditable(false);
        resultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        add(new JScrollPane(resultado), BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnReservar = new JButton("Reservar");
        JButton btnCancelar = new JButton("Cancelar ultima reserva");
        JButton btnUndo = new JButton("Deshacer");
        JButton btnRedo = new JButton("Rehacer");
        JButton btnRefrescar = new JButton("Refrescar");

        btnReservar.addActionListener(e -> reservar());
        btnCancelar.addActionListener(e -> cancelarUltima());
        btnUndo.addActionListener(e -> { commandManager.undo(); refrescar(); });
        btnRedo.addActionListener(e -> { commandManager.redo(); refrescar(); });
        btnRefrescar.addActionListener(e -> refrescar());

        botones.add(btnReservar);
        botones.add(btnCancelar);
        botones.add(btnUndo);
        botones.add(btnRedo);
        botones.add(btnRefrescar);
        add(botones, BorderLayout.SOUTH);

        refrescar();
    }

    private Reserva ultimaReserva;

    private EstrategiaPago estrategiaSeleccionada() {
        switch ((String) comboPago.getSelectedItem()) {
            case "Tarjeta": return new PagoTarjeta();
            case "Yape": return new PagoYape();
            default: return new PagoEfectivo();
        }
    }

    private void nuevoCliente() {
        JTextField nombre = new JTextField();
        JTextField dni = new JTextField();
        JTextField telefono = new JTextField();
        JPanel panel = new JPanel(new GridLayout(3, 2, 4, 4));
        panel.add(new JLabel("Nombre:")); panel.add(nombre);
        panel.add(new JLabel("DNI:")); panel.add(dni);
        panel.add(new JLabel("Telefono:")); panel.add(telefono);

        int op = JOptionPane.showConfirmDialog(this, panel, "Nuevo cliente", JOptionPane.OK_CANCEL_OPTION);
        if (op == JOptionPane.OK_OPTION) {
            try {
                int tel = telefono.getText().trim().isEmpty() ? 0 : Integer.parseInt(telefono.getText().trim());
                Cliente c = new Cliente(hotel.getClientes().size() + 1, nombre.getText().trim(), dni.getText().trim(), tel);
                hotel.agregarCliente(c);
                refrescar();
                comboCliente.setSelectedItem(c);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El telefono debe ser numerico.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void reservar() {
        Cliente cliente = (Cliente) comboCliente.getSelectedItem();
        Habitacion habitacion = (Habitacion) comboHabitacion.getSelectedItem();
        if (cliente == null || habitacion == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente y una habitacion disponible.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        LocalDateTime ingreso = toLocalDateTime((Date) spinnerIngreso.getValue());
        LocalDateTime salida = toLocalDateTime((Date) spinnerSalida.getValue());
        EstrategiaPago estrategia = estrategiaSeleccionada();

        ReservarCommand comando = new ReservarCommand(hotelService, cliente, habitacion, ingreso, salida, estrategia);
        try {
            commandManager.executeCommand(comando);
            ultimaReserva = comando.getReserva();
            resultado.setText(
                    "Reserva creada\n" +
                    "Codigo: " + ultimaReserva.getCodigo() + "\n" +
                    "Cliente: " + cliente.getNombre() + "\n" +
                    "Habitacion: " + habitacion.getNumero() + " (" + habitacion.getTipo() + ")\n" +
                    "Metodo de pago: " + estrategia.getNombre() + "\n" +
                    "Total a pagar: S/ " + String.format("%.2f", ultimaReserva.getTotal())
            );
        } catch (IllegalStateException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "No se pudo reservar", JOptionPane.ERROR_MESSAGE);
        }
        refrescar();
    }

    private void cancelarUltima() {
        if (ultimaReserva == null) {
            JOptionPane.showMessageDialog(this, "Aun no has creado ninguna reserva en esta sesion.",
                    "Sin reserva", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            commandManager.executeCommand(new CancelarReservaCommand(hotelService, ultimaReserva));
            resultado.setText("Reserva " + ultimaReserva.getCodigo() + " cancelada.");
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "No se pudo cancelar", JOptionPane.ERROR_MESSAGE);
        }
        refrescar();
    }

    private LocalDateTime toLocalDateTime(Date date) {
        return date.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime();
    }

    public void refrescar() {
        Cliente clienteSel = (Cliente) comboCliente.getSelectedItem();
        comboCliente.removeAllItems();
        for (Cliente c : hotel.getClientes()) {
            comboCliente.addItem(c);
        }
        if (clienteSel != null) comboCliente.setSelectedItem(clienteSel);

        comboHabitacion.removeAllItems();
        List<Habitacion> habitaciones = hotel.getHabitaciones();
        for (Habitacion h : habitaciones) {
            if (h.getEstado().getNombre().equals("Disponible")) {
                comboHabitacion.addItem(h);
            }
        }
    }
}
