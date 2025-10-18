/**
 * Representa a un enfermero o enfermera del hospital.
 * Incluye un enum interno para el turno de trabajo.
 */
public class Enfermero extends Medico {

    // ===== Enum anidado =====
    public enum Turno {
        DIURNO,
        NOCTURNO
    }

    // ===== Atributos específicos =====
    private Turno turno;
    private int pacientesPorDia;
    private double tarifaDiaria;

    // ===== Constructor =====
    public Enfermero(int id, String nombreCompleto, int aniosExperiencia, Turno turno) {
        super(id, nombreCompleto, Especialidad.ENFERMERO, aniosExperiencia);
        this.turno = turno;
        this.pacientesPorDia = 10;      // promedio
        this.tarifaDiaria = (turno == Turno.NOCTURNO) ? 180.0 : 150.0; // turno nocturno mejor pagado
        setSalarioBase(calcularSalario());
    }

    // ===== Implementación del método abstracto =====
    @Override
    public double calcularSalario() {
        double pagoSemanal = pacientesPorDia * tarifaDiaria * 5; // 5 días de trabajo promedio
        double bonoExperiencia = getAniosExperiencia() * 80;
        return pagoSemanal + bonoExperiencia;
    }

    // ===== Getters/Setters =====
    public Turno getTurno() { return turno; }
    public void setTurno(Turno turno) { this.turno = turno; }

    public int getPacientesPorDia() { return pacientesPorDia; }
    public void setPacientesPorDia(int pacientesPorDia) { this.pacientesPorDia = pacientesPorDia; }

    public double getTarifaDiaria() { return tarifaDiaria; }
    public void setTarifaDiaria(double tarifaDiaria) { this.tarifaDiaria = tarifaDiaria; }
}
