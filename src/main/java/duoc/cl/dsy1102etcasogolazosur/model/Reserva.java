package duoc.cl.dsy1102etcasogolazosur.model;

import java.util.List;

public abstract class Reserva {
    public static final int HORAS_MINIMAS = 1;
    public static final int HORAS_MAXIMAS = 3;

    /** Estados en orden: solo se puede avanzar al siguiente. */
    public static final String ESTADO_RESERVADA = "RESERVADA";
    public static final String ESTADO_EN_JUEGO = "EN_JUEGO";
    public static final String ESTADO_FINALIZADA = "FINALIZADA";
    public static final List<String> ESTADOS = List.of(ESTADO_RESERVADA, ESTADO_EN_JUEGO, ESTADO_FINALIZADA);

    public static String CANCHA_FUTBOL="CANCHA DE FUTBOL";
    public static String CANCHA_TENIS="CANCHA DE TENIS";
    public static final List<String> CANCHAS= List.of(CANCHA_FUTBOL, CANCHA_TENIS);
    private int id;
    private String codigo;
    private int horas;
    private String estado = ESTADO_RESERVADA;
    private Cliente cliente;

    protected Reserva() {
    }

    public Reserva(String codigo, int horas, Cliente cliente) {
        setCodigo(codigo);
        setHoras(horas);
        setCliente(cliente);
        this.estado = ESTADO_RESERVADA;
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

    /** Formato RES-NNNN: prefijo RES, guion y 4 dígitos (ej.: RES-0001). */
    public void setCodigo(String codigo) {
        if (codigo == null || !codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código no debe estar vacio, ej.: RES-0001.");
        }
        this.codigo = codigo.trim().toUpperCase();
    }

    public int getHoras() {
        return horas;
    }

    /** Entre 1 y 3 horas. */
    public void setHoras(int horas) {
        if (horas < HORAS_MINIMAS || horas > HORAS_MAXIMAS) {
            throw new IllegalArgumentException("Las horas deben estar entre " + HORAS_MINIMAS
                    + " y " + HORAS_MAXIMAS + ".");
        }
        this.horas = horas;
    }

    public String getEstado() {
        return estado;
    }

    /** Lo usa el DAO al leer desde la base de datos y el controlador al editar. */
    public void setEstado(String estado) {
        if (estado == null || !ESTADOS.contains(estado)) {
            throw new IllegalArgumentException("El estado debe ser RESERVADA, EN_JUEGO o FINALIZADA.");
        }
        this.estado = estado;
    }

    /**
     * Pasa la reserva al estado siguiente (no se puede saltar ni retroceder).
     *
     * @throws IllegalStateException si ya está FINALIZADA
     */
    public void avanzarEstado() {
        int posicion = ESTADOS.indexOf(estado);
        if (posicion == ESTADOS.size() - 1) {
            throw new IllegalStateException("La reserva ya está FINALIZADA y no puede cambiar de estado.");
        }
        this.estado = ESTADOS.get(posicion + 1);
    }

    public Cliente getCliente() {
        return cliente;
    }

    /** Toda reserva debe pertenecer a un cliente registrado. */
    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("La reserva debe tener un cliente.");
        }
        this.cliente = cliente;
    }

    /**
     * Calcula el costo de la reserva según las reglas de cada tipo.
     *
     * @return costo en pesos
     */
    public abstract int calcularCosto();

    /**
     * Nombre del tipo de reserva ("Fútbol" o "Tenis").
     */
    public abstract String getTipo();

    @Override
    public String toString() {
        return "Código: " + codigo + " | Cliente: " + cliente + " | Horas: " + horas + " | Estado: " + estado;
    }
}
