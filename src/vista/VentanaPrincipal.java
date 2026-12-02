package vista;
import javax.swing.*;
import java.awt.*;
public class VentanaPrincipal extends JFrame {
    private final CardLayout tarjetas = new CardLayout();
    private final JPanel contenido = new JPanel(tarjetas);
    public VentanaPrincipal(String rol) {
        super("StayEasy Desktop | " + rol);
        setDefaultCloseOperation(EXIT_ON_CLOSE); setSize(1000,650); setLocationRelativeTo(null);
        setSize(1180,760); setMinimumSize(new Dimension(900,650)); setLocationRelativeTo(null);
        JPanel menu=Estilo.panel(Estilo.NAVY,16); menu.setPreferredSize(new Dimension(220,0)); menu.setLayout(new GridLayout(0,1,0,8));
        menu.add(Estilo.texto("StayEasy",26,Color.WHITE,true)); menu.add(Estilo.texto(rol,13,new Color(110,220,208),true));
        add(menu,BorderLayout.WEST); add(contenido,BorderLayout.CENTER);
        JPanel pie=Estilo.panel(Estilo.BG,8); pie.add(Estilo.texto("Modo prototipo · datos y reglas de negocio pendientes de integración",12,Estilo.MUTED,false)); add(pie,BorderLayout.SOUTH);
        JButton inicio=Estilo.boton("Inicio",Estilo.TEAL); menu.add(inicio); contenido.add(inicioPanel(),"Inicio"); inicio.addActionListener(e->tarjetas.show(contenido,"Inicio"));
        agregar(menu,"Habitaciones",new String[]{"Número","Tipo","Tarifa por noche","Estado","Desde (AAAA-MM-DD)","Hasta (AAAA-MM-DD)"},new String[]{"Registrar","Actualizar estado","Consultar disponibilidad"},rol.equals("Administración"));
        agregar(menu,"Huéspedes",new String[]{"Identificación","Nombre","Nacionalidad","Teléfono","Correo"},new String[]{"Registrar"},true);
        agregar(menu,"Reservas",new String[]{"Código reserva","Identificación huésped","Número habitación","Entrada (AAAA-MM-DD)","Salida (AAAA-MM-DD)","Canal"},new String[]{"Crear reserva","Cancelar reserva"},true);
        agregar(menu,"Check-in",new String[]{"Código reserva","Número habitación"},new String[]{"Confirmar ingreso"},true);
        agregar(menu,"Consumos",new String[]{"Número habitación","Tipo de consumo","Descripción","Monto"},new String[]{"Registrar consumo"},true);
        agregar(menu,"Check-out",new String[]{"Código reserva","Noches","Tarifa","Consumos","Total","Saldo pendiente"},new String[]{"Consultar total","Confirmar salida"},true);
        JButton salir = Estilo.boton("Cerrar sesión",new Color(65,83,101)); menu.add(salir);
        salir.addActionListener(e -> { new VentanaLogin().setVisible(true); dispose(); });
    }
    private JPanel inicioPanel(){
        JPanel p=Estilo.panel(Estilo.BG,28); p.setLayout(new BorderLayout(0,24));
        JPanel cab=Estilo.panel(Estilo.BG,0); cab.setLayout(new GridLayout(2,1,0,6)); cab.add(Estilo.texto("Panel de control",30,Estilo.INK,true)); cab.add(Estilo.texto("Bienvenido a la gestión de StayEasy",15,Estilo.MUTED,false)); p.add(cab,BorderLayout.NORTH);
        JPanel cuerpo=Estilo.panel(Estilo.BG,0); cuerpo.setLayout(new BorderLayout(0,20)); JPanel cards=new JPanel(new GridLayout(1,3,14,0)); cards.setOpaque(false);
        String[] estados={"Habitaciones libres","Habitaciones ocupadas","En limpieza"}; Color[] colores={Estilo.TEAL,new Color(170,70,65),new Color(155,105,30)};
        for(int i=0;i<estados.length;i++){ JPanel c=Estilo.panel(Color.WHITE,18); c.setLayout(new GridLayout(3,1,0,8)); c.add(Estilo.texto(estados[i],14,Estilo.INK,true)); c.add(Estilo.texto("—",34,colores[i],true)); c.add(Estilo.texto("Sin datos conectados",12,Estilo.MUTED,false)); cards.add(c); } cuerpo.add(cards,BorderLayout.NORTH);
        JPanel accesos=Estilo.panel(Color.WHITE,24); accesos.setLayout(new GridLayout(0,2,14,14)); for(String nombre:new String[]{"Habitaciones","Huéspedes","Reservas","Check-in","Consumos","Check-out"}){ JButton b=Estilo.boton(nombre,Estilo.TEAL); b.addActionListener(e->tarjetas.show(contenido,nombre)); accesos.add(b); } cuerpo.add(accesos,BorderLayout.CENTER); p.add(cuerpo); return p;
    }
    private void agregar(JPanel menu,String nombre,String[] campos,String[] acciones,boolean editable) {
        JButton boton = Estilo.boton(nombre,Estilo.NAVY); menu.add(boton);
        contenido.add(new PanelModulo(nombre,campos,acciones,editable),nombre);
        boton.addActionListener(e -> tarjetas.show(contenido,nombre));
    }
}
