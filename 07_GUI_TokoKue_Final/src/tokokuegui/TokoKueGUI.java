package tokokuegui;

import javax.swing.SwingUtilities;

public class TokoKueGUI { 
    public static void main(String[] args) { 
        SwingUtilities.invokeLater(() -> new MainFrame()); 
    } 
}
