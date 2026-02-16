package co.edu.unbosque.modelo.repositorio;

import co.edu.unbosque.modelo.persistencia.ConexionHospital;
import co.edu.unbosque.modelo.persistencia.MedicoDTO;
import co.edu.unbosque.modelo.persistencia.PacienteDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicoDAOMySQL implements InterfaceDAO<MedicoDTO>{

    @Override
    public List<MedicoDTO> getAll() {
        ArrayList<MedicoDTO> res = new ArrayList<>();
        String sql = "SELECT cedula, nombre_completo, especialidad, celular FROM medico";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                res.add(new MedicoDTO(
                        rs.getString("cedula"),
                        rs.getString("nombre_completo"),
                        rs.getString("especialidad"),
                        rs.getString("celular")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return res;
    }

    @Override
    public MedicoDTO findById(String id) {
        String sql = "SELECT cedula, nombre_completo, especialidad, celular FROM medico WHERE cedula = ?";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new MedicoDTO(
                            rs.getString("cedula"),
                            rs.getString("nombre_completo"),
                            rs.getString("especialidad"),
                            rs.getString("celular")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean add(MedicoDTO x) {
        String sql = "INSERT INTO medico(cedula, nombre_completo, especialidad, celular) VALUES(?, ?, ?, ?)";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, x.getCedula());
            ps.setString(2, x.getNombreCompleto());
            ps.setString(3, x.getEspecialidad());
            ps.setString(4, x.getCelular());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean update(MedicoDTO x) {
        String sql = "UPDATE medico SET nombre_completo=?, especialidad=?, celular=? WHERE cedula=?";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, x.getNombreCompleto());
            ps.setString(2, x.getEspecialidad());
            ps.setString(3, x.getCelular());
            ps.setString(4, x.getCedula());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteById(String id) {
        String sql = "DELETE FROM medico WHERE cedula = ?";

        try (Connection con = ConexionHospital.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
