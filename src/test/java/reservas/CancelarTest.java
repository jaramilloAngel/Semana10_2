package reservas;

import org.junit.Test;
import static org.junit.Assert.*;

import java.time.LocalDateTime;

public class CancelarTest {

    @Test
    // Verifica: CA-06
    public void cancelarConUnaHoraDeAnticipacion() {
        ServicioReservas servicio = new ServicioReservas();

        LocalDateTime inicio = LocalDateTime.of(2026, 12, 22, 10, 0);
        LocalDateTime ahora = LocalDateTime.of(2026, 12, 22, 9, 0);

        int idReserva = 1;
        String estudiante = "estudiante1";

        // Se asume que la reserva fue creada previamente.
        servicio.cancelar(idReserva, estudiante, ahora);
    }

    @Test
    // Verifica: CA-07
    public void rechazarCancelacionTardia() {
        ServicioReservas servicio = new ServicioReservas();

        LocalDateTime ahora = LocalDateTime.of(2026, 12, 22, 9, 1);

        IllegalArgumentException excepcion = assertThrows(
            IllegalArgumentException.class,
            () -> servicio.cancelar(
                1,
                "estudiante1",
                ahora
            )
        );

        assertEquals(
            "Solo se puede cancelar con al menos una hora de anticipación",
            excepcion.getMessage()
        );
    }

    @Test
    // Verifica: CA-08
    public void rechazarCancelacionDeReservaDeOtraPersona() {
        ServicioReservas servicio = new ServicioReservas();

        LocalDateTime ahora = LocalDateTime.of(2026, 12, 22, 8, 0);

        IllegalArgumentException excepcion = assertThrows(
            IllegalArgumentException.class,
            () -> servicio.cancelar(
                1,
                "estudiante2",
                ahora
            )
        );

        assertEquals(
            "Solo quien hizo la reserva puede cancelarla",
            excepcion.getMessage()
        );
    }

    @Test
    // Verifica: CA-09
    public void rechazarCancelacionDeReservaInexistente() {
        ServicioReservas servicio = new ServicioReservas();

        LocalDateTime ahora = LocalDateTime.of(2026, 12, 22, 8, 0);

        IllegalArgumentException excepcion = assertThrows(
            IllegalArgumentException.class,
            () -> servicio.cancelar(
                999,
                "estudiante1",
                ahora
            )
        );

        assertEquals(
            "La reserva no existe",
            excepcion.getMessage()
        );
    }
}
