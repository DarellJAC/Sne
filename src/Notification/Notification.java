package Notification;
/*Todas las notificaciones deberán implementar una interfaz sellada.
La interfaz deberá permitir únicamente las siguientes implementaciones:
•	EmailNotification
•	SmsNotification
•	PushNotification*/

public sealed interface Notification permits EmailNotification, SmsNotification, PushNotification {

}
