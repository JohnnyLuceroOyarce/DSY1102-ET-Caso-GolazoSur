package duoc.cl.dsy1102etcasogolazosur.model;

import java.util.List;

public abstract class Reserva {
    protected int id = 0;
    protected String codigo;
    protected int horas;
    protected List<String> estado =List.of("RESERVADA","EN_JUEGO","FINALIZADA");
    protected Cliente cliente ;

    public Reserva() {
    }

    public Reserva(List<String> estado, int horas, String codigo, int id, Cliente cliente) {
        this.estado = estado;
        this.horas = horas;
        this.codigo = codigo;
        this.id = id;
        this.cliente = cliente;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public List<String> getEstado() {
        return estado;
    }

    public void setEstado(List<String> estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }



    public abstract int calcularCosto();


}
