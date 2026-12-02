package vista;
import javax.swing.*;
import java.awt.*;
public final class Estilo {
    public static final Color NAVY=new Color(19,37,55), TEAL=new Color(0,117,112), BG=new Color(241,245,249), INK=new Color(25,43,59), MUTED=new Color(85,103,119);
    private Estilo() {}
    public static JLabel texto(String s,int n,Color c,boolean bold){ JLabel l=new JLabel(s); l.setFont(new Font("SansSerif",bold?Font.BOLD:Font.PLAIN,n)); l.setForeground(c); return l; }
    public static JPanel panel(Color c,int p){ JPanel x=new JPanel(); x.setBackground(c); x.setBorder(BorderFactory.createEmptyBorder(p,p,p,p)); return x; }
    public static JButton boton(String s,Color c){ JButton b=new JButton(s); b.setBackground(c); b.setForeground(Color.WHITE); b.setFont(new Font("SansSerif",Font.BOLD,13)); b.setFocusPainted(false); b.setBorder(BorderFactory.createEmptyBorder(11,16,11,16)); b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); b.setOpaque(true); return b; }
    public static void iniciar(){ try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); } catch(Exception e) { /* conservar estilo predeterminado */ } UIManager.put("Label.font",new Font("SansSerif",Font.PLAIN,13)); UIManager.put("TextField.font",new Font("SansSerif",Font.PLAIN,14)); UIManager.put("ComboBox.font",new Font("SansSerif",Font.PLAIN,13)); }
}
