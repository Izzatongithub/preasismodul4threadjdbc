package preAsisModul4ThreadJDBC29.src;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class HalamanKatalog extends JPanel implements ActionListener {

    private Main frame;

    GridLayout layoutUtama = new GridLayout(3, 1);
    GridLayout layoutAtas = new GridLayout();
    GridLayout layoutKartu = new GridLayout(1, 2);
    GridLayout layoutCompany = new GridLayout();
    GridLayout layoutEcommerce = new GridLayout();
    FlowLayout layoutBawah = new FlowLayout(FlowLayout.CENTER);

    JPanel panelAtas = new JPanel();
    JPanel panelKartu = new JPanel();
    JPanel panelBawah = new JPanel();
    JPanel kartuCompany = new JPanel();
    JPanel kartuEcommerce = new JPanel();
    
    ImageIcon iconLogo = new ImageIcon();
    ImageIcon iconCompany = new ImageIcon();
    ImageIcon iconEcommerce = new ImageIcon();

    JLabel labelLogo = new JLabel();
    JLabel labelJudul = new JLabel();

    JLabel gambarCompany = new JLabel();
    JLabel gambarEcommerce = new JLabel();

    JLabel namaCompany = new JLabel();
    JLabel namaEcommerce = new JLabel();

    JButton tombolPesan = new JButton();

    HalamanKatalog(Main frame){
        this.frame = frame;

        this.setLayout(layoutUtama);

        //panel atas
        panelAtas.setLayout(layoutAtas);
        panelAtas.setBackground(Color.red);

        labelJudul.setText("Katalog Layanan");
        labelJudul.setHorizontalAlignment(JLabel.CENTER);
        panelAtas.add(labelJudul);

        this.add(panelAtas);

        //panel kartu
        panelKartu.setLayout(layoutKartu);
        panelKartu.setBackground(Color.GRAY);

        //kartu company
        namaCompany.setText("Nama Company");
        kartuCompany.add(namaCompany);
        kartuCompany.setBackground(Color.ORANGE);
        panelKartu.add(kartuCompany);
        
        namaEcommerce.setText("Ecommerce");
        kartuEcommerce.add(namaEcommerce);
        kartuEcommerce.setBackground(Color.PINK);
        panelKartu.add(kartuEcommerce);

        add(panelKartu);
        // add(kartuCompany);

        //panel bawah
        panelBawah.setLayout(layoutBawah);

        tombolPesan.setText("Pesan Sekarang");
        tombolPesan.addActionListener(e -> frame.bukaFormPesanan());
        panelBawah.add(tombolPesan);
        add(panelBawah);
    }

    @Override 
    public void actionPerformed(ActionEvent e){
        
    }
}
