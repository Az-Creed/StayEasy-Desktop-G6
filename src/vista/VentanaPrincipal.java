package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class VentanaPrincipal extends JFrame {

    private JTabbedPane pestanas;
    private JTable tablaHabitaciones;
    private DefaultTableModel modeloTablaHabitaciones;
    private JTable tablaReservas;
    private DefaultTableModel modeloTablaReservas;

    private JTextField txtCodigoReserva;
    private JTextField txtCedulaHuesped;
    private JTextField txtCodigoHabitacion;
    private JTextField txtFechaEntrada;
    private JTextField txtFechaSalida;
    private JComboBox<String> cmbCanalOrigen;
    private JButton btnRegistrarReserva;
    private JButton btnEjecutarCheckIn;
    private JButton btnCancelarReserva;

    public VentanaPrincipal() {
        setTitle("StayEasy Desktop - Gestion Hotelera (Grupo G6 JFRAMES)");
        setSize(900, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        pestanas = new JTabbedPane();
        pestanas.addTab("Habitaciones", construirPanelHabitaciones());
        pestanas.addTab("Reservas y Check-In", construirPanelReservas());
        add(pestanas, BorderLayout.CENTER);
    }

    private JPanel construirPanelHabitaciones() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        String[] columnas = {"Codigo", "Tipo", "Tarifa por Noche", "Estado"};
        modeloTablaHabitaciones = new DefaultTableModel(columnas, 0);
        tablaHabitaciones = new JTable(modeloTablaHabitaciones);
        panel.add(new JScrollPane(tablaHabitaciones), BorderLayout.CENTER);
        return panel;
    }

    private JPanel construirPanelReservas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JPanel formulario = new JPanel(new GridLayout(6, 2, 8, 8));
        txtCodigoReserva = new JTextField();
        txtCedulaHuesped = new JTextField();
        txtCodigoHabitacion = new JTextField();
        txtFechaEntrada = new JTextField();
        txtFechaSalida = new JTextField();
        String[] canales = {"Presencial", "Telefono", "Web"};
        cmbCanalOrigen = new JComboBox<>(canales);

        formulario.add(new JLabel("Codigo de Reserva:"));
        formulario.add(txtCodigoReserva);
        formulario.add(new JLabel("Cedula del Huesped:"));
        formulario.add(txtCedulaHuesped);
        formulario.add(new JLabel("Codigo de Habitacion:"));
        formulario.add(txtCodigoHabitacion);
        formulario.add(new JLabel("Fecha Entrada (aaaa-mm-dd):"));
        formulario.add(txtFechaEntrada);
        formulario.add(new JLabel("Fecha Salida (aaaa-mm-dd):"));
        formulario.add(txtFechaSalida);
        formulario.add(new JLabel("Canal de Origen:"));
        formulario.add(cmbCanalOrigen);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        btnRegistrarReserva = new JButton("Registrar Reserva");
        btnEjecutarCheckIn = new JButton("Ejecutar Check-In");
        btnCancelarReserva = new JButton("Cancelar Reserva");

        panelBotones.add(btnRegistrarReserva);
        panelBotones.add(btnEjecutarCheckIn);
        panelBotones.add(btnCancelarReserva);

        JPanel superior = new JPanel(new BorderLayout());
        superior.add(formulario, BorderLayout.CENTER);
        superior.add(panelBotones, BorderLayout.SOUTH);

        String[] columnasReservas = {"Codigo", "Cedula", "Habitacion", "Entrada", "Salida", "Canal", "Estado"};
        modeloTablaReservas = new DefaultTableModel(columnasReservas, 0);
        tablaReservas = new JTable(modeloTablaReservas);

        panel.add(superior, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaReservas), BorderLayout.CENTER);

        return panel;
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public JTable getTablaHabitaciones() {
        return tablaHabitaciones;
    }

    public DefaultTableModel getModeloTablaHabitaciones() {
        return modeloTablaHabitaciones;
    }

    public JTable getTablaReservas() {
        return tablaReservas;
    }

    public DefaultTableModel getModeloTablaReservas() {
        return modeloTablaReservas;
    }

    public JTextField getTxtCodigoReserva() {
        return txtCodigoReserva;
    }

    public JTextField getTxtCedulaHuesped() {
        return txtCedulaHuesped;
    }

    public JTextField getTxtCodigoHabitacion() {
        return txtCodigoHabitacion;
    }

    public JTextField getTxtFechaEntrada() {
        return txtFechaEntrada;
    }

    public JTextField getTxtFechaSalida() {
        return txtFechaSalida;
    }

    public JComboBox<String> getCmbCanalOrigen() {
        return cmbCanalOrigen;
    }

    public JButton getBtnRegistrarReserva() {
        return btnRegistrarReserva;
    }

    public JButton getBtnEjecutarCheckIn() {
        return btnEjecutarCheckIn;
    }

    public JButton getBtnCancelarReserva() {
        return btnCancelarReserva;
    }
}