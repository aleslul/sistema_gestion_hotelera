# Sistema de Gestión Hotelera — RA3 Patrones

Aplicación de escritorio en Java (Swing) para gestionar habitaciones, reservas, check-in/check-out y pagos de un hotel, construida con aplicación de patrones de diseño.

## Patrones de diseño utilizados

- **State** (`state/`): el ciclo de vida de una habitación (`Disponible → Reservada → Ocupada → Limpieza → Disponible`) se modela como estados concretos que implementan `EstadoHabitacion`. Cada estado decide qué transiciones son válidas y lanza `IllegalStateException` cuando se intenta una operación inválida (ej. hacer check-in sin reserva previa).


- **Strategy** (`strategy/`): el cálculo del monto a pagar depende del método elegido (`PagoEfectivo`, `PagoTarjeta`, `PagoYape`), cada uno con su propio descuento o recargo, intercambiables en tiempo de ejecución.


- **Observer** (`observer/`): `Habitacion` implementa `Observable` y notifica a los observadores (`AdministradorObserver`, `RecepcionObserver`, `ClienteObserver`, y en la GUI `NotificationPanel`) cada vez que cambia de estado.


- **Command** (`command/`): las operaciones `ReservarCommand`, `CheckInCommand`, `CheckOutCommand` y `CancelarReservaCommand` encapsulan acciones sobre el hotel, permitiendo deshacer (`undo`) y rehacer (`redo`) a través de `CommandManager`.


- **Service** (`service/HotelService.java`): capa que coordina el modelo (`Hotel`, `Habitacion`, `Reserva`, `Pago`, `Cliente`) y valida reglas de negocio antes de delegar en los patrones anteriores.

## Estructura del proyecto

```
src/
├── Main.java                   # Punto de entrada (lanza la GUI)
├── command/                    # Patrón Command + CommandManager (undo/redo)
├── gui/                        # Interfaz gráfica en Swing
│   ├── MainFrame.java          # Ventana principal con pestañas
│   ├── RoomPanel.java          # Listado y operaciones sobre habitaciones
│   ├── ReservationPanel.java   # Alta de clientes y creación/cancelación de reservas
│   ├── PaymentPanel.java       # Listado de reservas y cambio de método de pago
│   └── NotificationPanel.java  # Log en vivo (Observer)
├── model/                      # Cliente, Habitacion, Hotel, Pago, Reserva
├── observer/                   # Patrón Observer
├── service/                    # HotelService
├── state/                      # Patrón State
└── strategy/                   # Patrón Strategy
```

## Cómo ejecutar

### Desde la terminal

```bash
cd src
javac -d out $(find . -name "*.java")
java -cp out Main
```

### Desde IntelliJ IDEA

1. Abrir la carpeta del proyecto (ya incluye `RA3_Patrones.iml` apuntando a `src` como source root).
2. Marcar `Main.java` como clase principal y ejecutar.

Requiere JDK 11 o superior (usa `java.time` y lambdas).

## Funcionalidad de la GUI

| Pestaña | Qué permite |
|---|---|
| **Habitaciones** | Ver el estado de cada habitación, hacer check-in / check-out, finalizar limpieza, y deshacer/rehacer la última acción. |
| **Reservas** | Registrar clientes nuevos, crear una reserva eligiendo habitación disponible, fechas y método de pago, y cancelar la última reserva creada. |
| **Pagos** | Ver todas las reservas con su total calculado y cambiar el método de pago de una reserva existente. |
| **Notificaciones** | Log en tiempo real de cada cambio de estado de cualquier habitación (patrón Observer en acción). |

## Integrantes

- **Alessandro Becerra Montrengro**
- **Enzo Giovanny Becerra Montejo**
- **Santiago Benjamin Huamán Reyes**
- **Carlos Wilmer Martinez Cruz**
- **Fernando Jacob Wong Diaz**