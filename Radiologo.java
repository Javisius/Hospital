/**
 * Representa a un radiólogo del hospital.
 * Se encarga de interpretar estudios de imagen.
 */
public class Radiologo extends Medico {

    // ===== Atributos específicos =====
    private int estudiosPorSemana;
    private double pagoPorEstudio;
    private double bonoEspecializacion;

    // ===== Constructor =====
    public Radiologo(int id, String nombreCompleto, int aniosExperiencia) {
        super(id, nombreCompleto, Especialidad.RADIOLOGO, aniosExperiencia);
        this.estudiosPorSemana = 30;       // promedio
        this.pagoPorEstudio = 220.0;       // pago por imagen
        this.bonoEspecializacion = 1500.0; // bono fijo
        setSalarioBase(calcularSalario());
    }

    // ===== Implementación del método abstracto =====
    @Override
    public double calcularSalario() {
        double pagoEstudios = estudiosPorSemana * pagoPorEstudio;
        double bonoExperiencia = getAniosExperiencia() * 120;
        return pagoEstudios + bonoEspecializacion + bonoExperiencia;
    }

    // ===== Getters/Setters =====
    public int getEstudiosPorSemana() { return estudiosPorSemana; }
    public void setEstudiosPorSemana(int estudiosPorSemana) { this.estudiosPorSemana = estudiosPorSemana; }

    public double getPagoPorEstudio() { return pagoPorEstudio; }
    public void setPagoPorEstudio(double pagoPorEstudio) { this.pagoPorEstudio = pagoPorEstudio; }

    public double getBonoEspecializacion() { return bonoEspecializacion; }
    public void setBonoEspecializacion(double bonoEspecializacion) { this.bonoEspecializacion = bonoEspecializacion; }
}

