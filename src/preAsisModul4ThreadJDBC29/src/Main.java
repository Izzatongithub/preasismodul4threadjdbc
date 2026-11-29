package preAsisModul4ThreadJDBC29.src;

import java.awt.CardLayout;
import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import preAsisModul4ThreadJDBC29.config.db;

public class Main extends JFrame {

    CardLayout cardLayout;
    JPanel panelUtama;
    HalamanKatalog halamanKatalog;
    HalamanPesanan halamanPesanan;
    HalamanFormPesanan halamanFormPesanan;

    public Main() {
        cardLayout = new CardLayout();
        panelUtama = new JPanel();
        panelUtama.setLayout(cardLayout);

        halamanKatalog = new HalamanKatalog(this);
        halamanPesanan = new HalamanPesanan(this);
        halamanFormPesanan = new HalamanFormPesanan(this);

        panelUtama.add(halamanKatalog, "katalog");
        panelUtama.add(halamanFormPesanan, "formPesanan");
        panelUtama.add(halamanPesanan, "pesanan");

        setTitle("DNE DEVS");
        setSize(520, 350);
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        add(panelUtama);
    }

    public void bukakatalog() {
        cardLayout.show(panelUtama, "katalog");
    }
    public void bukaFormPesanan() {
        cardLayout.show(panelUtama, "formPesanan");
    }

    public void bukaPesanan(){
        cardLayout.show(panelUtama, "pesanan");
    }

    public static void main(String[] args) throws SQLException {
        Main aplikasi;
        aplikasi = new Main();
        SwingUtilities.invokeLater(() -> 
            aplikasi.setVisible(true)
        );
        db.getConnection();
    }
}     


