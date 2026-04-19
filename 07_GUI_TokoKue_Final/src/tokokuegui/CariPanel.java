package tokokuegui;
import javax.swing.JButton; 
import javax.swing.JLabel; 
import javax.swing.JPanel; 
import javax.swing.JScrollPane; 
import javax.swing.JTextArea; 
import javax.swing.JTextField; 
import javax.swing.JOptionPane; 
import java.awt.BorderLayout; 
import java.awt.GridLayout; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.sql.Connection; 
import java.sql.ResultSet; 
import java.sql.Statement;

public class CariPanel extends JPanel { 
    private JTextField kode; 
    private JTextArea hasil;

public CariPanel() {
    setLayout(new BorderLayout());
    JPanel top = new JPanel(new GridLayout(1, 2));
    top.add(new JLabel("Kode Kue"));
    kode = new JTextField();
    top.add(kode);
    add(top, BorderLayout.NORTH);

    hasil = new JTextArea(); hasil.setEditable(false);
    add(new JScrollPane(hasil), BorderLayout.CENTER);

    JButton cari = new JButton("Cari");
    cari.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            cariData();
        }
    });
    add(cari, BorderLayout.SOUTH);
}

private void cariData() {
    try {
        Connection conn = KoneksiDB.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM kue WHERE kode = '" + kode.getText() + "'");
        if (rs.next()) {
            hasil.setText("Kode: " + rs.getString(1) +
                         "\nNama: " + rs.getString(2) +
                         "\nHarga: " + rs.getDouble(3) +
                         "\nStok: " + rs.getInt(4));
        } else hasil.setText("Kue tidak ditemukan.");
    } catch (Exception e) {
        hasil.setText("Error: " + e.getMessage());
    }
}

}