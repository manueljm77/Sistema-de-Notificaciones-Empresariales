package records;

public record NotificacionSMS(String telefono, String mensaje)

        implements Notificacion {

    public NotificacionSMS {

        if (telefono == null || !telefono.matches("\\d{10}")) {
            throw new IllegalArgumentException("El número de teléfono debe contener 10 dígitos");

        }
        if (mensaje == null || mensaje.isEmpty()) {
            throw new IllegalArgumentException("El mensaje no debe estar vacio");
        }
    }
}
