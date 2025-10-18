import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Representa el sistema central del hospital.
 * Gestiona médicos, citas y reportes, sin imprimir nada.
 */
public class SistemaHospital {

    // ===== Atributos =====
    private final List<Medico> medicos;
    private final AgendaService agendaService;
    private final ReporteManager reporteManager;
    private int contadorMedicos = 1;

    // ===== Constructor =====
    public SistemaHospital() {
        this.medicos = new ArrayList<>();
        this.agendaService = new AgendaService();
        this.reporteManager = new ReporteManager(medicos, agendaService);
        inicializarMedicosPorDefecto();
    }

    // ===== Inicialización =====
    private void inicializarMedicosPorDefecto() {
        // 15 médicos distribuidos por tipo
        for (int i = 0; i < 3; i++) {
            medicos.add(new MedicoGeneral(contadorMedicos++, "Médico General " + i, 5 + i));
            medicos.add(new Cirujano(contadorMedicos++, "Cirujano " + i, 6 + i));
            medicos.add(new Enfermero(contadorMedicos++, "Enfermero " + i, 4 + i, Enfermero.Turno.DIURNO));
            medicos.add(new Radiologo(contadorMedicos++, "Radiólogo " + i, 7 + i));
            medicos.add(new Farmaceutico(contadorMedicos++, "Farmacéutico " + i, 5 + i));
            medicos.add(new Terapeuta(contadorMedicos++, "Terapeuta " + i, 8 + i));
        }
    }

    // ===== Gestión de médicos =====
    public Optional<Medico> crearMedico(String nombre, Medico.Especialidad especialidad, int experiencia) {
        Medico nuevo = null;
        switch (especialidad) {
            case GENERAL -> nuevo = new MedicoGeneral(contadorMedicos++, nombre, experiencia);
            case CIRUJANO -> nuevo = new Cirujano(contadorMedicos++, nombre, experiencia);
            case ENFERMERO -> nuevo = new Enfermero(contadorMedicos++, nombre, experiencia, Enfermero.Turno.DIURNO);
            case RADIOLOGO -> nuevo = new Radiologo(contadorMedicos++, nombre, experiencia);
            case FARMACEUTICO -> nuevo = new Farmaceutico(contadorMedicos++, nombre, experiencia);
            case TERAPEUTA -> nuevo = new Terapeuta(contadorMedicos++, nombre, experiencia);
        }

        if (nuevo != null) {
            medicos.add(nuevo);
            return Optional.of(nuevo);
        }
        return Optional.empty();
    }

    public List<Medico> obtenerTodosLosMedicos() {
        return new ArrayList<>(medicos);
    }

    public Optional<Medico> buscarMedicoPorId(int id) {
        return medicos.stream().filter(m -> m.getId() == id).findFirst();
    }

    // ===== Gestión de citas =====
    public Optional<Cita> agendarCita(int idMedico, String paciente, LocalDateTime fechaHora, Cita.TipoCita tipo) {
        Optional<Medico> medicoOpt = buscarMedicoPorId(idMedico);
        if (medicoOpt.isEmpty()) return Optional.empty();
        return agendaService.agendarCita(medicoOpt.get(), paciente, fechaHora, tipo);
    }

    public boolean reagendarCita(int idCita, LocalDateTime nuevaFecha) {
        return agendaService.reagendarCita(idCita, nuevaFecha);
    }

    public List<Cita> obtenerCitasPorMedico(int idMedico) {
        return agendaService.obtenerCitasPorMedico(idMedico);
    }

    public List<Cita> obtenerTodasLasCitas() {
        return agendaService.obtenerTodasLasCitas();
    }

    // ===== Reportes =====
    public String reportePersonal(int idMedico) {
        return reporteManager.generarReportePersonal(idMedico);
    }

    public String reportePorDepartamento(Medico.Especialidad especialidad) {
        return reporteManager.generarReportePorDepartamento(especialidad);
    }

    public String reporteGeneral() {
        return reporteManager.generarReporteGeneral();
    }
}
