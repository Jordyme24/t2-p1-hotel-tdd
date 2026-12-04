package pe.hotel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
@ExtendWith(MockitoExtension.class)

public class RegistroHabitacionServiceTest {
    private static final LocalDate FECHA_FUTURA = LocalDate.of(2026, 12, 20);

    @Mock
    private HabitacionRepositorio repositorio;
    @Mock
    private ProveedorFecha proveedorFecha;
    private RegistroHabitacionService servicio;
    @BeforeEach
    void setUp() {
        servicio = new RegistroHabitacionService(repositorio, proveedorFecha);
    }
    @Test
    @DisplayName("Caso 1: Rechazar una habitación inválida")
    void shouldRejectInvalidRoomNumber() {
        String mensaje = servicio.registrar("401", "Carlos", FECHA_FUTURA);

        assertEquals("Ingrese una habitación valida", mensaje);
    }

    @Test
    @DisplayName("Caso 2: Rechazar un nombre de cliente con menos de cuatro caracteres")
    void shouldRejectShortClientName() {
        String mensaje = servicio.registrar("101", "Ana", FECHA_FUTURA);

        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                mensaje
        );
    }
}
