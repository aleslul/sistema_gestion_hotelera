package model;

import observer.Observable;
import observer.Observador;
import state.*;

import java.util.ArrayList;
import java.util.List;

/*
 Almacena la información de la habitación e
 implementa Observable del patrón Observer,
 notificando a los observadores cada vez que cambia su estado.
 */
public class Habitacion implements Observable {
    private int numero;
    private String tipo;
    private double precio;
    private EstadoHabitacion estado;
    private List<Observador> observadores;

    /*
     Inicializa una habitación con estado disponible
     y prepara la lista de observadores.
     */
    public Habitacion(int numero, String tipo, double precio) {
        this.numero = numero;
        this.tipo = tipo;
        this.precio = precio;
        this.estado = new EstadoDisponible();
        this.observadores = new ArrayList<>();
    }

    // Solicita reservar, cancelar, checkIn y checkOut de la habitación según su estado actual.
    public void reservar() {
        estado.reservar(this);
    }

    public void cancelarReserva() {
        estado.cancelarReserva(this);
    }

    public void checkIn() {
        estado.checkIn(this);
    }

    public void checkOut() {
        estado.checkOut(this);
    }

    public void finalizarLimpieza() {
        estado.finalizarLimpieza(this);
    }

    /*
     Actualiza el estado de la habitación y notifica
     automáticamente el cambio a todos los observadores.
     */
    public void setEstado(EstadoHabitacion estado) {
        this.estado = estado;
        notificar("La habitacion " + numero + " ahora esta " + estado.getNombre());
    }

    public EstadoHabitacion getEstado() { return estado; }
    public int getNumero() { return numero; }
    public String getTipo() { return tipo; }
    public double getPrecio() { return precio; }

    // Registra o  elimina un nuevo observador para recibir notificaciones.
    @Override
    public void agregarObservador(Observador o) {
        observadores.add(o);
    }

    @Override
    public void eliminarObservador(Observador o) {
        observadores.remove(o);
    }

    @Override
    public void notificar(String mensaje) {
        for (Observador o : observadores) {
            o.actualizar(mensaje);
        }
    }

    @Override
    public String toString() {
        return "Hab. " + numero + " (" + tipo + ") - S/ " + precio + " - " + estado.getNombre();
    }
}