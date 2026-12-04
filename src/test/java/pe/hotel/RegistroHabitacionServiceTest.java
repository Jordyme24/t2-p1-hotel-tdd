package pe.hotel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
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

    @Test
    @DisplayName("Caso 3: Rechazar una fecha de reserva que no es mayor a la actual")
    void shouldRejectNonFutureReservationDate() {
        LocalDate hoy = LocalDate.of(2026, 12, 3);
        when(proveedorFecha.hoy()).thenReturn(hoy);

        String mensaje = servicio.registrar("101", "Carlos", hoy);

        assertEquals("Debe ingresar una fecha valida", mensaje);
    }

    @Test
    @DisplayName("Caso 4: Rechazar un campo en blanco")
    void shouldRejectBlankField() {
        String mensaje = servicio.registrar("", "Carlos", FECHA_FUTURA);

        assertEquals("Debe ingresar los datos requeridos", mensaje);
    }

    @Test
    @DisplayName("Caso 5: Registrar la habitación con datos válidos")
    void shouldRegisterRoomWithValidData() {
        LocalDate hoy = LocalDate.of(2026, 12, 3);
        when(proveedorFecha.hoy()).thenReturn(hoy);

        String mensaje = servicio.registrar("101", "Carlos", FECHA_FUTURA);

        assertEquals("El registro ha sido exitoso", mensaje);
        verify(repositorio).guardar("101", "Carlos", FECHA_FUTURA);
    }
}
