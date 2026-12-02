package controlador;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.function.Predicate;
import modelo.Habitacion;

/**
 * Controlador encargado de la gestion de habitaciones (RF-02):
 * registro por tipo y tarifa, control de estados operativos y consulta
 * de disponibilidad por rango de fechas usando {@link RepositorioGenerico}.
 */
public class ControladorHabitaciones {

    private final RepositorioGenerico<Habitacion> repositorioHabitaciones;

    /**
     * Crea un controlador con un repositorio propio vacio.
     */
    public ControladorHabitaciones() {
        this(new RepositorioGenerico<>());
    }

    /**
     * Crea un controlador reutilizando un repositorio de habitaciones existente.
     *
     * @param repositorioHabitaciones repositorio compartido de habitaciones
     * @throws IllegalArgumentException si el repositorio es {@code null}
     */
    public ControladorHabitaciones(RepositorioGenerico<Habitacion> repositorioHabitaciones) {
        if (repositorioHabitaciones == null) {
            throw new IllegalArgumentException("El repositorio de habitaciones no puede ser nulo.");
        }
        this.repositorioHabitaciones = repositorioHabitaciones;
    }

    public RepositorioGenerico<Habitacion> getRepositorioHabitaciones() {
        return repositorioHabitaciones;
    }

    /**
     * Registra una nueva habitacion en estado {@code LIBRE} validando que el
     * codigo no este duplicado y que los datos cumplan las reglas del dominio.
     *
     * @param codigo         codigo unico de la habitacion
     * @param tipo           tipo o categoria de habitacion
     * @param tarifaPorNoche tarifa por noche (mayor a 0)
     * @return mensaje descriptivo del resultado de la operacion
     */
    public String registrarHabitacion(String codigo, String tipo, double tarifaPorNoche) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return "Error: el codigo de la habitacion es obligatorio.";
        }
        if (buscarPorCodigo(codigo) != null) {
            return "Error: ya existe una habitacion registrada con el codigo " + codigo.trim() + ".";
        }
        try {
            Habitacion nueva = new Habitacion(codigo, tipo, tarifaPorNoche);
            repositorioHabitaciones.agregar(nueva);
            return "Habitacion " + nueva.getCodigo() + " registrada exitosamente.";
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    /**
     * Busca una habitacion por su codigo (sin distinguir mayusculas o minusculas).
     *
     * @param codigo codigo de la habitacion a buscar
     * @return la {@link Habitacion} encontrada, o {@code null} si no existe
     */
    public Habitacion buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return null;
        }
        String codigoBuscado = codigo.trim();
        return repositorioHabitaciones.buscarUno(
                h -> codigoBuscado.equalsIgnoreCase(h.getCodigo()));
    }

    /**
     * Cambia el estado operativo de una habitacion existente
     * ({@code LIBRE}, {@code OCUPADA} o {@code EN LIMPIEZA}).
     *
     * @param codigo      codigo de la habitacion
     * @param nuevoEstado nuevo estado a asignar
     * @return mensaje descriptivo del resultado
     */
    public String cambiarEstado(String codigo, String nuevoEstado) {
        Habitacion habitacion = buscarPorCodigo(codigo);
        if (habitacion == null) {
            return "Error: habitacion no encontrada.";
        }
        try {
            habitacion.setEstado(nuevoEstado);
            return "Estado de la habitacion " + habitacion.getCodigo()
                    + " actualizado a " + habitacion.getEstado() + ".";
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    /**
     * Actualiza la tarifa por noche de una habitacion existente.
     *
     * @param codigo      codigo de la habitacion
     * @param nuevaTarifa nueva tarifa por noche (mayor a 0)
     * @return mensaje descriptivo del resultado
     */
    public String actualizarTarifa(String codigo, double nuevaTarifa) {
        Habitacion habitacion = buscarPorCodigo(codigo);
        if (habitacion == null) {
            return "Error: habitacion no encontrada.";
        }
        try {
            habitacion.setTarifaPorNoche(nuevaTarifa);
            return "Tarifa de la habitacion " + habitacion.getCodigo()
                    + " actualizada a " + String.format("%.2f", habitacion.getTarifaPorNoche()) + ".";
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    /**
     * Lista todas las habitaciones registradas.
     *
     * @return lista completa de habitaciones
     */
    public List<Habitacion> listarTodas() {
        return repositorioHabitaciones.listarTodos();
    }

    /**
     * Filtra las habitaciones que coincidan con un estado especifico.
     *
     * @param estado estado buscado ({@code LIBRE}, {@code OCUPADA}, {@code EN LIMPIEZA})
     * @return lista de habitaciones en ese estado
     */
    public List<Habitacion> listarPorEstado(String estado) {
        if (estado == null || estado.trim().isEmpty()) {
            return List.of();
        }
        String buscado = estado.trim();
        return repositorioHabitaciones.buscarVarios(
                h -> buscado.equalsIgnoreCase(h.getEstado()));
    }

    /**
     * Filtra las habitaciones que coincidan con un tipo especifico.
     *
     * @param tipo tipo o categoria de habitacion
     * @return lista de habitaciones de ese tipo
     */
    public List<Habitacion> listarPorTipo(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) {
            return List.of();
        }
        String buscado = tipo.trim();
        return repositorioHabitaciones.buscarVarios(
                h -> buscado.equalsIgnoreCase(h.getTipo()));
    }

    /**
     * Lista las habitaciones cuyo estado actual es {@code LIBRE}.
     *
     * @return lista de habitaciones libres actualmente
     */
    public List<Habitacion> listarDisponiblesAhora() {
        return listarPorEstado(Habitacion.ESTADO_LIBRE);
    }

    /**
     * Consulta las habitaciones disponibles en un rango de fechas dado.
     * Valida que el rango sea coherente (salida posterior a entrada) y delega
     * la verificacion de solapamiento de reservas al predicado recibido.
     *
     * @param fechaEntrada            fecha de ingreso
     * @param fechaSalida             fecha de salida (posterior a {@code fechaEntrada})
     * @param estaDisponibleEnRango   predicado que recibe el codigo de habitacion y retorna
     *                                {@code true} si no tiene reservas solapadas en el rango
     * @return lista de habitaciones disponibles en el rango indicado
     * @throws IllegalArgumentException si las fechas o el predicado son invalidos
     */
    public List<Habitacion> consultarDisponibilidadPorFechas(
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            Predicate<String> estaDisponibleEnRango) {
        if (fechaEntrada == null || fechaSalida == null || !fechaSalida.isAfter(fechaEntrada)) {
            throw new IllegalArgumentException(
                    "Rango de fechas invalido: la fecha de salida debe ser posterior a la de entrada.");
        }
        if (estaDisponibleEnRango == null) {
            throw new IllegalArgumentException("El verificador de disponibilidad no puede ser nulo.");
        }
        return repositorioHabitaciones.buscarVarios(
                h -> !Habitacion.ESTADO_EN_LIMPIEZA.equals(h.getEstado())
                        && estaDisponibleEnRango.test(h.getCodigo()));
    }

    /**
     * Sobrecarga de conveniencia que recibe las fechas en formato {@code aaaa-mm-dd}.
     *
     * @param textoEntrada          fecha de entrada en texto
     * @param textoSalida           fecha de salida en texto
     * @param estaDisponibleEnRango predicado de disponibilidad por codigo de habitacion
     * @return lista de habitaciones disponibles en el rango indicado
     * @throws IllegalArgumentException si el formato de fecha o el rango son invalidos
     */
    public List<Habitacion> consultarDisponibilidadPorFechas(
            String textoEntrada,
            String textoSalida,
            Predicate<String> estaDisponibleEnRango) {
        if (textoEntrada == null || textoSalida == null) {
            throw new IllegalArgumentException("Las fechas de entrada y salida son obligatorias.");
        }
        try {
            LocalDate entrada = LocalDate.parse(textoEntrada.trim());
            LocalDate salida = LocalDate.parse(textoSalida.trim());
            return consultarDisponibilidadPorFechas(entrada, salida, estaDisponibleEnRango);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Formato de fecha invalido (use aaaa-mm-dd).", e);
        }
    }
}
