package co.edu.unbosque.modelo.persistencia;

import co.edu.unbosque.modelo.Medico;
import co.edu.unbosque.modelo.Paciente;
import co.edu.unbosque.modelo.Triage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MapHandler {

    public PacienteDTO pacienteAModeloDTO(Paciente p) {
        if (p == null) return null;

        String telCsv = listaACsv(p.getTelefonos());
        String fechaNacIso = (p.getFechaNacimiento() == null) ? "" : p.getFechaNacimiento().toString();

        return new PacienteDTO(
                p.getCedula(),
                p.getDireccion(),
                telCsv,
                p.getNombre(),
                p.getApellidos(),
                fechaNacIso
        );
    }

    public Paciente pacienteDTOAModelo(PacienteDTO dto) {
        if (dto == null) return null;

        LocalDate fechaNac = null;
        if (dto.getFechaNacimientoIso() != null && !dto.getFechaNacimientoIso().trim().isEmpty()) {
            fechaNac = LocalDate.parse(dto.getFechaNacimientoIso().trim());
        }

        List<String> telefonos = csvALista(dto.getTelefonosCsv());

        return new Paciente(
                dto.getCedula(),
                dto.getDireccion(),
                telefonos,
                dto.getNombre(),
                dto.getApellidos(),
                fechaNac
        );
    }

    public MedicoDTO medicoAModeloDTO(Medico m) {
        if (m == null) return null;
        return new MedicoDTO(
                m.getCedula(),
                m.getNombreCompleto(),
                m.getEspecialidad(),
                m.getCelular()
        );
    }

    public Medico medicoDTOAModelo(MedicoDTO dto) {
        if (dto == null) return null;
        return new Medico(
                dto.getCedula(),
                dto.getNombreCompleto(),
                dto.getEspecialidad(),
                dto.getCelular()
        );
    }

    public TriageDTO triageAModeloDTO(Triage t) {
        if (t == null) return null;

        String cedulaPaciente = (t.getPaciente() == null) ? null : t.getPaciente().getCedula();
        String fechaIso = (t.getFecha() == null) ? "" : t.getFecha().toString();

        return new TriageDTO(
                t.getId(),
                cedulaPaciente,
                fechaIso,
                t.getNivel()
        );
    }

    public Triage triageDTOAModelo(TriageDTO dto) {
        if (dto == null) return null;

        LocalDateTime fecha = null;
        if (dto.getFechaIso() != null && !dto.getFechaIso().trim().isEmpty()) {
            fecha = LocalDateTime.parse(dto.getFechaIso().trim());
        }

        Paciente p = (dto.getCedulaPaciente() == null || dto.getCedulaPaciente().trim().isEmpty())
                ? null
                : new Paciente(dto.getCedulaPaciente().trim(), null, null, null, null, null);

        return new Triage(
                dto.getId(),
                p,
                fecha,
                dto.getNivel()
        );
    }

    private String listaACsv(List<String> lista) {
        if (lista == null || lista.isEmpty()) return "";
        ArrayList<String> limpia = new ArrayList<>();
        for (String s : lista) {
            if (s != null && !s.trim().isEmpty()) limpia.add(s.trim());
        }
        return String.join(",", limpia);
    }

    private List<String> csvALista(String csv) {
        ArrayList<String> res = new ArrayList<>();
        if (csv == null) return res;

        String t = csv.trim();
        if (t.isEmpty()) return res;

        res.addAll(Arrays.asList(t.split(",")));
        for (int i = 0; i < res.size(); i++) res.set(i, res.get(i).trim());
        res.removeIf(x -> x == null || x.trim().isEmpty());
        return res;
    }
}
