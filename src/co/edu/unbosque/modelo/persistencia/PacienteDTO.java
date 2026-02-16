package co.edu.unbosque.modelo.persistencia;

public class PacienteDTO {
    private String cedula;
    private String direccion;
    private String telefonosCsv;
    private String nombre;
    private String apellidos;
    private String fechaNacimientoIso;

    public PacienteDTO() {}

    public PacienteDTO(String cedula, String direccion, String telefonosCsv,
                       String nombre, String apellidos, String fechaNacimientoIso) {
        this.cedula = cedula;
        this.direccion = direccion;
        this.telefonosCsv = telefonosCsv;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fechaNacimientoIso = fechaNacimientoIso;
    }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefonosCsv() { return telefonosCsv; }
    public void setTelefonosCsv(String telefonosCsv) { this.telefonosCsv = telefonosCsv; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getFechaNacimientoIso() { return fechaNacimientoIso; }
    public void setFechaNacimientoIso(String fechaNacimientoIso) { this.fechaNacimientoIso = fechaNacimientoIso; }
}
