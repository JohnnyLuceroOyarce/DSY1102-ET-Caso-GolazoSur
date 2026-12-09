package duoc.cl.dsy1102etcasogolazosur.model;

import java.util.List;

public class ReservaFutbol extends Reserva implements Iluminable{
    public List<String> tipoPasto;
    public boolean conArbitro;

    public ReservaFutbol(List<String> tipoPasto, boolean conArbitro) {
        this.tipoPasto = tipoPasto;
        this.conArbitro = conArbitro;
    }

    public ReservaFutbol(List<String> estado, int horas, String codigo, int id, Cliente cliente, List<String> tipoPasto, boolean conArbitro) {
        super(estado, horas, codigo, id, cliente);
        this.tipoPasto = tipoPasto;
        this.conArbitro = conArbitro;
    }

    public List<String> getTipoPasto() {
        return tipoPasto;
    }

    public void setTipoPasto(List<String> tipoPasto) {
        this.tipoPasto = tipoPasto;
    }

    public boolean isConArbitro() {
        return conArbitro;
    }

    public void setConArbitro(boolean conArbitro) {
        this.conArbitro = conArbitro;
    }

    @Override
    public int calcularCosto() {
        return 0;
    }

    @Override
    public boolean isConLuz() {
        return false;
    }

    @Override
    public int calcularCostoLuz() {
        if (isConLuz()){
            return 6000;
        }else{
            return 0;
        }
    }
}
