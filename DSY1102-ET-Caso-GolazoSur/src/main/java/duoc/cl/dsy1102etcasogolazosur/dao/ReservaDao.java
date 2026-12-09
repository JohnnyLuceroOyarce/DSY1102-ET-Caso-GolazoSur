package duoc.cl.dsy1102etcasogolazosur.dao;

import duoc.cl.dsy1102etcasogolazosur.model.Reserva;

import java.util.List;

public interface ReservaDao {

    List<Reserva> listarReservas();
    void insertar(Reserva reserva);
    void editar(Reserva reserva);
    void eliminar(int id);


}
