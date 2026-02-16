package co.edu.unbosque.modelo.repositorio;

import co.edu.unbosque.modelo.persistencia.ConexionHospital;
import co.edu.unbosque.modelo.persistencia.PacienteDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAOMySQL implements InterfaceDAO<PacienteDTO>  {

    @Override
    public List<PacienteDTO> getAll() {
        ArrayList<PacienteDTO> res = new ArrayList<>();
        String sql = "SELECT cedula, direccion, nombre, apellidos, fecha_nacimiento FROM paciente";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String ced = rs.getString("cedula");
                String tels = cargarTelefonosCsv(con, ced);

                res.add(new PacienteDTO(
                        ced,
                        rs.getString("direccion"),
                        tels,
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getDate("fecha_nacimiento").toString()
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return res;
    }

    @Override
    public PacienteDTO findById(String id) {
        String sql = "SELECT * FROM paciente WHERE cedula = ?";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String tels = cargarTelefonosCsv(con, id);

                    return new PacienteDTO(
                            id,
                            rs.getString("direccion"),
                            tels,
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getDate("fecha_nacimiento").toString()
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean add(PacienteDTO x) {
        String sqlPac = "INSERT INTO paciente VALUES(?, ?, ?, ?, ?)";
        String sqlTel = "INSERT INTO paciente_telefono(paciente_cedula, telefono) VALUES(?, ?)";

        try (Connection con = ConexionHospital.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sqlPac)) {
                ps.setString(1, x.getCedula());
                ps.setString(2, x.getDireccion());
                ps.setString(3, x.getNombre());
                ps.setString(4, x.getApellidos());
                ps.setDate(5, Date.valueOf(x.getFechaNacimientoIso()));

                if (ps.executeUpdate() != 1) {
                    con.rollback();
                    return false;
                }
            }

            List<String> tels = csvALista(x.getTelefonosCsv());
            try (PreparedStatement psTel = con.prepareStatement(sqlTel)) {
                for (String t : tels) {
                    psTel.setString(1, x.getCedula());
                    psTel.setString(2, t);
                    psTel.addBatch();
                }
                psTel.executeBatch();
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean update(PacienteDTO x) {
        String sqlUpd = "UPDATE paciente SET direccion=?, nombre=?, apellidos=?, fecha_nacimiento=? WHERE cedula=?";
        String sqlDelTel = "DELETE FROM paciente_telefono WHERE paciente_cedula=?";
        String sqlInsTel = "INSERT INTO paciente_telefono(paciente_cedula, telefono) VALUES(?, ?)";

        try (Connection con = ConexionHospital.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sqlUpd)) {
                ps.setString(1, x.getDireccion());
                ps.setString(2, x.getNombre());
                ps.setString(3, x.getApellidos());
                ps.setDate(4, Date.valueOf(x.getFechaNacimientoIso()));
                ps.setString(5, x.getCedula());

                if (ps.executeUpdate() != 1) {
                    con.rollback();
                    return false;
                }
            }

            try (PreparedStatement ps = con.prepareStatement(sqlDelTel)) {
                ps.setString(1, x.getCedula());
                ps.executeUpdate();
            }

            List<String> tels = csvALista(x.getTelefonosCsv());
            try (PreparedStatement ps = con.prepareStatement(sqlInsTel)) {
                for (String t : tels) {
                    ps.setString(1, x.getCedula());
                    ps.setString(2, t);
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteById(String id) {
        String sql = "DELETE FROM paciente WHERE cedula=?";
        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private String cargarTelefonosCsv(Connection con, String cedula) throws SQLException {
        String sql = "SELECT telefono FROM paciente_telefono WHERE paciente_cedula=?";
        ArrayList<String> tels = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cedula);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    tels.add(rs.getString("telefono"));
                }
            }
        }
        return String.join(",", tels);
    }

    private List<String> csvALista(String csv) {
        ArrayList<String> res = new ArrayList<>();
        if (csv == null || csv.trim().isEmpty()) return res;
        for (String s : csv.split(",")) {
            if (!s.trim().isEmpty()) res.add(s.trim());
        }
        return res;
    }
}
