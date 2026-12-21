# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio **para** liberar el horario y no ocupar cupos que ya no usaré.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado una reserva activa del estudiante y una hora dentro del plazo permitido, cuando el estudiante solicita cancelar la reserva, entonces la reserva queda cancelada.
  [NECESITA ACLARACIÓN: ¿con cuánta anticipación mínima se puede cancelar una reserva?]
  [NECESITA ACLARACIÓN: después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?]
- **CA-07 · Cancelación tardía.** Dado una reserva activa y una hora fuera del plazo de cancelación permitido, cuando el estudiante intenta cancelar la reserva, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR]».
- **CA-08 · Reserva de otra persona.** Dado una reserva registrada a nombre de otro estudiante, cuando un estudiante intenta cancelarla, entonces el sistema rechaza o aplica la regla definida de cancelación.
  [NECESITA ACLARACIÓN: ¿puede un estudiante cancelar la reserva de otro? ¿Qué mensaje se muestra?]
- **CA-09 · Reserva inexistente.** Dado un identificador de reserva que no existe o ya fue cancelada, cuando se solicita cancelar la reserva, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR]».

## Fuera de alcance

- Modificar la fecha, hora o laboratorio de una reserva existente (reprogramar).
