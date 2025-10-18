import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Genera reportes del hospital a partir de los datos de médicos y citas.
 * No imprime; solo devuelve cadenas o listas con la información.
 */
public class ReporteManager {

    // ===== Atributos =====
    private final List<Medico> medicos;
    private final AgendaService agendaService;

    // ===== Constructor =====
    public ReporteManager(List<Medico> medicos, AgendaService agendaService) {
        this.medicos = medicos;
        this.agendaService = agendaService;
    }

    // ===== Métodos de reportes =====

    /**
     * Reporte personal por ID de médico.
     */
    public String generarReportePersonal(int idMedico) {
        Medico medico = medicos.stream()
                .filter(m -> m.getId() == idMedico)
                .findFirst()
                .orElse(null);

        if (medico == null) return "Médico no encontrado.";

        List<Cita> citas = agendaService.obtenerCitasPorMedico(idMedico);

        StringBuilder sb = new StringBuilder();
        sb.append("=== Reporte Personal ===\n");
        sb.append("Nombre: ").append(medico.getNombreCompleto()).append("\n");
        sb.append("Especialidad: ").append(medico.getEspecialidad()).append("\n");
        sb.append("Años de experiencia: ").append(medico.getAniosExperiencia()).append("\n");
        sb.append("Salario base: ").append(medico.getSalarioBase()).append("\n");
        sb.append("Citas atendidas: ").append(citas.size()).append("\n");
        return sb.toString();
    }

    /**
     * Reporte por departamento (especialidad).
     */
    public String generarReportePorDepartamento(Medico.Especialidad especialidad) {
        List<Medico> filtrados = medicos.stream()
                .filter(m -> m.getEspecialidad() == especialidad)
                .collect(Collectors.toList());

        if (filtrados.isEmpty()) return "No hay médicos en el departamento " + especialidad;

        StringBuilder sb = new StringBuilder();
        sb.append("=== Reporte por Departamento: ").append(especialidad).append(" ===\n");
        for (Medico m : filtrados) {
            sb.append("ID: ").append(m.getId())
              .append(" | Nombre: ").append(m.getNombreCompleto())
              .append(" | Salario: ").append(m.getSalarioBase()).append("\n");
        }
        return sb.toString();
    }

    /**
     * Reporte general de todos los médicos y citas.
     */
    public String generarReporteGeneral() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Reporte General del Hospital ===\n");
        sb.append("Total de médicos: ").append(medicos.size()).append("\n");
        sb.append("Total de citas: ").append(agendaService.obtenerTodasLasCitas().size()).append("\n");

        Map<Medico.Especialidad, Long> porDepto = medicos.stream()
                .collect(Collectors.groupingBy(Medico::getEspecialidad, Collectors.counting()));

        sb.append("Distribución por especialidad:\n");
        porDepto.forEach((esp, count) ->
                sb.append("- ").append(esp).append(": ").append(count).append(" médicos\n"));
        return sb.toString();
    }
}
