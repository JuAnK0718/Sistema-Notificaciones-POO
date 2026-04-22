package com.universidad.notificaciones;

public class NotificacionSMS extends Notificacion {

    public NotificacionSMS(String codigo, Usuario destinatario, String mensaje, TipoSituacion situacion) {
        super(codigo, destinatario, mensaje, situacion);
    }

    @Override
    public void enviar() {
        System.out.println(" [SMS] Enviando al número: " + getDestinatario().getTelefono());
        System.out.println("Motivo: " + getSituacion() + " | Mensaje: " + getMensaje());
        this.setEstado(EstadoNotificacion.ENVIADO);
        System.out.println("Estado: " + this.getEstado() + "\n");
    }

    @Override
    public String toString() {
        return "NotificacionSMS{} " + super.toString();
    }
}