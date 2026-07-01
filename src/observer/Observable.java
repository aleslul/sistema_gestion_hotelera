package observer;

/*
 Define las operaciones que debe implementar cualquier clase
 capaz de gestionar y notificar observadores.
 */
public interface Observable {
    // Registra un nuevo observador para recibir notificaciones.
    void agregarObservador(Observador observador);

    void eliminarObservador(Observador observador);

    // Envía un mensaje a todos los observadores registrados.
    void notificar(String mensaje);
}