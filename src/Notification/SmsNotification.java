package Notification;

import Notification.Notification;

/*Debe almacenar: Número telefónico y mensaje.*/
public record SmsNotification(String phoneNumber, String message) implements Notification {
    /*Regla de validación
    El número telefónico deberá contener exactamente 10 dígitos numéricos.
    Ejemplo válido: 5512345678
    Ejemplo inválido: 55123*/
    public SmsNotification {
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException(
                    "El numero de telefono debe tener 10 digitos"
            );
        }
    }
}
