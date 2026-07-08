package Notification;

import Notification.Notification;

/*Notificación Push
Debe almacenar: Token del dispositivo y mensaje.*/
public record PushNotification(String token, String message) implements Notification {
    /*Regla de validación
    El token no podrá ser nulo ni estar vacío.
    Ejemplo válido: abc123xyz987
    Ejemplo inválido: ""*/
    public PushNotification {
        if (token == null || token.isBlank()) {
            throw new IllegalArgumentException(
                    "El token no puede estar nulo ni vacio"
            );
        }
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException(
              "El mensaje no puede estar vacio"
            );
        }
    }
}
