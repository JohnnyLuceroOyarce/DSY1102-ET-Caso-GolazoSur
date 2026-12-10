package duoc.cl.dsy1102etcasogolazosur.model;

import java.util.List;

public class ReservaFutbol extends Reserva implements Iluminable{
    public static final String PASTO_SINTETICO = "SINTETICO";
    public static final String PASTO_NATURAL = "NATURAL";
    public static final List<String> TIPOS_PASTO = List.of(PASTO_SINTETICO, PASTO_NATURAL);

    private static final int VALOR_HORA = 25000;
    private static final int RECARGO_NATURAL_PORCENTAJE = 20;
    private static final int COSTO_ARBITRO = 12000;

    private String tipoPasto;
    private boolean conArbitro;
    private boolean conLuz;

    public ReservaFutbol() {
    }

    public ReservaFutbol(String codigo, int horas, Cliente cliente,
                         String tipoPasto, boolean conArbitro, boolean conLuz) {
        super(codigo, horas, cliente);
        setTipoPasto(tipoPasto);
        setConArbitro(conArbitro);
        setConLuz(conLuz);
    }

    public String getTipoPasto() {
        return tipoPasto;
    }

    /** SINTETICO o NATURAL. */
    public void setTipoPasto(String tipoPasto) {
        if (tipoPasto == null || !TIPOS_PASTO.contains(tipoPasto)) {
            throw new IllegalArgumentException("El tipo de pasto debe ser SINTETICO o NATURAL.");
        }
        this.tipoPasto = tipoPasto;
    }

    public boolean isConArbitro() {
        return conArbitro;
    }

    public void setConArbitro(boolean conArbitro) {
        this.conArbitro = conArbitro;
    }

    @Override
    public boolean isConLuz() {
        return conLuz;
    }

    public void setConLuz(boolean conLuz) {
        this.conLuz = conLuz;
    }

    @Override
    public int calcularCostoLuz() {
        return conLuz ? COSTO_LUZ : 0;
    }

    @Override
    public int calcularCosto() {
        int valorHoras = getHoras() * VALOR_HORA;
        if (PASTO_NATURAL.equals(tipoPasto)) {
            valorHoras = valorHoras + valorHoras * RECARGO_NATURAL_PORCENTAJE / 100;
        }
        int total = valorHoras;
        if (conArbitro) {
            total += COSTO_ARBITRO;
        }
        total += calcularCostoLuz();
        return total;
    }

    @Override
    public String getTipo() {
        return "Fútbol";
    }
}
