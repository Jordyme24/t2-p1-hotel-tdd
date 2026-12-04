package pe.hotel;

import java.time.LocalDate;

public interface HabitacionRepositorio {
    void guardar(String habitacion, String cliente, LocalDate fechaReserva);
}
