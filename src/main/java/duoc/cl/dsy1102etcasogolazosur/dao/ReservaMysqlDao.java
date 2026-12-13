package duoc.cl.dsy1102etcasogolazosur.dao;

import duoc.cl.dsy1102etcasogolazosur.database.ConnectionDB;
import duoc.cl.dsy1102etcasogolazosur.model.Cliente;
import duoc.cl.dsy1102etcasogolazosur.model.Reserva;
import duoc.cl.dsy1102etcasogolazosur.model.ReservaFutbol;
import duoc.cl.dsy1102etcasogolazosur.model.ReservaTenis;

import java.sql.*;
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
        String sql = "insert into reserva (codigo, horas, estado, tipo, rut_cliente) values (?, ?, ?, ?, ?)";
        try (Connection con = ConnectionDB.getConnection()) {
            con.setAutoCommit(false);
            try {
                int idGenerado;
                try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, reserva.getCodigo());
                    ps.setInt(2, reserva.getHoras());
                    ps.setString(3, reserva.getEstado());
                    ps.setString(4, (reserva instanceof ReservaFutbol) ? TIPO_FUTBOL : TIPO_TENIS);
                    ps.setString(5, reserva.getCliente().getRut());
                    ps.executeUpdate();
                    try (ResultSet claves = ps.getGeneratedKeys()) {
                        claves.next();
                        idGenerado = claves.getInt(1);
                    }
                }
                insertarDatosPropios(con, idGenerado, reserva);
                con.commit();
                reserva.setId(idGenerado);
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo registrar la reserva: " + e.getMessage(), e);
        }
    }

    @Override
    public void editar(Reserva reserva) {
        String sql = "update reserva set codigo = ?, horas = ?, estado = ?, rut_cliente = ? where id = ?";
        try (Connection con = ConnectionDB.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, reserva.getCodigo());
                    ps.setInt(2, reserva.getHoras());
                    ps.setString(3, reserva.getEstado());
                    ps.setString(4, reserva.getCliente().getRut());
                    ps.setInt(5, reserva.getId());
                    ps.executeUpdate();
                }
                editarDatosPropios(con, reserva);
                con.commit();
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo editar la reserva: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "delete from reserva where id = ?";
        try (Connection con = ConnectionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo eliminar la reserva: " + e.getMessage(), e);
        }
    }

    private void insertarDatosPropios(Connection con, int idReserva, Reserva reserva) throws SQLException {
        if (reserva instanceof ReservaFutbol futbol) {
            String sql = "insert into reserva_futbol (id_reserva, tipo_pasto, con_arbitro, con_luz) values (?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, idReserva);
                ps.setString(2, futbol.getTipoPasto());
                ps.setBoolean(3, futbol.isConArbitro());
                ps.setBoolean(4, futbol.isConLuz());
                ps.executeUpdate();
            }
        } else if (reserva instanceof ReservaTenis tenis) {
            String sql = "insert into reserva_tenis (id_reserva, superficie, arrienda_raquetas) values (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, idReserva);
                ps.setString(2, tenis.getSuperficie());
                ps.setBoolean(3, tenis.isArriendaRaquetas());
                ps.executeUpdate();
            }
        }
    }

    private void editarDatosPropios(Connection con, Reserva reserva) throws SQLException {
        if (reserva instanceof ReservaFutbol futbol) {
            String sql = "update reserva_futbol set tipo_pasto = ?, con_arbitro = ?, con_luz = ? where id_reserva = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, futbol.getTipoPasto());
                ps.setBoolean(2, futbol.isConArbitro());
                ps.setBoolean(3, futbol.isConLuz());
                ps.setInt(4, futbol.getId());
                ps.executeUpdate();
            }
        } else if (reserva instanceof ReservaTenis tenis) {
            String sql = "update reserva_tenis set superficie = ?, arrienda_raquetas = ? where id_reserva = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, tenis.getSuperficie());
                ps.setBoolean(2, tenis.isArriendaRaquetas());
                ps.setInt(3, tenis.getId());
                ps.executeUpdate();
            }
        }
    }
}
