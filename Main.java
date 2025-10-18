import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.Scanner;

/**
 * Clase principal del programa.
 * Único punto con impresiones y manejo de consola.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final SistemaHospital sistema = new SistemaHospital();
    private static final DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> crearMedico();
                case 2 -> agendarCita();
                case 3 -> mostrarReportes();
                case 4 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 4);
    }

    // ===== Menú principal =====
    private static void mostrarMenu() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1. Crear médico");
        System.out.println("2. Agendar cita");
        System.out.println("3. Generar reportes");
        System.out.println("4. Salir");
    }

    // ===== Opción 1: Crear médico =====
    private static void crearMedico() {
        System.out.println("\n--- Crear medico ---");
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        System.out.println("Especialidad (1-General, 2-Cirujano, 3-Enfermero, 4-Radiólogo, 5-Farmacéutico, 6-Terapeuta): ");
        int opcionEsp = leerEntero("Seleccione especialidad: ");
        Medico.Especialidad especialidad = switch (opcionEsp) {
            case 1 -> Medico.Especialidad.GENERAL;
            case 2 -> Medico.Especialidad.CIRUJANO;
            case 3 -> Medico.Especialidad.ENFERMERO;
            case 4 -> Medico.Especialidad.RADIOLOGO;
            case 5 -> Medico.Especialidad.FARMACEUTICO;
            case 6 -> Medico.Especialidad.TERAPEUTA;
            default -> null;
        };

        if (especialidad == null) {
            System.out.println("Especialidad invalida.");
            return;
        }

        int experiencia = leerEntero("Años de experiencia: ");
        Optional<Medico> medico = sistema.crearMedico(nombre, especialidad, experiencia);

        medico.ifPresentOrElse(
                m -> System.out.println("Médico creado con éxito. ID asignado: " + m.getId()),
                () -> System.out.println("Error al crear medico.")
        );
    }

    // ===== Opción 2: Agendar cita =====
    private static void agendarCita() {
        System.out.println("\n--- Agendar cita ---");
        int idMedico = leerEntero("Ingrese el ID del medico: ");
        System.out.print("Nombre del paciente: ");
        String paciente = scanner.nextLine();

        System.out.print("Ingrese fecha y hora (dd-MM-yyyy HH:mm) (use los guiones): ");
        LocalDateTime fechaHora = LocalDateTime.parse(scanner.nextLine(), formatoFecha);

        System.out.println("Tipo de cita (1-General, 2-Cirugía, 3-Radiología, 4-Farmacia, 5-Terapia): ");
        int tipoNum = leerEntero("Seleccione tipo: ");
        Cita.TipoCita tipo = switch (tipoNum) {
            case 1 -> Cita.TipoCita.GENERAL;
            case 2 -> Cita.TipoCita.CIRUGIA;
            case 3 -> Cita.TipoCita.RADIOLOGIA;
            case 4 -> Cita.TipoCita.FARMACIA;
            case 5 -> Cita.TipoCita.TERAPIA;
            default -> null;
        };

        if (tipo == null) {
            System.out.println("Tipo invalido.");
            return;
        }

        Optional<Cita> nueva = sistema.agendarCita(idMedico, paciente, fechaHora, tipo);
        if (nueva.isEmpty()) {
            System.out.println("Conflicto de horario. ¿Desea intentar reagendar? (s/n)");
            String respuesta = scanner.nextLine();
            if (respuesta.equalsIgnoreCase("s")) {
                agendarCita(); // vuelve a intentarlo
            } else {
                System.out.println("Cita cancelada.");
            }
        } else {
            System.out.println("Cita agendada con éxito. ID de cita: " + nueva.get().getIdCita());
        }
    }

    // ===== Opción 3: Reportes =====
    private static void mostrarReportes() {
        System.out.println("\n--- Reportes ---");
        System.out.println("1. Reporte personal");
        System.out.println("2. Reporte por departamento");
        System.out.println("3. Reporte general");

        int opcion = leerEntero("Seleccione una opción: ");
        switch (opcion) {
            case 1 -> {
                int id = leerEntero("Ingrese el ID del médico: ");
                System.out.println(sistema.reportePersonal(id));
            }
            case 2 -> {
                System.out.println("Especialidad (1-General, 2-Cirujano, 3-Enfermero, 4-Radiólogo, 5-Farmacéutico, 6-Terapeuta): ");
                int tipo = leerEntero("Seleccione especialidad: ");
                Medico.Especialidad esp = switch (tipo) {
                    case 1 -> Medico.Especialidad.GENERAL;
                    case 2 -> Medico.Especialidad.CIRUJANO;
                    case 3 -> Medico.Especialidad.ENFERMERO;
                    case 4 -> Medico.Especialidad.RADIOLOGO;
                    case 5 -> Medico.Especialidad.FARMACEUTICO;
                    case 6 -> Medico.Especialidad.TERAPEUTA;
                    default -> null;
                };
                if (esp != null) System.out.println(sistema.reportePorDepartamento(esp));
                else System.out.println("Especialidad inválida.");
            }
            case 3 -> System.out.println(sistema.reporteGeneral());
            default -> System.out.println("Opción inválida.");
        }
    }

    // ===== Utilidades =====
    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.print("Ingrese un número válido: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer
        return valor;
    }
}
