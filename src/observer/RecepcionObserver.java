package observer;

/*
 Observador que representa al personal de recepción.
 Recibe los cambios importantes realizados en las reservas.
 */
public class RecepcionObserver implements Observador {
    @Override
    public void actualizar(String mensaje) {
        System.out.println("[RECEPCION] " + mensaje);
    }
}
