package records;

public class Main {

    public static void main(String[] args) {

        Notificacion[] notificationes = {

                new NotificacionCorreoElectronico(
                        "jmjm@empresa.com",
                        "Bienvenido",
                        "Gracias por registrarte"),

                new NotificacionSMS(
                        "5512345678",
                        "Código 1234"),

                new NotificacionPush(
                        "token896543",
                        "Nueva promoción"),

                new NotificacionCorreoElectronico(
                        "Patricia@empresa.com",
                        "Factura",
                        "Su factura está disponible"),

                new NotificacionSMS(
                        "0825471",
                        "Su pedido llegó"),

                new NotificacionPush(
                        "token45345",
                        "Actualización disponible"),

                new NotificacionCorreoElectronico(
                        "Raul@empresa.com",
                        "Reunion",
                        "Tiene una cita mañana"),

                new NotificacionPush(
                        "xyz987abc",
                        "Nueva oferta"),

                new NotificacionSMS(
                        "5598765432",
                        "Pago recibido"),

                new NotificacionCorreoElectronico(
                        "Miriam@empresa.com",
                        "Promoción",
                        "50% de descuento"),

                new NotificacionPush(
                        "token85",
                        "Mensaje importante"),

                new NotificacionPush(
                        "token999",
                        "Su envío salió")
        };

        int correos = 0;
        int sms = 0;
        int push = 0;

        for (Notificacion notificacion : notificationes) {

            switch (notificacion) {

                case NotificacionCorreoElectronico e -> {
                    correos++;
                    System.out.println("correos -> " + e);
                }

                case NotificacionSMS s -> {
                    sms++;
                    System.out.println("SMS -> " + s);
                }

                case NotificacionPush p -> {
                    push++;
                    System.out.println("PUSH -> " + p);
                }
            }
        }

        System.out.println();
        System.out.println("========= RESUMEN =========");
        System.out.println("Correos enviados: " + correos);
        System.out.println("SMS enviados: " + sms);
        System.out.println("Push enviados: " + push);
        System.out.println("Total: " + notificationes.length);
    }
}
