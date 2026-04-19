package tokokuegui;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.BorderFactory;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Font;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;

/** First Panel **/
public class HomePanel extends JPanel {

    private final Image background;

    public HomePanel() {
        // Mengambil gambar
        background = new ImageIcon(
                HomePanel.class.getResource("/assets/bg.jpg")).getImage();

        // Set layout 
        setLayout(null);  

        // Judul
        JLabel judul = new JLabel("Toko Kue KataRasa");
        judul.setFont(new Font("Serif", Font.BOLD, 31));
        judul.setForeground(Color.WHITE);
        Dimension d1 = judul.getPreferredSize();
        judul.setBounds(   // x, y, w, h
                (400 - d1.width) / 2, 60,   
                d1.width, d1.height
        );
        add(judul);

        // Slogan
        JLabel slogan = new JLabel("Setiap Gigitan, Sebuah Cerita.");
        slogan.setFont(new Font("SansSerif", Font.ITALIC, 12));
        slogan.setForeground(Color.YELLOW);
        slogan.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        Dimension d2 = slogan.getPreferredSize();
        slogan.setBounds(
                (350 - d2.width) / 2, 100,
                d2.width, d2.height
        );
        add(slogan);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
        // gambar latar 
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
        
        g2.fillRoundRect(50, 50, 400, 120, 25, 25);
        g2.setColor(Color.WHITE);
        

        

    }
}