package tokokuegui;
import java.awt.BorderLayout;
import javax.swing.JButton; import javax.swing.JLabel; import javax.swing.JPanel; import javax.swing.JTextField; import javax.swing.JOptionPane; import java.awt.GridLayout; import java.awt.event.ActionEvent; import java.awt.event.ActionListener; import java.sql.Connection; import java.sql.Statement;

public class EditPanel extends JPanel { private JTextField kode, stok;

public EditPanel() {
    setLayout(new BorderLayout());
    setLayout(new GridLayout(4, 2, 5, 5));
    add(new JLabel("Kode Kue")); kode = new JTextField(); add(kode);
    add(new JLabel("Stok Baru")); stok = new JTextField(); add(stok);

    JButton ubah = new JButton("Ubah");
    ubah.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            ubahStok();
        }
    });
    add(ubah);
    add(ubah, BorderLayout.SOUTH);
}

private void ubahStok() {
    try {
        Connection conn = KoneksiDB.getConnection();
        Statement st = conn.createStatement();
        String sql = "UPDATE kue SET stok = " + Integer.parseInt(stok.getText()) +
                     " WHERE kode = '" + kode.getText() + "'";
        int row = st.executeUpdate(sql);
        JOptionPane.showMessageDialog(this, row > 0 ? "Stok diubah." : "Kode tidak ditemukan.");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage());
    }
}
}
