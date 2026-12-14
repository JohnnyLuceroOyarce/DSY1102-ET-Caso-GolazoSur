package duoc.cl.dsy1102etcasogolazosur.Repository;

import duoc.cl.dsy1102etcasogolazosur.dao.ClienteMysqlDao;
import duoc.cl.dsy1102etcasogolazosur.dao.ReservaMysqlDao;
import duoc.cl.dsy1102etcasogolazosur.model.Cliente;
import duoc.cl.dsy1102etcasogolazosur.model.Reserva;

import java.util.ArrayList;
import java.util.List;

public class ClienteRepository {
    private final ClienteMysqlDao clienteMysqlDao = new ClienteMysqlDao();
    private final List<Cliente> clientes = new ArrayList<>();

    public void cargar(){
        clientes.clear();
        clientes.addAll(clienteMysqlDao.listarClientes());
    }

    public List<Cliente> listar(){
        return new ArrayList<>(clientes);
    }

    public Cliente buscarPorRut(String rut){
        for (Cliente c: clientes){
            if (c.getRut().equals(rut.trim().toUpperCase())){
                return c;
            }
        }
        return null;
    }
    public void eliminar(Cliente cliente){
        clienteMysqlDao.eliminar(cliente.getRut());
        cargar();


    }

    public void guardar(Cliente cliente){
        clienteMysqlDao.insertar(cliente);
        cargar();
    }


}
