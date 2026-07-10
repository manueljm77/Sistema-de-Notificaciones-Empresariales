package records;

public record NotificacionCorreoElectronico(String destinatario, String asunto, String mensaje)

        implements Notificacion {

    public NotificacionCorreoElectronico {

        if (destinatario == null || !destinatario.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Correo electronico no valido ");
        }
        if (asunto == null || asunto.isEmpty()) {
            throw new IllegalArgumentException("El asunto no debe estar vacío");
        }
        if (mensaje == null || mensaje.isEmpty()) {
            throw new IllegalArgumentException("El mensaje no debe estar vacío");
        }
    }

}