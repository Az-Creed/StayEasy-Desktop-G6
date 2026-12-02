package modelo;

import java.util.Objects;

/**
 * Representa una habitacion del hostal StayEasy con su codigo identificador,
 * tipo, tarifa por noche y estado operativo actual.
 */
public class Habitacion {

    public static final String ESTADO_LIBRE = "LIBRE";
    public static final String ESTADO_OCUPADA = "OCUPADA";
    public static final String ESTADO_EN_LIMPIEZA = "EN LIMPIEZA";

    private String codigo;
    private String tipo;
    private double tarifaPorNoche;
    private String estado;

    /**
     * Constructor por defecto requerido para inicializacion basica.
     * Inicializa el estado en {@link #ESTADO_LIBRE}.
     */
    public Habitacion() {
        this.estado = ESTADO_LIBRE;
    }

    /**
     * Crea una habitacion con estado inicial {@link #ESTADO_LIBRE}.
     *
     * @param codigo         codigo unico de la habitacion (por ejemplo, "101")
     * @param tipo           tipo de habitacion (por ejemplo, "Individual", "Doble", "Suite")
     * @param tarifaPorNoche tarifa por noche (debe ser mayor a 0)
     */
    public Habitacion(String codigo, String tipo, double tarifaPorNoche) {
        this(codigo, tipo, tarifaPorNoche, ESTADO_LIBRE);
    }

    /**
     * Crea una habitacion especificando todos sus atributos validados.
     *
     * @param codigo         codigo unico de la habitacion
     * @param tipo           tipo de habitacion
     * @param tarifaPorNoche tarifa por noche (mayor a 0)
     * @param estado         estado inicial ({@code LIBRE}, {@code OCUPADA} o {@code EN LIMPIEZA})
     */
    public Habitacion(String codigo, String tipo, double tarifaPorNoche, String estado) {
        this.codigo = validarTexto(codigo, "El codigo de la habitacion no puede estar vacio.");
        this.tipo = validarTexto(tipo, "El tipo de habitacion no puede estar vacio.");
        this.tarifaPorNoche = validarTarifa(tarifaPorNoche);
        this.estado = validarYNormalizarEstado(estado);
    }

    public String getCodigo() {
        return codigo;
    }

    /**
     * Establece el codigo de la habitacion validando que no sea nulo ni vacio.
     *
     * @param codigo codigo identificador de la habitacion
     */
    public void setCodigo(String codigo) {
        this.codigo = validarTexto(codigo, "El codigo de la habitacion no puede estar vacio.");
    }

    public String getTipo() {
        return tipo;
    }

    /**
     * Establece el tipo de habitacion validando que no sea nulo ni vacio.
     *
     * @param tipo tipo o categoria de habitacion
     */
    public void setTipo(String tipo) {
        this.tipo = validarTexto(tipo, "El tipo de habitacion no puede estar vacio.");
    }

    public double getTarifaPorNoche() {
        return tarifaPorNoche;
    }

    /**
     * Establece la tarifa por noche validando que sea positiva.
     *
     * @param tarifaPorNoche valor monetario por noche
     */
    public void setTarifaPorNoche(double tarifaPorNoche) {
        this.tarifaPorNoche = validarTarifa(tarifaPorNoche);
    }

    public String getEstado() {
        return estado;
    }

    /**
     * Actualiza el estado de la habitacion normalizando valores permitidos:
     * {@code LIBRE}, {@code OCUPADA} o {@code EN LIMPIEZA}.
     *
     * @param estado nuevo estado de la habitacion
     */
    public void setEstado(String estado) {
        this.estado = validarYNormalizarEstado(estado);
    }

    private static String validarTexto(String valor, String mensajeError) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(mensajeError);
        }
        return valor.trim();
    }

    private static double validarTarifa(double tarifa) {
        if (tarifa <= 0) {
            throw new IllegalArgumentException("La tarifa por noche debe ser mayor a 0.");
        }
        return tarifa;
    }

    private static String validarYNormalizarEstado(String estado) {
        String normalizado = validarTexto(estado, "El estado de la habitacion no puede estar vacio.").toUpperCase();
        if (!ESTADO_LIBRE.equals(normalizado)
                && !ESTADO_OCUPADA.equals(normalizado)
                && !ESTADO_EN_LIMPIEZA.equals(normalizado)) {
            throw new IllegalArgumentException(
                    "Estado invalido: '" + estado + "'. Valores permitidos: LIBRE, OCUPADA, EN LIMPIEZA.");
        }
        return normalizado;
    }

    /**
     * Indica si la habitacion se encuentra actualmente libre para check-in.
     *
     * @return {@code true} si su estado es {@link #ESTADO_LIBRE}
     */
    public boolean estaLibre() {
        return ESTADO_LIBRE.equals(estado);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Habitacion)) {
            return false;
        }
        Habitacion otra = (Habitacion) obj;
        return codigo != null && otra.codigo != null && codigo.equalsIgnoreCase(otra.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo == null ? null : codigo.toLowerCase());
    }

    @Override
    public String toString() {
        return String.format("Habitacion[codigo=%s, tipo=%s, tarifa=%.2f, estado=%s]",
                codigo, tipo, tarifaPorNoche, estado);
    }
}
