package pe.hotel;

import java.time.LocalDate;

public class RegistroHabitacionService {

    static final String MSG_HABITACION_INVALIDA = "Ingrese una habitación valida";
    static final String MSG_CLIENTE_INVALIDO =
            "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
    static final String MSG_FECHA_INVALIDA = "Debe ingresar una fecha valida";

    private final HabitacionRepositorio repositorio;
    private final ProveedorFecha proveedorFecha;

    public RegistroHabitacionService(HabitacionRepositorio repositorio,
                                     ProveedorFecha proveedorFecha) {
        this.repositorio = repositorio;
        this.proveedorFecha = proveedorFecha;
    }

    public String registrar(String habitacion, String cliente, LocalDate fechaReserva) {
        if (!esHabitacionValida(habitacion)) {
            return MSG_HABITACION_INVALIDA;
        }
        if (!esClienteValido(cliente)) {
            return MSG_CLIENTE_INVALIDO;
        }
        if (!esFechaValida(fechaReserva)) {
            return MSG_FECHA_INVALIDA;
        }
        return null;
    }

    private boolean esHabitacionValida(String habitacion) {
        return habitacion.matches("[123][0-9]{2}");
    }

    private boolean esClienteValido(String cliente) {
        return cliente.chars().filter(Character::isLetter).count() >= 4;
    }

    private boolean esFechaValida(LocalDate fechaReserva) {
        return fechaReserva.isAfter(proveedorFecha.hoy());
    }
}