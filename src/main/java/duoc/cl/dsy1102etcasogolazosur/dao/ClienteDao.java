package duoc.cl.dsy1102etcasogolazosur.dao;

import duoc.cl.dsy1102etcasogolazosur.model.Cliente;

import java.util.List;

public interface ClienteDao {

    List<Cliente> listarClientes();

    void insertar(Cliente cliente);


    void eliminar(String rut);
}
