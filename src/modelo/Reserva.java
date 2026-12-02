package modelo;

import java.time.LocalDate;

public class Reserva {

    private String codigoReserva;
    private String cedulaHuesped;
    private String codigoHabitacion;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private String canalOrigen;
    private String estadoReserva;

    public Reserva() {
    }

    public Reserva(String codigoReserva, String cedulaHuesped, String codigoHabitacion, LocalDate fechaEntrada, LocalDate fechaSalida, String canalOrigen, String estadoReserva) {
        this.codigoReserva = codigoReserva;
        this.cedulaHuesped = cedulaHuesped;
        this.codigoHabitacion = codigoHabitacion;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.canalOrigen = canalOrigen;
        this.estadoReserva = estadoReserva;
    }

    public String getCodigoReserva() {
        return codigoReserva;
    }

    public void setCodigoReserva(String codigoReserva) {
        this.codigoReserva = codigoReserva;
    }

    public String getCedulaHuesped() {
        return cedulaHuesped;
    }

    public void setCedulaHuesped(String cedulaHuesped) {
        this.cedulaHuesped = cedulaHuesped;
    }

    public String getCodigoHabitacion() {
        return codigoHabitacion;
    }

    public void setCodigoHabitacion(String codigoHabitacion) {
        this.codigoHabitacion = codigoHabitacion;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public String getCanalOrigen() {
        return canalOrigen;
    }

    public void setCanalOrigen(String canalOrigen) {
        this.canalOrigen = canalOrigen;
    }

    public String getEstadoReserva() {
        return estadoReserva;
    }

    public void setEstadoReserva(String estadoReserva) {
        this.estadoReserva = estadoReserva;
    }

    public boolean seSolapaCon(LocalDate nuevaEntrada, LocalDate nuevaSalida) {
        if (fechaEntrada == null || fechaSalida == null || nuevaEntrada == null || nuevaSalida == null) {
            return false;
        }
        if ("CANCELADA".equalsIgnoreCase(estadoReserva) || "FINALIZADA".equalsIgnoreCase(estadoReserva)) {
            return false;
        }
        return fechaEntrada.isBefore(nuevaSalida) && fechaSalida.isAfter(nuevaEntrada);
    }
}