/**
 * Representa a un terapeuta del hospital.
 * Se encarga de brindar sesiones de terapia física o psicológica.
 */
public class Terapeuta extends Medico {

    // ===== Atributos específicos =====
    private int sesionesPorSemana;
    private double pagoPorSesion;
    private double bonoAtencion;

    // ===== Constructor =====
    public Terapeuta(int id, String nombreCompleto, int aniosExperiencia) {
        super(id, nombreCompleto, Especialidad.TERAPEUTA, aniosExperiencia);
        this.sesionesPorSemana = 20;     // promedio semanal
        this.pagoPorSesion = 180.0;      // pago por sesión
        this.bonoAtencion = 1200.0;      // bono por desempeño y empatía
        setSalarioBase(calcularSalario());
    }

    // ===== Implementación del método abstracto =====
    @Override
    public double calcularSalario() {
        double pagoSesiones = sesionesPorSemana * pagoPorSesion;
        double bonoExperiencia = getAniosExperiencia() * 100;
        return pagoSesiones + bonoAtencion + bonoExperiencia;
    }

    // ===== Getters/Setters =====
    public int getSesionesPorSemana() { return sesionesPorSemana; }
    public void setSesionesPorSemana(int sesionesPorSemana) { this.sesionesPorSemana = sesionesPorSemana; }

    public double getPagoPorSesion() { return pagoPorSesion; }
    public void setPagoPorSesion(double pagoPorSesion) { this.pagoPorSesion = pagoPorSesion; }

    public double getBonoAtencion() { return bonoAtencion; }
    public void setBonoAtencion(double bonoAtencion) { this.bonoAtencion = bonoAtencion; }
}
