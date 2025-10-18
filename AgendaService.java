import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Servicio que administra las citas médicas del hospital.
 * No imprime nada; solo gestiona datos y lógica de negocio.
 */
public class AgendaService {

    // ===== Atributos =====
    private final List<Cita> citas;
    private int contadorCitas = 1;

    // ===== Constructor =====
    public AgendaService() {
        this.citas = new ArrayList<>();
    }

    // ===== Métodos principales =====

    /**
     * Crea una nueva cita si no hay conflicto de horario.
     * Si hay conflicto, no la agenda y devuelve Optional.empty().
     */
    public Optional<Cita> agendarCita(Medico medico, String paciente,
                                      LocalDateTime fechaHora, Cita.TipoCita tipo) {
        boolean conflicto = hayConflicto(medico, fechaHora);

        if (conflicto) {
            return Optional.empty();
        }

        Cita nueva = new Cita(contadorCitas++, medico, paciente, fechaHora, tipo);
        citas.add(nueva);
        return Optional.of(nueva);
    }

    /**
     * Verifica si el médico ya tiene una cita en el mismo horario.
     */
    public boolean hayConflicto(Medico medico, LocalDateTime fechaHora) {
        return citas.stream()
                .anyMatch(cita ->
                        cita.getMedicoAsignado().getId() == medico.getId() &&
                        cita.getFechaHora().equals(fechaHora) &&
                        cita.getEstado() != Cita.EstadoCita.CANCELADA);
    }

    /**
     * Reagenda una cita existente, si no hay conflicto.
     */
    public boolean reagendarCita(int idCita, LocalDateTime nuevaFechaHora) {
        for (Cita cita : citas) {
            if (cita.getIdCita() == idCita) {
                boolean conflicto = hayConflicto(cita.getMedicoAsignado(), nuevaFechaHora);
                if (conflicto) return false;
                citas.set(citas.indexOf(cita),
                        new Cita(idCita, cita.getMedicoAsignado(),
                                cita.getNombrePaciente(), nuevaFechaHora, cita.getTipo()));
                return true;
            }
        }
        return false;
    }

    /**
     * Devuelve todas las citas de un médico.
     */
    public List<Cita> obtenerCitasPorMedico(int idMedico) {
        List<Cita> resultado = new ArrayList<>();
        for (Cita cita : citas) {
            if (cita.getMedicoAsignado().getId() == idMedico) {
                resultado.add(cita);
            }
        }
        return resultado;
    }

    /**
     * Devuelve todas las citas del hospital.
     */
    public List<Cita> obtenerTodasLasCitas() {
        return new ArrayList<>(citas);
    }
}
