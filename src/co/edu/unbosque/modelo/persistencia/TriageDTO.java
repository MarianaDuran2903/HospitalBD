package co.edu.unbosque.modelo.persistencia;

public class TriageDTO {
    private int id;
    private String cedulaPaciente;
    private String fechaIso;
    private int nivel;

    public TriageDTO() {}

    public TriageDTO(int id, String cedulaPaciente, String fechaIso, int nivel) {
        this.id = id;
        this.cedulaPaciente = cedulaPaciente;
        this.fechaIso = fechaIso;
        this.nivel = nivel;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCedulaPaciente() { return cedulaPaciente; }
    public void setCedulaPaciente(String cedulaPaciente) { this.cedulaPaciente = cedulaPaciente; }

    public String getFechaIso() { return fechaIso; }
    public void setFechaIso(String fechaIso) { this.fechaIso = fechaIso; }

    public int getNivel() { return nivel; }
    public void setNivel(int nivel) { this.nivel = nivel; }
}
