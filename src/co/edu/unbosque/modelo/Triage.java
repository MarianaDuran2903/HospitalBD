package co.edu.unbosque.modelo;

import java.time.LocalDateTime;
import java.util.Objects;

public class Triage {

    private int id;
    private Paciente paciente;
    private LocalDateTime fecha;
    private int nivel;

    public Triage() {}

    public Triage(int id, Paciente paciente, LocalDateTime fecha, int nivel) {
        this.id = id;
        this.paciente = paciente;
        this.fecha = fecha;
        this.nivel = nivel;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public int getNivel() { return nivel; }
    public void setNivel(int nivel) { this.nivel = nivel; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Triage)) return false;
        Triage triage = (Triage) o;
        return id == triage.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Triage{" +
                "id=" + id +
                ", paciente=" + (paciente != null ? paciente.getCedula() : null) +
                ", fecha=" + fecha +
                ", nivel=" + nivel +
                '}';
    }
}
