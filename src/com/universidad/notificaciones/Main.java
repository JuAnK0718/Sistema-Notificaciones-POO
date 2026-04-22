package com.universidad.notificaciones;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- SISTEMA DE NOTIFICACIONES UNIVERSITARIO ---\n");

        // 1. Creación de usuarios con el dominio actualizado
        Usuario estudiante1 = new Usuario("Dania", "dania@campusucc.edu.co", "+573000000000", "DEV-IPHONE-998");
        Usuario estudiante2 = new Usuario("Carlos", "carlos@campusucc.edu.co", "+573111111111", "DEV-ANDROID-002");

        // 2. Creación de notificaciones
        Notificacion emailNotas = new NotificacionEmail(
                "NT-001", estudiante1, "El sistema ha actualizado tus notas de programación.",
                TipoSituacion.CALIFICACIONES, "Publicación de Calificaciones"
        );

        Notificacion smsPago = new NotificacionSMS(
                "NT-002", estudiante2, "Recuerda que mañana vence el plazo de matrícula.",
                TipoSituacion.PAGO_MATRICULA
        );

        Notificacion appClase = new NotificacionApp(
                "NT-003", estudiante1, "La clase de Cálculo Diferencial fue cancelada.",
                TipoSituacion.CANCELACION_CLASE
        );

        // 3. Ejecución y prueba de toString()
        emailNotas.enviar();
        smsPago.enviar();
        appClase.enviar();

        // Opcional: Probar el toString() generado por IntelliJ
        System.out.println("Detalles técnicos de la última notificación:");
        System.out.println(appClase.toString());
    }
}