package test;
/*
Sistema de Notificaciones Empresariales
* @Darell Jair Agustiniano Cruz
* */
import Notification.EmailNotification;
import Notification.Notification;
import Notification.PushNotification;
import Notification.SmsNotification;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        /*Arrays
        Las notificaciones deberán almacenarse en un arreglo de objetos utilizando la siguiente estructura:
        Notification[] notifications;
        El arreglo contendrá instancias de cualquiera de los tres tipos de notificaciones.*/
        Notification[] notifications = {
                new EmailNotification("Correo1@dominio1.com","Curso de Java","Entrega de Test"),
                new EmailNotification("Darell@hitts.com","ALERTA","Curso de Java Matunino"),
                new SmsNotification("7445877470", "Registra tu linea"),
                new SmsNotification("1234567890", "Recarga de saldo"),
                new PushNotification("toke001", "Bienvenido"),
                new PushNotification("token002", "Adios")
        };

        int emails = 0, sms = 0, push = 0;
         /*Procesamiento del Sistema
        Una vez creado el arreglo de notificaciones, el sistema deberá recorrer todos sus elementos para identificar el tipo de cada uno.
        Durante dicho recorrido se deberán contabilizar las siguientes estadísticas:
        •	Cantidad de notificaciones de correo electrónico.
        •	Cantidad de notificaciones SMS.
        •	Cantidad de notificaciones Push.
        El procesamiento deberá aprovechar el polimorfismo y el patrón de coincidencia de tipos mediante un switch moderno.*/
        for (Notification notification : notifications) {
            /*/*Switch Moderno
            El procesamiento del arreglo deberá realizarse utilizando el switch moderno con Pattern Matching disponible en Java 21.
            No deberá utilizarse una cadena de sentencias if-else ni operadores instanceof    tradicionales.*/
            switch (notification) {
                case EmailNotification e -> emails++;

                case SmsNotification s -> sms++;

                case PushNotification p -> push++;

                default -> throw new IllegalStateException("Error: " + notification);
            }
        }

         /*Salida Esperada
        Al finalizar el procesamiento del arreglo, el sistema deberá mostrar un resumen estadístico similar al siguiente:
        ========= RESUMEN =========
        Correos enviados:  4
        SMS enviados: 3
        Push enviados: 5
        Total: 12*/
        System.out.println("======RESUMEN====== \n" +
                "Correos enviados: " + emails +
                "\nSMS enviados: " + sms +
                "\nPush enviados: " + push +
                "\nTotal notificaciones enviadas: " + notifications.length);

        //Imprtime toda la informacion que esta guardada en el arreglo
        for (Notification notification : notifications) {
            System.out.println(notification);
        }

    }
}
