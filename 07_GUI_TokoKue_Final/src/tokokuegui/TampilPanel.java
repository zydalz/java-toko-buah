package tokokuegui;
import javax.swing.JButton; import javax.swing.JLabel; import javax.swing.JPanel; import javax.swing.JScrollPane; import javax.swing.JTable; import javax.swing.JOptionPane; import javax.swing.table.DefaultTableModel; import java.awt.BorderLayout; import java.sql.Connection; import java.sql.ResultSet; import java.sql.Statement;

public class TampilPanel extends JPanel { private JTable tabel; private DefaultTableModel model;

public TampilPanel() {
    setLayout(new BorderLayout());
    model = new DefaultTableModel(new String[]{"Kode", "Nama", "Harga", "Stok"}, 0);
    tabel = new JTable(model);
    add(new JScrollPane(tabel), BorderLayout.CENTER);
    muatData();
}

public void muatData() {
    try {
        model.setRowCount(0);
        Connection conn = KoneksiDB.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM kue");
        while (rs.next()) {
            model.addRow(new Object[]{rs.getString(1), rs.getString(2), rs.getDouble(3), rs.getInt(4)});
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal menampilkan: " + e.getMessage());
    }
}

}
