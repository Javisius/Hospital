/**
 * Representa a un cirujano dentro del hospital.
 * Hereda de Medico y define su propio cálculo de salario.
 */
public class Cirujano extends Medico {

    // ===== Atributos específicos =====
    private int horasCirugiaPorSemana;
    private double tarifaPorHora;
    private double bonoRiesgo;

    // ===== Constructor =====
    public Cirujano(int id, String nombreCompleto, int aniosExperiencia) {
        super(id, nombreCompleto, Especialidad.CIRUJANO, aniosExperiencia);
        this.horasCirugiaPorSemana = 25;  // promedio semanal
        this.tarifaPorHora = 550.0;       // tarifa por hora
        this.bonoRiesgo = 2000.0;         // bono fijo por especialidad
        setSalarioBase(calcularSalario());
    }

    // ===== Implementación del método abstracto =====
    @Override
    public double calcularSalario() {
        double pagoHoras = horasCirugiaPorSemana * tarifaPorHora;
        double bonoExperiencia = getAniosExperiencia() * 150;
        return pagoHoras + bonoRiesgo + bonoExperiencia;
    }

    // ===== Getters/Setters =====
    public int getHorasCirugiaPorSemana() { return horasCirugiaPorSemana; }
    public void setHorasCirugiaPorSemana(int horasCirugiaPorSemana) { this.horasCirugiaPorSemana = horasCirugiaPorSemana; }

    public double getTarifaPorHora() { return tarifaPorHora; }
    public void setTarifaPorHora(double tarifaPorHora) { this.tarifaPorHora = tarifaPorHora; }

    public double getBonoRiesgo() { return bonoRiesgo; }
    public void setBonoRiesgo(double bonoRiesgo) { this.bonoRiesgo = bonoRiesgo; }
}

