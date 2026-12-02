package vista;
import javax.swing.*;
import java.awt.*;
public class VentanaLogin extends JFrame {
    public VentanaLogin(){
        super("StayEasy | Acceso"); setDefaultCloseOperation(EXIT_ON_CLOSE); setSize(820,490); setMinimumSize(new Dimension(700,450)); setLocationRelativeTo(null);
        JPanel marca=Estilo.panel(Estilo.NAVY,32); marca.setPreferredSize(new Dimension(300,0)); marca.setLayout(new BoxLayout(marca,BoxLayout.Y_AXIS));
        marca.add(Box.createVerticalGlue()); marca.add(Estilo.texto("StayEasy",36,Color.WHITE,true)); marca.add(Box.createVerticalStrut(12)); marca.add(Estilo.texto("GESTIÓN HOTELERA",14,new Color(110,220,208),true)); marca.add(Box.createVerticalStrut(24)); marca.add(Estilo.texto("<html>Habitaciones, huéspedes<br>y reservas en un solo lugar.</html>",16,Color.WHITE,false)); marca.add(Box.createVerticalGlue()); marca.add(Estilo.texto("STAYEASY DESKTOP / G6",11,Color.LIGHT_GRAY,true)); add(marca,BorderLayout.WEST);
        JPanel form=Estilo.panel(Color.WHITE,38); form.setLayout(new GridLayout(0,1,0,7));
        JTextField usuario=new JTextField(); JPasswordField clave=new JPasswordField(); JComboBox<String> rol=new JComboBox<>(new String[]{"Administración","Recepción"});
        form.add(Estilo.texto("Bienvenido",28,Estilo.INK,true)); form.add(Estilo.texto("Ingresa para acceder al sistema",13,Estilo.MUTED,false)); form.add(new JLabel("Usuario")); form.add(usuario); form.add(new JLabel("Contraseña")); form.add(clave); form.add(new JLabel("Rol de demostración")); form.add(rol);
        JButton entrar=Estilo.boton("Iniciar sesión",Estilo.TEAL); form.add(entrar); form.add(Estilo.texto("Modo demo · autenticación pendiente",12,Estilo.MUTED,false)); add(form);
        entrar.addActionListener(e->{ if(usuario.getText().trim().isEmpty()||clave.getPassword().length==0){JOptionPane.showMessageDialog(this,"Complete usuario y contraseña.");return;} new VentanaPrincipal((String)rol.getSelectedItem()).setVisible(true); dispose(); }); getRootPane().setDefaultButton(entrar);
    }
}
