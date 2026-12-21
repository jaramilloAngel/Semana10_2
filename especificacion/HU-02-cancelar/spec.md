# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio **para** liberar el horario y no ocupar cupos que ya no usaré.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado una reserva activa del estudiante y una hora actual con al menos una hora de anticipación respecto al inicio (inclusive exactamente una hora antes), cuando el estudiante solicita cancelar la reserva, entonces la reserva queda cancelada, el laboratorio queda libre en ese horario y la reserva deja de contar para el límite de reservas del estudiante.
- **CA-07 · Cancelación tardía.** Dado una reserva activa y una hora actual con menos de una hora de anticipación respecto al inicio, cuando el estudiante intenta cancelar la reserva, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos una hora de anticipación».
- **CA-08 · Reserva de otra persona.** Dado una reserva registrada a nombre de otro estudiante, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente.** Dado un identificador de reserva que no existe o ya fue cancelada, cuando se solicita cancelar la reserva, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».

## Fuera de alcance

- Modificar la fecha, hora o laboratorio de una reserva existente (reprogramar).
