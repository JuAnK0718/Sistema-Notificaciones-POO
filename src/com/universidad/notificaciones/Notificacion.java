package com.universidad.notificaciones;

import java.time.LocalDateTime;

enum EstadoNotificacion {
    PENDIENTE, ENVIADO, FALLIDO
}

enum TipoSituacion {
    CALIFICACIONES, PAGO_MATRICULA, CANCELACION_CLASE, EVENTO_ACADEMICO
}

public abstract class Notificacion {
    private String codigo;
    private Usuario destinatario;
    private String mensaje;
    private LocalDateTime fechaEnvio;
    private EstadoNotificacion estado;
    private TipoSituacion situacion;

    public Notificacion(String codigo, Usuario destinatario, String mensaje, TipoSituacion situacion) {
        this.codigo = codigo;
        this.destinatario = destinatario;
        this.mensaje = mensaje;
        this.situacion = situacion;
        this.fechaEnvio = LocalDateTime.now();
        this.estado = EstadoNotificacion.PENDIENTE;
    }

    public abstract void enviar();

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Usuario getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(Usuario destinatario) {
        this.destinatario = destinatario;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public LocalDateTime getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(LocalDateTime fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public EstadoNotificacion getEstado() {
        return estado;
    }

    public void setEstado(EstadoNotificacion estado) {
        this.estado = estado;
    }

    public TipoSituacion getSituacion() {
        return situacion;
    }

    public void setSituacion(TipoSituacion situacion) {
        this.situacion = situacion;
    }

    @Override
    public String toString() {
        return "Notificacion{" +
                "codigo='" + codigo + '\'' +
                ", destinatario=" + destinatario +
                ", mensaje='" + mensaje + '\'' +
                ", fechaEnvio=" + fechaEnvio +
                ", estado=" + estado +
                ", situacion=" + situacion +
                '}';
    }
}