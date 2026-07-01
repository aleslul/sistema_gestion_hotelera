package observer;

/*
 Representa a los objetos que recibirán notificaciones
 cuando ocurra un cambio en el sistema.
 */
public interface Observador {
    void actualizar(String mensaje);
}