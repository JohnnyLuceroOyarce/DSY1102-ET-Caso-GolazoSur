package duoc.cl.dsy1102etcasogolazosur.model;

import java.util.List;

public class ReservaTenis extends Reserva {
    public List<String> superficie;
    public boolean arriendaRaquetas;

    public ReservaTenis(List<String> superficie, boolean arriendaRaquetas) {
        this.superficie = superficie;
        this.arriendaRaquetas = arriendaRaquetas;
    }

    public ReservaTenis(List<String> estado, int horas, String codigo, int id, Cliente cliente, List<String> superficie, boolean arriendaRaquetas) {
        super(estado, horas, codigo, id, cliente);
        this.superficie = superficie;
        this.arriendaRaquetas = arriendaRaquetas;
    }



    @Override
    public int calcularCosto() {
        return 0;
    }
}
