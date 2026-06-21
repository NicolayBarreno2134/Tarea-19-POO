package proyectos.proyecto19.dao;

import proyectos.proyecto19.modelo.Paciente;
import proyectos.proyecto19.util.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.sql.Date;
import java.util.List;

public class PacienteDAOImpl implements PacienteDAO {
    @Override
    public void insertar(Paciente paciente) throws SQLException{
        String sql = "INSERT INTO pacientes VALUES (?,?,?,?,?,?,?,?,?,?)";
        try (Connection conexion = Conexion.getConnection();
        PreparedStatement pst = conexion.prepareStatement(sql)){
            pst.setString(1, paciente.getCedula());
            pst.setString(2, paciente.getNombres());
            pst.setString(3, paciente.getApellidos());
            pst.setDate(4, Date.valueOf(paciente.getFechaNacimiento()));
            pst.setString(5, paciente.getGenero());
            pst.setString(6, paciente.getTelefono());
            pst.setString(7, paciente.getEmail());
            pst.setString(8, paciente.getTipoSangre());
            pst.setString(9, paciente.getAlergias());
            pst.setBoolean(10, paciente.isActivo());
            pst.executeUpdate();
        }
    }

    @Override
    public List<Paciente> listar() throws SQLException{
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT * FROM pacientes ORDER BY apellidos";
        try (Connection conexion = Conexion.getConnection();
             Statement statement = conexion.createStatement();
             ResultSet rs = statement.executeQuery(sql)){
            while (rs.next()){
                Paciente paciente=new Paciente(
                        rs.getString("cedula"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getDate("fecha_nac").toLocalDate(),
                        rs.getString("genero"),
                        rs.getString("telefono"),
                        rs.getString("email"),
                        rs.getString("tipo_sangre"),
                        rs.getString("alergias"),
                        rs.getBoolean("activo")
                );
                lista.add(paciente);
            }
        }
        return lista;
    }
    @Override
    public void actualizar(Paciente paciente) throws SQLException {
        String sql = "UPDATE pacientes SET nombres=?, apellidos=?, fecha_nac=?, genero=?, telefono=?, email=?, tipo_sangre=?, alergias=?, activo=? WHERE cedula=?";
        try (Connection conexion = Conexion.getConnection();
             PreparedStatement pst = conexion.prepareStatement(sql)) {
            pst.setString(1, paciente.getNombres());
            pst.setString(2, paciente.getApellidos());
            pst.setDate(3, Date.valueOf(paciente.getFechaNacimiento()));
            pst.setString(4, paciente.getGenero());
            pst.setString(5, paciente.getTelefono());
            pst.setString(6, paciente.getEmail());
            pst.setString(7, paciente.getTipoSangre());
            pst.setString(8, paciente.getAlergias());
            pst.setBoolean(9, paciente.isActivo());
            pst.setString(10, paciente.getCedula());
            pst.executeUpdate();
        }
    }

    public void eliminar(String cedula) throws SQLException{
        String sql = "DELETE FROM pacientes WHERE cedula=?";
        try (Connection conexion = Conexion.getConnection();
        PreparedStatement pst = conexion.prepareStatement(sql)){
            pst.setString(1, cedula);
            pst.executeUpdate();
        }
    }
    public Paciente buscarPorCedula(String cedula) throws SQLException{
        String sql = "SELECT * FROM pacientes WHERE cedula=?";
        try (Connection conexion = Conexion.getConnection();
        PreparedStatement pst = conexion.prepareStatement(sql)){
            pst.setString(1, cedula);
            try (ResultSet rs = pst.executeQuery()){
                if(rs.next()){
                    return new Paciente(
                            rs.getString("cedula"),
                            rs.getString("nombres"),
                            rs.getString("apellidos"),
                            rs.getDate("fecha_nac").toLocalDate(),
                            rs.getString("genero"),
                            rs.getString("telefono"),
                            rs.getString("email"),
                            rs.getString("tipo_sangre"),
                            rs.getString("alergias"),
                            rs.getBoolean("activo")
                    );
                }
            }
        }
        return null;
    }

}
