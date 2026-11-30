package dao.impl;

import dao.MozoDAO;
import Model.Mozo;
import Services.DataBaseConnector;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MozoDAOImpl implements MozoDAO {

    @Override
    public boolean insertar(Mozo mozo) {
        String query = "INSERT INTO MOZOS (DNI, NOMBRE, APELLIDO, TELEFONO, EMAIL, CARGO, DIRECCION, DISTRITO, CODIGO_POSTAL, USUARIO, PASSWORD, ESTADO) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection cn = DataBaseConnector.conectar();
             PreparedStatement ps = cn.prepareStatement(query)) {

            ps.setString(1, mozo.getDni());
            ps.setString(2, mozo.getNombre());
            ps.setString(3, mozo.getApellido());
            ps.setString(4, mozo.getTelefono());
            ps.setString(5, mozo.getEmail());
            ps.setString(6, mozo.getCargo());
            ps.setString(7, mozo.getDireccion());
            ps.setString(8, mozo.getDistrito());
            ps.setString(9, mozo.getCodigoPostal());
            ps.setString(10, mozo.getUsuario());
            ps.setString(11, mozo.getPassword());
            ps.setString(12, mozo.getEstado());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar mozo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Mozo> listarTodos() {
        List<Mozo> lista = new ArrayList<>();
        String query = "SELECT * FROM MOZOS ORDER BY ID_MOZO";

        try (Connection cn = DataBaseConnector.conectar();
             PreparedStatement ps = cn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearMozo(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar mozos: " + e.getMessage());
        }
        return lista;
    }

    @Override
    public Mozo buscarPorId(int idMozo) {
        String query = "SELECT * FROM MOZOS WHERE ID_MOZO = ?";
        try (Connection cn = DataBaseConnector.conectar();
             PreparedStatement ps = cn.prepareStatement(query)) {

            ps.setInt(1, idMozo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearMozo(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar mozo: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Mozo buscarPorUsuario(String usuario) {
        String query = "SELECT * FROM MOZOS WHERE USUARIO = ?";
        try (Connection cn = DataBaseConnector.conectar();
             PreparedStatement ps = cn.prepareStatement(query)) {

            ps.setString(1, usuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearMozo(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar mozo por usuario: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean actualizar(Mozo mozo) {
        String query = "UPDATE MOZOS SET DNI=?, NOMBRE=?, APELLIDO=?, TELEFONO=?, EMAIL=?, CARGO=?, DIRECCION=?, DISTRITO=?, CODIGO_POSTAL=?, USUARIO=?, PASSWORD=?, ESTADO=? " +
                "WHERE ID_MOZO=?";
        try (Connection cn = DataBaseConnector.conectar();
             PreparedStatement ps = cn.prepareStatement(query)) {

            ps.setString(1, mozo.getDni());
            ps.setString(2, mozo.getNombre());
            ps.setString(3, mozo.getApellido());
            ps.setString(4, mozo.getTelefono());
            ps.setString(5, mozo.getEmail());
            ps.setString(6, mozo.getCargo());
            ps.setString(7, mozo.getDireccion());
            ps.setString(8, mozo.getDistrito());
            ps.setString(9, mozo.getCodigoPostal());
            ps.setString(10, mozo.getUsuario());
            ps.setString(11, mozo.getPassword());
            ps.setString(12, mozo.getEstado());
            ps.setInt(13, mozo.getIdMozo());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar mozo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int idMozo) {
        String query = "UPDATE MOZOS SET ESTADO = 'INACTIVO' WHERE ID_MOZO = ?";
        try (Connection cn = DataBaseConnector.conectar();
             PreparedStatement ps = cn.prepareStatement(query)) {

            ps.setInt(1, idMozo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar mozo: " + e.getMessage());
            return false;
        }
    }

    private Mozo mapearMozo(ResultSet rs) throws SQLException {
        return new Mozo(
                rs.getInt("ID_MOZO"),
                rs.getString("DNI"),
                rs.getString("NOMBRE"),
                rs.getString("APELLIDO"),
                rs.getString("TELEFONO"),
                rs.getString("EMAIL"),
                rs.getString("CARGO"),
                rs.getString("DIRECCION"),
                rs.getString("DISTRITO"),
                rs.getString("CODIGO_POSTAL"),
                rs.getString("USUARIO"),
                rs.getString("PASSWORD"),
                rs.getString("ESTADO")
        );
    }
}