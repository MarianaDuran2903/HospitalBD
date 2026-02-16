package co.edu.unbosque.modelo.repositorio;

import co.edu.unbosque.modelo.persistencia.ConexionHospital;
import co.edu.unbosque.modelo.persistencia.PacienteDTO;
import co.edu.unbosque.modelo.persistencia.TriageDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TriageDAOMySQL implements InterfaceDAO<TriageDTO> {

    @Override
    public List<TriageDTO> getAll() {
        ArrayList<TriageDTO> res = new ArrayList<>();
        String sql = "SELECT id, paciente_cedula, fecha, nivel FROM triage";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                res.add(new TriageDTO(
                        rs.getInt("id"),
                        rs.getString("paciente_cedula"),
                        rs.getTimestamp("fecha").toLocalDateTime().toString(),
                        rs.getInt("nivel")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return res;
    }

    @Override
    public TriageDTO findById(String id) {
        String sql = "SELECT id, paciente_cedula, fecha, nivel FROM triage WHERE id = ?";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(id));

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new TriageDTO(
                            rs.getInt("id"),
                            rs.getString("paciente_cedula"),
                            rs.getTimestamp("fecha").toLocalDateTime().toString(),
                            rs.getInt("nivel")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean add(TriageDTO x) {
        String sql = "INSERT INTO triage(paciente_cedula, fecha, nivel) VALUES(?, ?, ?)";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, x.getCedulaPaciente());
            ps.setTimestamp(2, Timestamp.valueOf(java.time.LocalDateTime.parse(x.getFechaIso())));
            ps.setInt(3, x.getNivel());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean update(TriageDTO x) {
        String sql = "UPDATE triage SET paciente_cedula=?, fecha=?, nivel=? WHERE id=?";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, x.getCedulaPaciente());
            ps.setTimestamp(2, Timestamp.valueOf(java.time.LocalDateTime.parse(x.getFechaIso())));
            ps.setInt(3, x.getNivel());
            ps.setInt(4, x.getId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteById(String id) {
        String sql = "DELETE FROM triage WHERE id=?";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(id));
            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<TriageDTO> findByPaciente(String cedulaPaciente) {
        ArrayList<TriageDTO> res = new ArrayList<>();
        String sql = "SELECT id, paciente_cedula, fecha, nivel FROM triage WHERE paciente_cedula=? ORDER BY fecha DESC";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cedulaPaciente);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    res.add(new TriageDTO(
                            rs.getInt("id"),
                            rs.getString("paciente_cedula"),
                            rs.getTimestamp("fecha").toLocalDateTime().toString(),
                            rs.getInt("nivel")
                    ));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return res;
    }

    public TriageDTO findUltimoByPaciente(String cedulaPaciente) {
        String sql = "SELECT id, paciente_cedula, fecha, nivel " +
                "FROM triage WHERE paciente_cedula=? ORDER BY fecha DESC LIMIT 1";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cedulaPaciente);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new TriageDTO(
                            rs.getInt("id"),
                            rs.getString("paciente_cedula"),
                            rs.getTimestamp("fecha").toLocalDateTime().toString(),
                            rs.getInt("nivel")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
