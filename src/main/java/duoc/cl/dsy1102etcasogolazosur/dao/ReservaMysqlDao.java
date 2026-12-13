package duoc.cl.dsy1102etcasogolazosur.dao;

import duoc.cl.dsy1102etcasogolazosur.database.ConnectionDB;
import duoc.cl.dsy1102etcasogolazosur.model.Cliente;
import duoc.cl.dsy1102etcasogolazosur.model.Reserva;
import duoc.cl.dsy1102etcasogolazosur.model.ReservaFutbol;
import duoc.cl.dsy1102etcasogolazosur.model.ReservaTenis;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReservaMysqlDao implements ReservaDao {
    private static final String TIPO_FUTBOL = "FUTBOL";
    private static final String TIPO_TENIS = "TENIS";
    @Override
    public List<Reserva> listarReservas() {
        List<Reserva> reservas = new ArrayList<>();
        String sql = "select r.id, r.codigo, r.horas, r.estado, r.tipo, "
                + "c.rut, c.nombre, c.telefono, "
                + "f.tipo_pasto, f.con_arbitro, f.con_luz, "
                + "t.superficie, t.arrienda_raquetas "
                + "from reserva r "
                + "join cliente c on c.rut = r.rut_cliente "
                + "left join reserva_futbol f on f.id_reserva = r.id "
                + "left join reserva_tenis t on t.id_reserva = r.id "
                + "order by r.id";
        try (Connection con = ConnectionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente cliente = new Cliente(rs.getString("rut"), rs.getString("nombre"), rs.getString("telefono"));
                Reserva reserva;
                if (TIPO_FUTBOL.equals(rs.getString("tipo"))) {
                    reserva = new ReservaFutbol(rs.getString("codigo"), rs.getInt("horas"), cliente,
                            rs.getString("tipo_pasto"), rs.getBoolean("con_arbitro"), rs.getBoolean("con_luz"));
                } else {
                    reserva = new ReservaTenis(rs.getString("codigo"), rs.getInt("horas"), cliente,
                            rs.getString("superficie"), rs.getBoolean("arrienda_raquetas"));
                }
                reserva.setId(rs.getInt("id"));
                reserva.setEstado(rs.getString("estado"));
                reservas.add(reserva);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar las reservas: " + e.getMessage(), e);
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
