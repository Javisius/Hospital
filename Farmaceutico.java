/**
 * Representa a un farmacéutico del hospital.
 * Encargado de la preparación y control de medicamentos.
 */
public class Farmaceutico extends Medico {

    // ===== Atributos específicos =====
    private int recetasPreparadasPorSemana;
    private double pagoPorReceta;
    private double bonoCalidad;

    // ===== Constructor =====
    public Farmaceutico(int id, String nombreCompleto, int aniosExperiencia) {
        super(id, nombreCompleto, Especialidad.FARMACEUTICO, aniosExperiencia);
        this.recetasPreparadasPorSemana = 100; // promedio semanal
        this.pagoPorReceta = 25.0;             // pago por receta
        this.bonoCalidad = 1000.0;             // bono fijo
        setSalarioBase(calcularSalario());
    }

    // ===== Implementación del método abstracto =====
    @Override
    public double calcularSalario() {
        double pagoRecetas = recetasPreparadasPorSemana * pagoPorReceta;
        double bonoExperiencia = getAniosExperiencia() * 90;
        return pagoRecetas + bonoCalidad + bonoExperiencia;
    }

    // ===== Getters/Setters =====
    public int getRecetasPreparadasPorSemana() { return recetasPreparadasPorSemana; }
    public void setRecetasPreparadasPorSemana(int recetasPreparadasPorSemana) { this.recetasPreparadasPorSemana = recetasPreparadasPorSemana; }

    public double getPagoPorReceta() { return pagoPorReceta; }
    public void setPagoPorReceta(double pagoPorReceta) { this.pagoPorReceta = pagoPorReceta; }

    public double getBonoCalidad() { return bonoCalidad; }
    public void setBonoCalidad(double bonoCalidad) { this.bonoCalidad = bonoCalidad; }
}
