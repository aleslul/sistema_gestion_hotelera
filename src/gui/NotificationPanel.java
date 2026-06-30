package gui;

import observer.Observador;

import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class NotificationPanel extends JPanel implements Observador {

    private JTextArea logArea;
    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm:ss");

    public NotificationPanel() {
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titulo = new JLabel("Notificaciones del sistema");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 14f));
        add(titulo, BorderLayout.NORTH);

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        add(new JScrollPane(logArea), BorderLayout.CENTER);

        JButton limpiar = new JButton("Limpiar log");
        limpiar.addActionListener(e -> logArea.setText(""));
        JPanel sur = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        sur.add(limpiar);
        add(sur, BorderLayout.SOUTH);
    }

    @Override
    public void actualizar(String mensaje) {
        String hora = LocalTime.now().format(HORA);
        logArea.append("[" + hora + "] " + mensaje + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
}
