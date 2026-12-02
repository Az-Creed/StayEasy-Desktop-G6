package controlador;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import modelo.Habitacion;
import modelo.Reserva;

public class ControladorReservasCheckIn {

    private final RepositorioGenerico<Reserva> repositorioReservas;
    private final RepositorioGenerico<Habitacion> repositorioHabitaciones;

    public ControladorReservasCheckIn(RepositorioGenerico<Reserva> repositorioReservas, RepositorioGenerico<Habitacion> repositorioHabitaciones) {
        this.repositorioReservas = repositorioReservas;
        this.repositorioHabitaciones = repositorioHabitaciones;
    }

    public RepositorioGenerico<Reserva> getRepositorioReservas() {
        return repositorioReservas;
    }

    public RepositorioGenerico<Habitacion> getRepositorioHabitaciones() {
        return repositorioHabitaciones;
    }

    public boolean validarDisponibilidad(String codigoHabitacion, LocalDate entrada, LocalDate salida) {
        if (codigoHabitacion == null || codigoHabitacion.trim().isEmpty()) {
            return false;
        }
        if (entrada == null || salida == null || !salida.isAfter(entrada)) {
            return false;
        }
        List<Reserva> lista = repositorioReservas.listarTodos();
        for (Reserva r : lista) {
            if (codigoHabitacion.equalsIgnoreCase(r.getCodigoHabitacion()) && r.seSolapaCon(entrada, salida)) {
                return false;
            }
        }
        return true;
    }

    public String registrarReserva(String codigoReserva, String cedulaHuesped, String codigoHabitacion, String textoEntrada, String textoSalida, String canalOrigen) {
        if (codigoReserva == null || codigoReserva.trim().isEmpty() || cedulaHuesped == null || cedulaHuesped.trim().isEmpty()) {
            return "Error: complete codigo de reserva y cedula del huesped.";
        }
        Habitacion habitacion = buscarHabitacion(codigoHabitacion);
        if (habitacion == null) {
            return "Error: la habitacion ingresada no existe.";
        }
        LocalDate entrada;
        LocalDate salida;
        try {
            entrada = LocalDate.parse(textoEntrada.trim());
            salida = LocalDate.parse(textoSalida.trim());
        } catch (DateTimeParseException e) {
            return "Error: formato de fecha invalido (use aaaa-mm-dd).";
        }
        if (!salida.isAfter(entrada)) {
            return "Error: la fecha de salida debe ser posterior a la entrada.";
        }
        if (!validarDisponibilidad(codigoHabitacion, entrada, salida)) {
            return "Error: habitacion ocupada o reservada en ese rango de fechas.";
        }
        Reserva nueva = new Reserva(codigoReserva.trim(), cedulaHuesped.trim(), codigoHabitacion.trim(), entrada, salida, canalOrigen, "CONFIRMADA");
        repositorioReservas.agregar(nueva);
        return "Reserva registrada exitosamente.";
    }

    public String cancelarReserva(String codigoReserva) {
        Reserva reserva = buscarReserva(codigoReserva);
        if (reserva == null) {
            return "Error: reserva no encontrada.";
        }
        if ("CANCELADA".equalsIgnoreCase(reserva.getEstadoReserva()) || "FINALIZADA".equalsIgnoreCase(reserva.getEstadoReserva())) {
            return "Error: la reserva ya no puede cancelarse.";
        }
        if ("ACTIVA".equalsIgnoreCase(reserva.getEstadoReserva())) {
            Habitacion hab = buscarHabitacion(reserva.getCodigoHabitacion());
            if (hab != null) {
                hab.setEstado("LIBRE");
            }
        }
        reserva.setEstadoReserva("CANCELADA");
        return "Reserva cancelada correctamente.";
    }

    public String ejecutarCheckIn(String codigoReserva) {
        Reserva reserva = buscarReserva(codigoReserva);
        if (reserva == null) {
            return "Error: reserva no encontrada.";
        }
        if (!"CONFIRMADA".equalsIgnoreCase(reserva.getEstadoReserva())) {
            return "Error: solo se permite check-in en reservas CONFIRMADAS.";
        }
        Habitacion hab = buscarHabitacion(reserva.getCodigoHabitacion());
        if (hab == null) {
            return "Error: habitacion no encontrada.";
        }
        if (!"LIBRE".equalsIgnoreCase(hab.getEstado())) {
            return "Error: la habitacion no esta LIBRE.";
        }
        reserva.setEstadoReserva("ACTIVA");
        hab.setEstado("OCUPADA");
        return "Check-in realizado. Habitacion " + hab.getCodigo() + " ahora esta OCUPADA.";
    }

    private Habitacion buscarHabitacion(String codigo) {
        if (codigo == null) {
            return null;
        }
        for (Habitacion h : repositorioHabitaciones.listarTodos()) {
            if (codigo.trim().equalsIgnoreCase(h.getCodigo())) {
                return h;
            }
        }
        return null;
    }

    private Reserva buscarReserva(String codigo) {
        if (codigo == null) {
            return null;
        }
        for (Reserva r : repositorioReservas.listarTodos()) {
            if (codigo.trim().equalsIgnoreCase(r.getCodigoReserva())) {
                return r;
            }
        }
        return null;
    }
}