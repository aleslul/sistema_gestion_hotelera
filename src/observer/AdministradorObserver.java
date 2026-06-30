package observer;

public class AdministradorObserver implements Observador {
    @Override
    public void actualizar(String mensaje) {
        System.out.println("[ADMIN] " + mensaje);
    }
}
