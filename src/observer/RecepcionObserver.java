package observer;

public class RecepcionObserver implements Observador {
    @Override
    public void actualizar(String mensaje) {
        System.out.println("[RECEPCION] " + mensaje);
    }
}
