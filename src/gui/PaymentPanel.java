package gui;

import model.Hotel;
import model.Pago;
import model.Reserva;
import strategy.EstrategiaPago;
import strategy.PagoEfectivo;
import strategy.PagoTarjeta;
import strategy.PagoYape;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;

public class PaymentPanel extends JPanel {

    private final Hotel hotel;
    private JTable tabla;
    private DefaultTableModel modelo;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public PaymentPanel(Hotel hotel) {
        this.hotel = hotel;

        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titulo = new JLabel("Pagos y reservas");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 14f));
        add(titulo, BorderLayout.NORTH);

        modelo = new DefaultTableModel(
                new Object[]{"Codigo", "Cliente", "Habitacion", "Ingreso", "Salida", "Metodo", "Total (S/)"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> comboMetodo = new JComboBox<>(new String[]{"Efectivo", "Tarjeta", "Yape"});
        JButton btnCambiar = new JButton("Cambiar metodo de pago");
        JButton btnRefrescar = new JButton("Refrescar");

        btnCambiar.addActionListener(e -> cambiarMetodo((String) comboMetodo.getSelectedItem()));
        btnRefrescar.addActionListener(e -> refrescar());

        botones.add(new JLabel("Nuevo metodo:"));
        botones.add(comboMetodo);
        botones.add(btnCambiar);
        botones.add(btnRefrescar);
        add(botones, BorderLayout.SOUTH);

        refrescar();
    }

    private void cambiarMetodo(String metodo) {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una reserva en la tabla.",
                    "Sin seleccion", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int codigo = (int) modelo.getValueAt(fila, 0);
        Reserva reserva = hotel.buscarReserva(codigo).orElse(null);
        if (reserva == null || reserva.getPago() == null) return;

        EstrategiaPago nueva;
        switch (metodo) {
            case "Tarjeta": nueva = new PagoTarjeta(); break;
            case "Yape": nueva = new PagoYape(); break;
            default: nueva = new PagoEfectivo();
        }

        Pago pago = reserva.getPago();
        pago.cambiarMetodo(nueva);
        reserva.setTotal(pago.procesarPago());
        refrescar();
    }

    public void refrescar() {
        modelo.setRowCount(0);
        for (Reserva r : hotel.getReservas()) {
            String metodo = r.getPago() != null ? r.getPago().getEstrategiaPago().getNombre() : "-";
            modelo.addRow(new Object[]{
                    r.getCodigo(),
                    r.getCliente().getNombre(),
                    r.getHabitacion().getNumero(),
                    r.getFechaIngreso().format(FMT),
                    r.getFechaSalida().format(FMT),
                    metodo,
                    String.format("%.2f", r.getTotal())
            });
        }
    }
}
