package observer;

/*
 Observador que representa al administrador del sistema.
 Permite conocer los eventos importantes ocurridos en el hotel.
 */
public class AdministradorObserver implements Observador {
    @Override
    public void actualizar(String mensaje) {
        System.out.println("[ADMIN] " + mensaje);
    }
}