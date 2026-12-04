package pe.hotel;

import java.time.LocalDate;

public class RegistroHabitacionService {

    static final String MSG_HABITACION_INVALIDA = "Ingrese una habitación valida";
    static final String MSG_CLIENTE_INVALIDO =
            "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
    static final String MSG_FECHA_INVALIDA = "Debe ingresar una fecha valida";
    static final String MSG_CAMPOS_REQUERIDOS = "Debe ingresar los datos requeridos";
    static final String MSG_REGISTRO_EXITOSO = "El registro ha sido exitoso";

    private final HabitacionRepositorio repositorio;
    private final ProveedorFecha proveedorFecha;

    public RegistroHabitacionService(HabitacionRepositorio repositorio,
                                     ProveedorFecha proveedorFecha) {
        this.repositorio = repositorio;
        this.proveedorFecha = proveedorFecha;
    }

    public String registrar(String habitacion, String cliente, LocalDate fechaReserva) {

        if (estaEnBlanco(habitacion) || estaEnBlanco(cliente) || fechaReserva == null) {
            return MSG_CAMPOS_REQUERIDOS;
        }
        if (!esHabitacionValida(habitacion)) {
            return MSG_HABITACION_INVALIDA;
        }
        if (!esClienteValido(cliente)) {
            return MSG_CLIENTE_INVALIDO;
        }
        if (!esFechaValida(fechaReserva)) {
            return MSG_FECHA_INVALIDA;
        }
        repositorio.guardar(habitacion, cliente, fechaReserva);
        return MSG_REGISTRO_EXITOSO;
    }

    private boolean estaEnBlanco(String valor) {
        return valor == null || valor.isBlank();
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