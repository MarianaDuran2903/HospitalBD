package co.edu.unbosque.controlador;

import co.edu.unbosque.modelo.Exception.HospitalException;
import co.edu.unbosque.modelo.Urgencias;
import co.edu.unbosque.vista.VistaConsola;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Controller {

    private final VistaConsola vista;
    private final Urgencias urgencias;
    private boolean running;

    public Controller() {
        this.vista = new VistaConsola();
        this.urgencias = new Urgencias();
        this.running = true;
    }

    public void run() {
        while (running) {
            menuPrincipal();
        }
        vista.mostrar("Saliendo...");
    }

    private void menuPrincipal() {
        vista.mostrar("\n====== HOSPITAL - URGENCIAS ======");
        vista.mostrar("1. Pacientes");
        vista.mostrar("2. Médicos");
        vista.mostrar("3. Triage");
        vista.mostrar("0. Salir");

        int op = vista.leerEntero("Opción: ");
        switch (op) {
            case 1 -> menuPacientes();
            case 2 -> menuMedicos();
            case 3 -> menuTriage();
            case 0 -> running = false;
            default -> vista.mostrar("Opción inválida.");
        }
    }

    private void menuPacientes() {
        vista.mostrar("\n--- PACIENTES ---");
        vista.mostrar("1. Registrar paciente");
        vista.mostrar("2. Buscar paciente por cédula");
        vista.mostrar("3. Listar pacientes");
        vista.mostrar("4. Eliminar paciente");
        vista.mostrar("0. Volver");

        int op = vista.leerEntero("Opción: ");

        try {
            switch (op) {
                case 1 -> registrarPacienteUI();
                case 2 -> buscarPacienteUI();
                case 3 -> listarPacientesUI();
                case 4 -> eliminarPacienteUI();
                case 0 -> { return; }
                default -> vista.mostrar("Opción inválida.");
            }
        } catch (HospitalException e) {
            vista.mostrar("Error: " + e.getMessage());
        } catch (Exception e) {
            vista.mostrar("Error inesperado: " + e.getMessage());
        }

        vista.pausa();
    }

    private void registrarPacienteUI() throws HospitalException {
        String cedula = vista.leerTexto("Cédula: ").trim();
        String nombre = vista.leerTexto("Nombre: ").trim();
        String apellidos = vista.leerTexto("Apellidos: ").trim();
        String direccion = vista.leerTexto("Dirección: ").trim();

        List<String> telefonos = vista.leerLista("Teléfonos");

        String fechaIso = vista.leerTexto("Fecha nacimiento (YYYY-MM-DD): ").trim();
        LocalDate fechaNac = LocalDate.parse(fechaIso);

        urgencias.registrarPaciente(cedula, direccion, telefonos, nombre, apellidos, fechaNac);
        vista.mostrar("Paciente registrado correctamente.");
    }

    private void buscarPacienteUI() throws HospitalException {
        String cedula = vista.leerTexto("Cédula: ").trim();
        var p = urgencias.buscarPaciente(cedula);
        vista.mostrar(p.toString());
    }

    private void listarPacientesUI() {
        urgencias.listarPacientes().forEach(p -> vista.mostrar(p.toString()));
    }

    private void eliminarPacienteUI() throws HospitalException {
        String cedula = vista.leerTexto("Cédula: ").trim();
        urgencias.eliminarPaciente(cedula);
        vista.mostrar("Paciente eliminado.");
    }

    private void menuMedicos() {
        vista.mostrar("\n--- MÉDICOS ---");
        vista.mostrar("1. Registrar médico");
        vista.mostrar("2. Listar médicos");
        vista.mostrar("0. Volver");

        int op = vista.leerEntero("Opción: ");

        try {
            switch (op) {
                case 1 -> registrarMedicoUI();
                case 2 -> listarMedicosUI();
                case 0 -> { return; }
                default -> vista.mostrar("Opción inválida.");
            }
        } catch (HospitalException e) {
            vista.mostrar("Error: " + e.getMessage());
        } catch (Exception e) {
            vista.mostrar("Error inesperado: " + e.getMessage());
        }

        vista.pausa();
    }

    private void registrarMedicoUI() throws HospitalException {
        String cedula = vista.leerTexto("Cédula: ").trim();
        String nombre = vista.leerTexto("Nombre completo: ").trim();
        String especialidad = vista.leerTexto("Especialidad: ").trim();
        String celular = vista.leerTexto("Celular: ").trim();

        urgencias.registrarMedico(cedula, nombre, especialidad, celular);
        vista.mostrar("Médico registrado.");
    }

    private void listarMedicosUI() {
        urgencias.listarMedicos().forEach(m -> vista.mostrar(m.toString()));
    }

    private void menuTriage() {
        vista.mostrar("\n--- TRIAGE ---");
        vista.mostrar("1. Registrar triage");
        vista.mostrar("2. Ver si paciente ya pasó por triage");
        vista.mostrar("3. Ver último triage de un paciente");
        vista.mostrar("4. Listar todos los triage de un paciente");
        vista.mostrar("0. Volver");

        int op = vista.leerEntero("Opción: ");

        try {
            switch (op) {
                case 1 -> registrarTriageUI();
                case 2 -> yaPasoPorTriageUI();
                case 3 -> ultimoTriageUI();
                case 4 -> listarTriagePacienteUI();
                case 0 -> { return; }
                default -> vista.mostrar("Opción inválida.");
            }
        } catch (HospitalException e) {
            vista.mostrar("Error: " + e.getMessage());
        } catch (Exception e) {
            vista.mostrar("Error inesperado: " + e.getMessage());
        }

        vista.pausa();
    }

    private void registrarTriageUI() throws HospitalException {
        String cedulaPaciente = vista.leerTexto("Cédula paciente: ").trim();
        int nivel = vista.leerEntero("Nivel (1-5): ");

        String fechaIso = vista.leerTexto("FechaHora (ISO, ej 2026-02-15T14:30): ").trim();
        LocalDateTime fecha = LocalDateTime.parse(fechaIso);

        urgencias.registrarTriage(cedulaPaciente, fecha, nivel);
        vista.mostrar("Triage registrado.");
    }

    private void yaPasoPorTriageUI() {
        String cedulaPaciente = vista.leerTexto("Cédula paciente: ").trim();
        boolean paso = urgencias.pacienteYaPasoPorTriage(cedulaPaciente);
        vista.mostrar(paso ? "Sí, el paciente ya pasó por triage." : "No, el paciente NO ha pasado por triage.");
    }

    private void ultimoTriageUI() throws HospitalException {
        String cedulaPaciente = vista.leerTexto("Cédula paciente: ").trim();
        var t = urgencias.obtenerUltimoTriage(cedulaPaciente);
        vista.mostrar("Último triage: " + t.toString());
    }

    private void listarTriagePacienteUI() {
        String cedulaPaciente = vista.leerTexto("Cédula paciente: ").trim();
        urgencias.listarTriagePaciente(cedulaPaciente).forEach(t -> vista.mostrar(t.toString()));
    }
}
