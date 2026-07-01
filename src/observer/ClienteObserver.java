package observer;

/*
 Observador que representa al cliente del hotel.
 Recibe notificaciones relacionadas con sus reservas.
 */
public class ClienteObserver implements Observador {
    @Override
    public void actualizar(String mensaje) {
        System.out.println("[CLIENTE] " + mensaje);
    }
}