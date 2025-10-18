/**
 * Representa a un médico general dentro del hospital.
 * Hereda de Medico y define su propio cálculo de salario.
 */
public class MedicoGeneral extends Medico {

    // ===== Atributos específicos =====
    private int pacientesPorSemana;
    private double tarifaPorPaciente;

    // ===== Constructor =====
    public MedicoGeneral(int id, String nombreCompleto, int aniosExperiencia) {
        super(id, nombreCompleto, Especialidad.GENERAL, aniosExperiencia);
        this.pacientesPorSemana = 40;    // valor promedio
        this.tarifaPorPaciente = 120.0;  // tarifa base
        setSalarioBase(calcularSalario());
    }

    // ===== Implementación del método abstracto =====
    @Override
    public double calcularSalario() {
        double pagoPacientes = pacientesPorSemana * tarifaPorPaciente;
        double bonoExperiencia = getAniosExperiencia() * 100;
        return pagoPacientes + bonoExperiencia;
    }

    // ===== Getters/Setters =====
    public int getPacientesPorSemana() { return pacientesPorSemana; }
    public void setPacientesPorSemana(int pacientesPorSemana) { this.pacientesPorSemana = pacientesPorSemana; }

    public double getTarifaPorPaciente() { return tarifaPorPaciente; }
    public void setTarifaPorPaciente(double tarifaPorPaciente) { this.tarifaPorPaciente = tarifaPorPaciente; }
}
