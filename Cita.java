import java.time.LocalDateTime;

/**
 * Representa una cita médica en el hospital.
 * No tiene impresiones ni interacción con el usuario.
 */
public class Cita {

    // ===== Enums anidados =====
    public enum TipoCita {
        GENERAL,
        CIRUGIA,
        RADIOLOGIA,
        FARMACIA,
        TERAPIA
    }

    public enum EstadoCita {
        PENDIENTE,
        CONFIRMADA,
        CANCELADA
    }

    // ===== Atributos =====
    private final int idCita;
    private final Medico medicoAsignado;
    private final String nombrePaciente;
    private final LocalDateTime fechaHora;
    private final TipoCita tipo;
    private EstadoCita estado;

    // ===== Constructor =====
    public Cita(int idCita, Medico medicoAsignado, String nombrePaciente,
                LocalDateTime fechaHora, TipoCita tipo) {
        this.idCita = idCita;
        this.medicoAsignado = medicoAsignado;
        this.nombrePaciente = nombrePaciente;
        this.fechaHora = fechaHora;
        this.tipo = tipo;
        this.estado = EstadoCita.PENDIENTE;
    }

    // ===== Getters/Setters =====
    public int getIdCita() { return idCita; }
    public Medico getMedicoAsignado() { return medicoAsignado; }
    public String getNombrePaciente() { return nombrePaciente; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public TipoCita getTipo() { return tipo; }
    public EstadoCita getEstado() { return estado; }
    public void setEstado(EstadoCita estado) { this.estado = estado; }

    // ===== Métodos de utilidad =====
    public boolean estaEnConflictoCon(Cita otra) {
        // Retorna true si el mismo médico tiene otra cita en el mismo horario.
        return this.medicoAsignado.getId() == otra.medicoAsignado.getId()
                && this.fechaHora.equals(otra.fechaHora);
    }
}
