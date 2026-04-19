package tokokuegui;

import javax.swing.JFrame; 
import javax.swing.JMenu; 
import javax.swing.JMenuBar; 
import javax.swing.JMenuItem; 
import javax.swing.JPanel; 
import java.awt.CardLayout; 
import java.awt.Color;
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener;

/**
 *
 * @author Ziyad
 */

public class MainFrame extends JFrame { 
    private CardLayout cl; 
    private JPanel cardPanel;
    /* private CardLayout cardLayout = new CardLayout(); */

public MainFrame() {
    setTitle("Toko Kue KataRasa");
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setSize(600, 400);
    setLocationRelativeTo(null);

    JMenuBar menuBar = new JMenuBar();
    JMenu menu = new JMenu("Menu");

    String[] menuItems = {"Home", "Tambah", "Edit", "Hapus", "Tampil", "Cari", "Keluar"};
    for (String m : menuItems) {
        JMenuItem item = new JMenuItem(m);
        menu.add(item);
        item.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                navigate(m);
            }
        });
    }
    

    menuBar.add(menu);
    setJMenuBar(menuBar);

    cardPanel = new JPanel();
    cl = new CardLayout();
    cardPanel.setLayout(cl);
    cardPanel.add(new HomePanel(), "Home");
    cardPanel.add(new TambahPanel(), "Tambah");
    cardPanel.add(new EditPanel(), "Edit");
    cardPanel.add(new HapusPanel(), "Hapus");
    cardPanel.add(new TampilPanel(), "Tampil");
    cardPanel.add(new CariPanel(), "Cari");
    
    cl.show(cardPanel, "Home");

    add(cardPanel);
    setVisible(true);
}

private void navigate(String name) {
    if (name.equals("Keluar")) System.exit(0);
    cl.show(cardPanel, name);
}

}
