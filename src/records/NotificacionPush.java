package records;

public record NotificacionPush(String token, String mensaje) implements Notificacion {

    public NotificacionPush {

        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException("El token no debe estar vacío");
        }
        if (mensaje == null || mensaje.isEmpty()) {
            throw new IllegalArgumentException("El mensaje no debe estar vacío");
        }
    }

}
