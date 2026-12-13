package duoc.cl.dsy1102etcasogolazosur.Repository;

import duoc.cl.dsy1102etcasogolazosur.dao.ReservaMysqlDao;
import duoc.cl.dsy1102etcasogolazosur.model.Reserva;

import java.util.ArrayList;
import java.util.List;

public class ReservaRepository {
    private final ReservaMysqlDao reservaMysqlDao = new ReservaMysqlDao();
    private final List<Reserva> reserva = new ArrayList<>();


    public void cargar(){
        reserva.clear();
        reserva.addAll(reservaMysqlDao.listarReservas());
    }

    public List<Reserva> listar(){
        return new ArrayList<>(reserva);
    }


    public void guardar(Reserva reserva){
        reservaMysqlDao.insertar(reserva);
        cargar();
    }


    public void eliminar(Reserva reserva){
        reservaMysqlDao.eliminar(reserva.getId());
        cargar();
    }



    public void editar(Reserva reserva){
        reservaMysqlDao.editar(reserva);
        cargar();
    }
}
