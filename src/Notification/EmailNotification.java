package Notification;

import Notification.Notification;

import java.util.regex.Pattern;

/*Notificación por Correo Electrónico
Debe almacenar: Dirección de correo electrónico del destinatario, asunto del mensaje y contenido del mensaje.
*/
public record EmailNotification(String email, String subject, String message) implements Notification {
    /*Regla de validación
    La dirección de correo electrónico deberá tener un formato válido.
    Ejemplo: usuario@empresa.com*/
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+\\.[A-Za-z]{2,}$");

    /*Si la dirección es inválida, deberá lanzarse una excepción.*/
    public EmailNotification {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException(
                    "Correo electronico invalido: " + email
            );
        }
    }
}
