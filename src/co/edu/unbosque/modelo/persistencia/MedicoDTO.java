package co.edu.unbosque.modelo.persistencia;

public class MedicoDTO {
    private String cedula;
    private String nombreCompleto;
    private String especialidad;
    private String celular;

    public MedicoDTO() {}

    public MedicoDTO(String cedula, String nombreCompleto, String especialidad, String celular) {
        this.cedula = cedula;
        this.nombreCompleto = nombreCompleto;
        this.especialidad = especialidad;
        this.celular = celular;
    }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getCelular() { return celular; }
    public void setCelular(String celular) { this.celular = celular; }
}
