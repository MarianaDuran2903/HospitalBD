package co.edu.unbosque.modelo;

import co.edu.unbosque.modelo.Exception.HospitalException;
import co.edu.unbosque.modelo.Exception.NoEncontradoException;
import co.edu.unbosque.modelo.Exception.OperacionNoPermitidaException;
import co.edu.unbosque.modelo.persistencia.MapHandler;
import co.edu.unbosque.modelo.persistencia.MedicoDTO;
import co.edu.unbosque.modelo.persistencia.PacienteDTO;
import co.edu.unbosque.modelo.persistencia.TriageDTO;
import co.edu.unbosque.modelo.repositorio.MedicoDAOMySQL;
import co.edu.unbosque.modelo.repositorio.PacienteDAOMySQL;
import co.edu.unbosque.modelo.repositorio.TriageDAOMySQL;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Urgencias {

    private final PacienteDAOMySQL pacienteDAO;
    private final MedicoDAOMySQL medicoDAO;
    private final TriageDAOMySQL triageDAO;
    private final MapHandler mapper;

    public Urgencias() {
        this.pacienteDAO = new PacienteDAOMySQL();
        this.medicoDAO = new MedicoDAOMySQL();
        this.triageDAO = new TriageDAOMySQL();
        this.mapper = new MapHandler();
    }

    private void validarTexto(String texto, String campo) throws HospitalException {
        if (texto == null || texto.trim().isEmpty()) {
            throw new OperacionNoPermitidaException("El campo " + campo + " no puede estar vacío.");
        }
    }

    private void validarNivel(int nivel) throws HospitalException {
        if (nivel < 1 || nivel > 5) {
            throw new OperacionNoPermitidaException("El nivel de triage debe estar entre 1 y 5.");
        }
    }

    private void validarFechaNacimiento(LocalDate fecha) throws HospitalException {
        if (fecha == null || fecha.isAfter(LocalDate.now())) {
            throw new OperacionNoPermitidaException("Fecha de nacimiento inválida.");
        }
    }

    private void validarTelefonos(List<String> telefonos) throws HospitalException {
        if (telefonos == null || telefonos.isEmpty()) {
            throw new OperacionNoPermitidaException("Debe registrar al menos un teléfono.");
        }
    }

    public void registrarPaciente(String cedula,
                                  String direccion,
                                  List<String> telefonos,
                                  String nombre,
                                  String apellidos,
                                  LocalDate fechaNacimiento) throws HospitalException {

        validarTexto(cedula, "cédula");
        validarTexto(nombre, "nombre");
        validarTexto(apellidos, "apellidos");
        validarFechaNacimiento(fechaNacimiento);
        validarTelefonos(telefonos);

        if (pacienteDAO.findById(cedula) != null) {
            throw new OperacionNoPermitidaException("Ya existe un paciente con esa cédula.");
        }

        Paciente modelo = new Paciente(
                cedula.trim(),
                direccion,
                telefonos,
                nombre.trim(),
                apellidos.trim(),
                fechaNacimiento
        );

        if (!pacienteDAO.add(mapper.pacienteAModeloDTO(modelo))) {
            throw new OperacionNoPermitidaException("No fue posible registrar el paciente.");
        }
    }

    public Paciente buscarPaciente(String cedula) throws HospitalException {
        validarTexto(cedula, "cédula");

        PacienteDTO dto = pacienteDAO.findById(cedula.trim());
        if (dto == null) {
            throw new NoEncontradoException("No existe paciente con esa cédula.");
        }

        return mapper.pacienteDTOAModelo(dto);
    }

    public List<Paciente> listarPacientes() {
        List<Paciente> res = new ArrayList<>();
        for (PacienteDTO dto : pacienteDAO.getAll()) {
            res.add(mapper.pacienteDTOAModelo(dto));
        }
        return res;
    }

    public void eliminarPaciente(String cedula) throws HospitalException {
        validarTexto(cedula, "cédula");

        if (pacienteDAO.findById(cedula) == null) {
            throw new NoEncontradoException("Paciente no encontrado.");
        }

        if (!pacienteDAO.deleteById(cedula)) {
            throw new OperacionNoPermitidaException("No fue posible eliminar el paciente.");
        }
    }

    public void registrarMedico(String cedula,
                                String nombreCompleto,
                                String especialidad,
                                String celular) throws HospitalException {

        validarTexto(cedula, "cédula");
        validarTexto(nombreCompleto, "nombre completo");
        validarTexto(especialidad, "especialidad");
        validarTexto(celular, "celular");

        if (medicoDAO.findById(cedula) != null) {
            throw new OperacionNoPermitidaException("Ya existe un médico con esa cédula.");
        }

        Medico modelo = new Medico(cedula.trim(), nombreCompleto.trim(), especialidad.trim(), celular.trim());

        if (!medicoDAO.add(mapper.medicoAModeloDTO(modelo))) {
            throw new OperacionNoPermitidaException("No fue posible registrar el médico.");
        }
    }

    public List<Medico> listarMedicos() {
        List<Medico> res = new ArrayList<>();
        for (MedicoDTO dto : medicoDAO.getAll()) {
            res.add(mapper.medicoDTOAModelo(dto));
        }
        return res;
    }

    public void registrarTriage(String cedulaPaciente,
                                LocalDateTime fecha,
                                int nivel) throws HospitalException {

        validarTexto(cedulaPaciente, "cédula paciente");
        validarNivel(nivel);

        PacienteDTO paciente = pacienteDAO.findById(cedulaPaciente.trim());
        if (paciente == null) {
            throw new NoEncontradoException("No existe paciente con esa cédula.");
        }

        Triage modelo = new Triage(
                0,
                mapper.pacienteDTOAModelo(paciente),
                fecha,
                nivel
        );

        if (!triageDAO.add(mapper.triageAModeloDTO(modelo))) {
            throw new OperacionNoPermitidaException("No fue posible registrar el triage.");
        }
    }

    public boolean pacienteYaPasoPorTriage(String cedulaPaciente) {
        return triageDAO.findUltimoByPaciente(cedulaPaciente) != null;
    }

    public Triage obtenerUltimoTriage(String cedulaPaciente) throws HospitalException {
        TriageDTO dto = triageDAO.findUltimoByPaciente(cedulaPaciente);

        if (dto == null) {
            throw new NoEncontradoException("El paciente no tiene registros de triage.");
        }

        return mapper.triageDTOAModelo(dto);
    }

    public List<Triage> listarTriagePaciente(String cedulaPaciente) {
        List<Triage> res = new ArrayList<>();
        for (TriageDTO dto : triageDAO.findByPaciente(cedulaPaciente)) {
            res.add(mapper.triageDTOAModelo(dto));
        }
        return res;
    }
}
