package observer;

public class ClienteObserver implements Observador {
    @Override
    public void actualizar(String mensaje) {
        System.out.println("[CLIENTE] " + mensaje);
    }
}
