/**
 * Clase abstracta base para todos los tipos de médico del hospital.
 * No realiza impresión alguna; solo modela datos y comportamiento común.
 */
public abstract class Medico {

    // ===== Enum anidado =====
    public enum Especialidad {
        GENERAL,
        CIRUJANO,
        ENFERMERO,
        RADIOLOGO,
        FARMACEUTICO,
        TERAPEUTA
    }

    // ===== Atributos comunes =====
    private final int id;
    private String nombreCompleto;
    private Especialidad especialidad;
    private int aniosExperiencia;
    private double salarioBase;

    // ===== Constructor =====
    public Medico(int id, String nombreCompleto, Especialidad especialidad, int aniosExperiencia) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
    }

    // ===== Comportamiento polimórfico =====
    /**
     * Cada subclase define su propio cálculo de salario.
     * Este método NO imprime nada.
     */
    public abstract double calcularSalario();

    // ===== Getters/Setters (sin efectos colaterales) =====
    public int getId() { return id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public Especialidad getEspecialidad() { return especialidad; }
    public void setEspecialidad(Especialidad especialidad) { this.especialidad = especialidad; }

    public int getAniosExperiencia() { return aniosExperiencia; }
    public void setAniosExperiencia(int aniosExperiencia) { this.aniosExperiencia = aniosExperiencia; }

    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }
}
