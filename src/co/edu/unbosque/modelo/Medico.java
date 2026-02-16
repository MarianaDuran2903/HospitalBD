package co.edu.unbosque.modelo;

import java.util.Objects;

public class Medico {

    private String cedula;
    private String nombreCompleto;
    private String especialidad;
    private String celular;

    public Medico() {}

    public Medico(String cedula, String nombreCompleto, String especialidad, String celular) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Medico)) return false;
        Medico medico = (Medico) o;
        return Objects.equals(cedula, medico.cedula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cedula);
    }

    @Override
    public String toString() {
        return "Medico{" +
                "cedula='" + cedula + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", especialidad='" + especialidad + '\'' +
                ", celular='" + celular + '\'' +
                '}';
    }
}
