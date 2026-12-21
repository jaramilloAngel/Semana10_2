# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`
- Cómo se obtiene la hora actual (ver principio 6 de la constitución): Se recibe como parámetro `LocalDateTime ahora` en `cancelar(...)`, sin llamar a `LocalDateTime.now()`.
- Qué excepción se lanza en cada criterio de rechazo (CA-07, CA-08, CA-09): `IllegalArgumentException` en CA-07 (cancelación tardía), CA-08 (reserva de otra persona) y CA-09 (reserva inexistente).

## Pruebas

- Archivo de pruebas: `src/test/java/reservas/CancelarTest.java`
