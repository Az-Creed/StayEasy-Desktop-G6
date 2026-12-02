package vista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import controlador.ControladorHabitaciones;
import controlador.ControladorLogin;
import controlador.ControladorReservasCheckIn;
import controlador.RepositorioGenerico;
import modelo.Habitacion;
import modelo.Reserva;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                ControladorLogin ctrlLogin = new ControladorLogin();
                VentanaLogin ventanaLogin = new VentanaLogin();

                ventanaLogin.getBtnIngresar().addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        String usuario = ventanaLogin.getTxtUsuario().getText();
                        String clave = new String(ventanaLogin.getTxtClave().getPassword());

                        if (ctrlLogin.autenticar(usuario, clave)) {
                            ventanaLogin.dispose();
                            iniciarSistemaPrincipal();
                        } else {
                            ventanaLogin.mostrarError("Usuario o contrasena incorrectos.");
                            ventanaLogin.limpiarCampos();
                        }
                    }
                });

                ventanaLogin.getBtnLimpiar().addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        ventanaLogin.limpiarCampos();
                    }
                });

                ventanaLogin.setVisible(true);
            }
        });
    }

    private static void iniciarSistemaPrincipal() {
        RepositorioGenerico<Habitacion> repoHabitaciones = new RepositorioGenerico<>();
        RepositorioGenerico<Reserva> repoReservas = new RepositorioGenerico<>();

        ControladorHabitaciones ctrlHabitaciones = new ControladorHabitaciones(repoHabitaciones);
        ControladorReservasCheckIn ctrlReservas = new ControladorReservasCheckIn(repoReservas, repoHabitaciones);

        repoHabitaciones.agregar(new Habitacion("101", "Simple", 45.0, "LIBRE"));
        repoHabitaciones.agregar(new Habitacion("102", "Doble", 75.0, "LIBRE"));
        repoHabitaciones.agregar(new Habitacion("201", "Suite", 120.0, "LIBRE"));

        VentanaPrincipal ventana = new VentanaPrincipal();
        actualizarTablaHabitaciones(ventana, repoHabitaciones);

        ventana.getBtnRegistrarReserva().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codigo = ventana.getTxtCodigoReserva().getText();
                String cedula = ventana.getTxtCedulaHuesped().getText();
                String habitacion = ventana.getTxtCodigoHabitacion().getText();
                String entrada = ventana.getTxtFechaEntrada().getText();
                String salida = ventana.getTxtFechaSalida().getText();
                String canal = (String) ventana.getCmbCanalOrigen().getSelectedItem();

                String resultado = ctrlReservas.registrarReserva(codigo, cedula, habitacion, entrada, salida, canal);
                ventana.mostrarMensaje(resultado);
                actualizarTablaReservas(ventana, repoReservas);
            }
        });

        ventana.getBtnEjecutarCheckIn().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codigo = ventana.getTxtCodigoReserva().getText();
                String resultado = ctrlReservas.ejecutarCheckIn(codigo);
                ventana.mostrarMensaje(resultado);
                actualizarTablaReservas(ventana, repoReservas);
                actualizarTablaHabitaciones(ventana, repoHabitaciones);
            }
        });

        ventana.getBtnCancelarReserva().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codigo = ventana.getTxtCodigoReserva().getText();
                String resultado = ctrlReservas.cancelarReserva(codigo);
                ventana.mostrarMensaje(resultado);
                actualizarTablaReservas(ventana, repoReservas);
                actualizarTablaHabitaciones(ventana, repoHabitaciones);
            }
        });

        ventana.setVisible(true);
    }

    private static void actualizarTablaHabitaciones(VentanaPrincipal ventana, RepositorioGenerico<Habitacion> repo) {
        DefaultTableModel modelo = ventana.getModeloTablaHabitaciones();
        modelo.setRowCount(0);
        for (Habitacion h : repo.listarTodos()) {
            modelo.addRow(new Object[]{
                h.getCodigo(),
                h.getTipo(),
                h.getTarifaPorNoche(),
                h.getEstado()
            });
        }
    }

    private static void actualizarTablaReservas(VentanaPrincipal ventana, RepositorioGenerico<Reserva> repo) {
        DefaultTableModel modelo = ventana.getModeloTablaReservas();
        modelo.setRowCount(0);
        for (Reserva r : repo.listarTodos()) {
            modelo.addRow(new Object[]{
                r.getCodigoReserva(),
                r.getCedulaHuesped(),
                r.getCodigoHabitacion(),
                r.getFechaEntrada(),
                r.getFechaSalida(),
                r.getCanalOrigen(),
                r.getEstadoReserva()
            });
        }
    }
}