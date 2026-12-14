package duoc.cl.dsy1102etcasogolazosur.dao;

import duoc.cl.dsy1102etcasogolazosur.database.ConnectionDB;
import duoc.cl.dsy1102etcasogolazosur.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteMysqlDao implements ClienteDao {

    @Override
    public List<Cliente> listarClientes() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "select rut, nombre, telefono from cliente order by nombre";
        try (Connection con = ConnectionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                clientes.add(new Cliente(rs.getString("rut"), rs.getString("nombre"), rs.getString("telefono")));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar los clientes: " + e.getMessage(), e);
        }
        return clientes;
    }

    @Override
    public void insertar(Cliente cliente) {
        String sql = "insert into cliente (rut, nombre, telefono) values (?,?,?)";
        try(Connection con = ConnectionDB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombre());
            ps.setString(3,cliente.getTelefono());
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaException("No se pudo registrar el cliente: "+e.getMessage(),e);
        }
    }


    @Override
    public void eliminar(String rut) {
        String sql = "delete from cliente where rut=?";
        try (Connection con = ConnectionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rut);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo eliminar el cliente: " + e.getMessage(), e);
        }
    }

}
