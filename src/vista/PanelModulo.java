package vista;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
public class PanelModulo extends JPanel {
    private final ArrayList<JComponent> entradas = new ArrayList<>();
    public PanelModulo(String nombre,String[] campos,String[] acciones,boolean editable) {
        super(new BorderLayout(10,10));
        setBackground(Estilo.BG); setBorder(BorderFactory.createEmptyBorder(26,26,26,26));
        JLabel titulo = Estilo.texto(nombre,30,Estilo.INK,true);
        JPanel superior = Estilo.panel(Color.WHITE,20); superior.setLayout(new BorderLayout(14,14)); superior.add(titulo,BorderLayout.NORTH);
        JPanel formulario = new JPanel(new GridLayout(0,2,12,10)); formulario.setOpaque(false);
        for(String campo:campos) {
            formulario.add(new JLabel(campo)); JComponent entrada;
            switch(campo) {
                case "Estado": entrada = new JComboBox<>(new String[]{"Libre","Ocupada","En limpieza"}); break;
                case "Tipo": entrada = new JComboBox<>(new String[]{"Individual","Doble","Familiar"}); break;
                case "Canal": entrada = new JComboBox<>(new String[]{"Teléfono","Redes sociales","Plataforma de viaje"}); break;
                case "Tipo de consumo": entrada = new JComboBox<>(new String[]{"Desayuno","Lavandería","Tour"}); break;
                default: entrada = new JTextField();
            }
            if (campo.equals("Total") || campo.equals("Saldo pendiente")) ((JTextField)entrada).setEditable(false);
            entrada.setPreferredSize(new Dimension(180,32)); entradas.add(entrada); formulario.add(entrada);
        }
        superior.add(formulario,BorderLayout.CENTER);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT)); botones.setOpaque(false);
        for(String accion:acciones) {
            JButton boton = Estilo.boton(accion,Estilo.TEAL); botones.add(boton);
            boton.setEnabled(editable || accion.equals("Consultar disponibilidad"));
            boton.addActionListener(e -> JOptionPane.showMessageDialog(this,"Acción pendiente de conectar al controlador: " + accion));
        }
        JButton limpiar = Estilo.boton("Limpiar",Estilo.MUTED); botones.add(limpiar);
        limpiar.addActionListener(e -> { for(JComponent c:entradas) { if(c instanceof JTextField) ((JTextField)c).setText(""); else if(c instanceof JComboBox) ((JComboBox<?>)c).setSelectedIndex(0); } });
        superior.add(botones,BorderLayout.SOUTH); add(superior,BorderLayout.NORTH);
        JTable tabla = new JTable(new DefaultTableModel(campos,0) { public boolean isCellEditable(int fila,int columna) { return false; } });
        tabla.setRowHeight(32); tabla.setFillsViewportHeight(true); tabla.setGridColor(Estilo.BG); tabla.setSelectionBackground(new Color(204,235,232)); tabla.getTableHeader().setBackground(Estilo.NAVY); tabla.getTableHeader().setForeground(Color.WHITE); tabla.getTableHeader().setPreferredSize(new Dimension(0,36)); JScrollPane scroll=new JScrollPane(tabla); scroll.setBorder(BorderFactory.createTitledBorder("Registros · pendientes de integración")); add(scroll,BorderLayout.CENTER);
    }
}
