package com.universidad.notificaciones;

public class NotificacionEmail extends Notificacion {
    private String asunto;

    public NotificacionEmail(String codigo, Usuario destinatario, String mensaje, TipoSituacion situacion, String asunto) {
        super(codigo, destinatario, mensaje, situacion);
        this.asunto = asunto;
    }

    @Override
    public void enviar() {
        System.out.println(" [EMAIL] Enviando a: " + getDestinatario().getCorreo());
        System.out.println("Asunto: " + asunto + " | Situación: " + getSituacion());
        System.out.println("Mensaje: " + getMensaje());
        this.setEstado(EstadoNotificacion.ENVIADO);
        System.out.println("Estado: " + this.getEstado() + "\n");
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    @Override
    public String toString() {
        return "NotificacionEmail{" +
                "asunto='" + asunto + '\'' +
                "} " + super.toString();
    }
}