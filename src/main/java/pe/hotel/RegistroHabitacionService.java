package pe.hotel;

import java.time.LocalDate;

public class RegistroHabitacionService {
    private final HabitacionRepositorio repositorio;
    private final ProveedorFecha proveedorFecha;

    public RegistroHabitacionService(HabitacionRepositorio repositorio,
                                     ProveedorFecha proveedorFecha) {
        this.repositorio = repositorio;
        this.proveedorFecha = proveedorFecha;
    }

    public String registrar(String habitacion, String cliente, LocalDate fechaReserva) {
        if (!habitacion.matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }
        if (cliente.chars().filter(Character::isLetter).count() < 4) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!fechaReserva.isAfter(proveedorFecha.hoy())) {
            return "Debe ingresar una fecha valida";
        }
        return null;
    }

}
