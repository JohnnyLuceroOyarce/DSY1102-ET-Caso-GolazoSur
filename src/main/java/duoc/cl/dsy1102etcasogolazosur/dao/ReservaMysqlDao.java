package duoc.cl.dsy1102etcasogolazosur.dao;

import duoc.cl.dsy1102etcasogolazosur.database.ConnectionDB;
import duoc.cl.dsy1102etcasogolazosur.model.Reserva;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReservaMysqlDao implements ReservaDao {
    @Override
    public List<Reserva> listarReservas() {
    List<Reserva> reservas = new ArrayList<>();
    String sql = "select * from reserva";
        try(Connection con = ConnectionDB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()){

            }
        }catch (SQLException e){
            throw  new PersistenciaException("Error al listar las reservas"+e.getMessage());
        }
        return reservas;
    }

    @Override
    public void insertar(Reserva reserva) {

    }

    @Override
    public void editar(Reserva reserva) {

    }

    @Override
    public void eliminar(int id) {

    }
}
