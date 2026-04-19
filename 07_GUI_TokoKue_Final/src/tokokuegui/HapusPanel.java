package tokokuegui;

import javax.swing.JButton; 
import javax.swing.JLabel; 
import javax.swing.JPanel; 
import javax.swing.JTextField; 
import javax.swing.JOptionPane; 
import java.awt.GridLayout; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.sql.Connection; 
import java.sql.Statement;

public class HapusPanel extends JPanel { private JTextField kode;

public HapusPanel() {
    setLayout(new GridLayout(2, 2, 5, 5));
    add(new JLabel("Kode Kue")); kode = new JTextField(); add(kode);

    JButton hapus = new JButton("Hapus");
    hapus.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            hapusData();
        }
    });
    add(hapus);
}

private void hapusData() {
    try {
        Connection conn = KoneksiDB.getConnection();
        Statement st = conn.createStatement();
        String sql = "DELETE FROM kue WHERE kode = '" + kode.getText() + "'";
        int row = st.executeUpdate(sql);
        JOptionPane.showMessageDialog(this, row > 0 ? "Data dihapus." : "Kode tidak ditemukan.");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage());
    }
}

}