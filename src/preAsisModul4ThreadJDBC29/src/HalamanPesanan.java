package preAsisModul4ThreadJDBC29.src;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class HalamanPesanan extends JPanel {
    
    private Main frame;
    
    GridLayout layoutUtama = new GridLayout(5, 1);
    FlowLayout layoutJudul = new FlowLayout();
    GridLayout layoutInfo = new GridLayout();
    GridLayout layoutLayanan = new GridLayout();
    GridLayout layoutTotal = new GridLayout();
    GridLayout layoutTombol = new GridLayout();

    JPanel panelJudul = new JPanel();
    JPanel panelInformasi = new JPanel();
    JPanel panelLayanan = new JPanel();
    JPanel panelTotal = new JPanel();
    JPanel panelTombol = new JPanel();

    ImageIcon iconSukses = new ImageIcon();

    JLabel labelJudul = new JLabel("Detail Pesanan", SwingConstants.CENTER);
    JLabel labelLayanan = new JLabel("Layanan Website: ");
    JLabel labelNamaLayanan = new JLabel("Website Profesional (Rp1.049.000)");
    JLabel labelTotalJudul = new JLabel("Rp1.049.000", SwingConstants.RIGHT);
    JLabel labelTotal = new JLabel("Total Harga: ");

    JCheckBox checkHosting = new JCheckBox("Hosting 1 Tahun (+Rp100.000)");

    JButton tombolKembali = new JButton("Kembali");
    JButton tombolHitung = new JButton("Hitung Total");
    JButton tombolSimpan = new JButton("Simpan");

    int hargaWebsite = 1049000;
    int hargaHosting = 100000;

    public void hitungTotal(){
        if (checkHosting.isSelected()) {
            int total = hargaWebsite + hargaHosting;
            if (total == 1149000) {
                labelTotalJudul.setText("Rp1.149.000");
                System.out.println(total);
            }
        }
        System.out.println(hargaWebsite);
        labelTotalJudul.setText("Rp1.049.000");
        // checkHosting.setSelected(false);
    }

    public void simpanPesanan(){
        JOptionPane.showMessageDialog(this, "Order Sukses!", "Simpan", JOptionPane.PLAIN_MESSAGE, iconSukses);
        checkHosting.setSelected(false);
        labelTotalJudul.setText("");
        // frame.cardLayout.show(frame.panelUtama, "katalog");
        frame.bukakatalog();
    }

    public void resetPesanan(){
        // frame.cardLayout.show(frame.panelUtama, "katalog");
        frame.bukakatalog();
    }

    HalamanPesanan(Main frame){
        this.frame = frame;


        this.setLayout(layoutUtama);

        panelJudul.setLayout(layoutJudul);
        panelJudul.setBackground(Color.YELLOW);
        // labelJudul.setText("Detail Pesanan");
        panelJudul.add(labelJudul);
        
        add(panelJudul);

        //panel informasi
        panelInformasi.setLayout(layoutInfo);
        panelInformasi.setBackground(Color.GRAY);
        panelInformasi.add(labelLayanan);
        panelInformasi.add(labelNamaLayanan);

        add(panelInformasi);

        //panel layanan
        panelLayanan.setLayout(layoutLayanan);
        panelLayanan.setBackground(Color.PINK);
        panelLayanan.add(checkHosting);

        add(panelLayanan);

        //panel total
        panelTotal.setLayout(layoutTotal);
        panelTotal.setBackground(Color.LIGHT_GRAY);
        panelTotal.add(labelTotal);
        panelTotal.add(labelTotalJudul);

        add(panelTotal);

        //tombol hitung total
        panelTombol.setLayout(layoutTombol);
        panelTombol.setBackground(Color.LIGHT_GRAY);
        
        panelTombol.add(tombolKembali);
        tombolHitung.addActionListener(e -> resetPesanan());
        
        panelTombol.add(tombolHitung);
        tombolHitung.addActionListener(e -> hitungTotal());

        panelTombol.add(tombolSimpan);
        tombolSimpan.addActionListener(e -> simpanPesanan());

        add(panelTombol);


    }



}
