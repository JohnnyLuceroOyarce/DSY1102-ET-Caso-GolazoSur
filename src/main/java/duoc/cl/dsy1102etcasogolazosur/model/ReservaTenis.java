package duoc.cl.dsy1102etcasogolazosur.model;

import java.util.List;

public class ReservaTenis extends Reserva {
    public static final String SUPERFICIE_CEMENTO = "CEMENTO";
    public static final String SUPERFICIE_ARCILLA = "ARCILLA";
    public static final List<String> SUPERFICIES = List.of(SUPERFICIE_CEMENTO, SUPERFICIE_ARCILLA);

    private static final int VALOR_HORA = 12000;
    private static final int RECARGO_ARCILLA_POR_HORA = 3000;
    private static final int COSTO_RAQUETAS = 4000;
    private static final int HORAS_PARA_DESCUENTO = 2;
    private static final int DESCUENTO_PORCENTAJE = 10;

    private String superficie;
    private boolean arriendaRaquetas;

    public ReservaTenis() {
    }

    public ReservaTenis(String codigo, int horas, Cliente cliente,
                        String superficie, boolean arriendaRaquetas) {
        super(codigo, horas, cliente);
        setSuperficie(superficie);
        setArriendaRaquetas(arriendaRaquetas);
    }

    public String getSuperficie() {
        return superficie;
    }

    /** CEMENTO o ARCILLA. */
    public void setSuperficie(String superficie) {
        if (superficie == null || !SUPERFICIES.contains(superficie)) {
            throw new IllegalArgumentException("La superficie debe ser CEMENTO o ARCILLA.");
        }
        this.superficie = superficie;
    }

    public boolean isArriendaRaquetas() {
        return arriendaRaquetas;
    }

    public void setArriendaRaquetas(boolean arriendaRaquetas) {
        this.arriendaRaquetas = arriendaRaquetas;
    }

    @Override
    public int calcularCosto() {
        int valorPorHora = VALOR_HORA;
        if (SUPERFICIE_ARCILLA.equals(superficie)) {
            valorPorHora += RECARGO_ARCILLA_POR_HORA;
        }
        int total = getHoras() * valorPorHora;
        if (arriendaRaquetas) {
            total += COSTO_RAQUETAS;
        }
        if (getHoras() >= HORAS_PARA_DESCUENTO) {
            total = total - total * DESCUENTO_PORCENTAJE / 100;
        }
        return total;
    }

    @Override
    public String getTipo() {
        return "Tenis";
    }
}
