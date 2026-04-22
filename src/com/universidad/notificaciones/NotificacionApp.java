package com.universidad.notificaciones;

public class NotificacionApp extends Notificacion {

    public NotificacionApp(String codigo, Usuario destinatario, String mensaje, TipoSituacion situacion) {
        super(codigo, destinatario, mensaje, situacion);
    }

    @Override
    public void enviar() {
        System.out.println(" [APP PUSH] Notificando al dispositivo: " + getDestinatario().getIdDispositivo());
        System.out.println("Alerta (" + getSituacion() + "): " + getMensaje());
        this.setEstado(EstadoNotificacion.ENVIADO);
        System.out.println("Estado: " + this.getEstado() + "\n");
    }

    @Override
    public String toString() {
        return "NotificacionApp{} " + super.toString();
    }
}