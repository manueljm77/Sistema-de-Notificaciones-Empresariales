package records;

import records.Notificacion;

public sealed interface Notificacion permits
        NotificacionCorreoElectronico,
        NotificacionPush,
        NotificacionSMS {

}
