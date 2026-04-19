package tokokuegui;
import java.awt.BorderLayout;
import java.awt.Color;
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

public class TambahPanel extends JPanel { private JTextField kode, nama, harga, stok;

public TambahPanel() {
    setLayout(new BorderLayout());
    setLayout(new GridLayout(6, 2, 5, 5));
    add(new JLabel("Kode Kue")); kode = new JTextField(); add(kode);
    add(new JLabel("Nama Kue")); nama = new JTextField(); add(nama);
    add(new JLabel("Harga (Rp)")); harga = new JTextField(); add(harga);
    add(new JLabel("Stok")); stok = new JTextField(); add(stok);

    JButton simpan = new JButton("Simpan");
    simpan.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            simpanData();
        }
    });
    add(simpan);
    add(simpan, BorderLayout.CENTER);
}

private void simpanData() {
    try {
        Connection conn = KoneksiDB.getConnection();
        Statement st = conn.createStatement();
        String sql = "INSERT INTO kue VALUES ('" + kode.getText() + "', '" + nama.getText() + "', "
                   + Double.parseDouble(harga.getText()) + ", " + Integer.parseInt(stok.getText()) + ")";
        st.executeUpdate(sql);
        JOptionPane.showMessageDialog(this, "Kue berhasil ditambahkan.");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage());
    }
}

}

