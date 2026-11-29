package preAsisModul4ThreadJDBC29.src;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import preAsisModul4ThreadJDBC.dao.TransaksiDao;
import preAsisModul4ThreadJDBC.model.TransaksiModel;

public class HalamanFormPesanan extends JPanel {
    private Main frame;
    
    GridLayout layoutUtama = new GridLayout(6, 1);
    FlowLayout layoutJudul = new FlowLayout();
    GridLayout layoutInfo = new GridLayout(2, 1, 0, 5);
    GridLayout layoutLayanan = new GridLayout();
    GridLayout layoutTotal = new GridLayout(2, 2);
    FlowLayout layoutTombol = new FlowLayout();

    JPanel panelJudul = new JPanel();
    JPanel panelInformasi = new JPanel();
    JPanel panelLayanan = new JPanel();
    JPanel panelTotal = new JPanel();
    JPanel panelTombol = new JPanel();

    ImageIcon iconSukses = new ImageIcon();

    JLabel labelJudul = new JLabel("Form Pesanan", SwingConstants.CENTER);
    JLabel labelLayanan = new JLabel("Layanan Website: ");
    JLabel labelNamaLayanan = new JLabel("Website Profesional (Rp1.049.000)");
    JLabel labelTotal = new JLabel("1049000", SwingConstants.LEFT);
    JLabel labelTotalJudul = new JLabel("Total Harga: ", SwingConstants.LEADING);

    JCheckBox checkHosting = new JCheckBox("Hosting 1 Tahun (+Rp100.000)");

    JButton tombolKembali = new JButton("Kembali");
    JButton tombolTambahTransaksi = new JButton("Tambah transaksi");
    JButton tombolRefresh = new JButton("Refresh");
    JButton tombolHitung = new JButton("Hitung Total");

    int hargaWebsite = 1049000;
    int hargaHosting = 100000;

    private TransaksiDao transaksiDao = new TransaksiDao();
    private DefaultTableModel tableModel;
    private JTable tbl;

    private JLabel lblNama;
    private JTextField tfNama;

    public void tambahTransaksi(){
        
    }

    private void loadTransaksi() {
        
    }

    private void hapusTransaksi() {

    }

    private void setOperasiBerlangsung(boolean berlangsung) {
        tombolTambahTransaksi.setEnabled(!berlangsung);
        tombolRefresh.setEnabled(!berlangsung);
    }

    public void hitungTotal(){
        if (checkHosting.isSelected()) {
            int total = hargaWebsite + hargaHosting;
            if (total == 1149000) {
                labelTotal.setText("1149000");
                System.out.println(total);
            }
        }
        System.out.println(hargaWebsite);
    }

    public void resetPesanan(){
        frame.bukakatalog();
    }

    HalamanFormPesanan(Main frame){
        this.frame = frame;
        setLayout(layoutUtama);

        panelJudul.setLayout(layoutJudul);
        panelJudul.setBackground(Color.YELLOW);
        panelJudul.add(labelJudul);
        
        add(panelJudul);

        //panel informasi / form
        panelInformasi.setLayout(layoutInfo);
        panelInformasi.setBackground(Color.GRAY);
        
        lblNama = new JLabel("Nama: ");
        tfNama = new JTextField(10);
        panelInformasi.add(lblNama);
        panelInformasi.add(tfNama);
        
        panelInformasi.add(labelLayanan);
        panelInformasi.add(labelNamaLayanan);
        panelInformasi.setBorder(BorderFactory.createEmptyBorder(5, 50, 5, 50));

        add(panelInformasi);

        //panel layanan
        panelLayanan.setLayout(layoutLayanan);
        panelLayanan.add(checkHosting);
        panelLayanan.setBorder(BorderFactory.createEmptyBorder(5, 50, 5, 50));

        add(panelLayanan);

        //panel total
        panelTotal.setLayout(layoutTotal);
        panelTotal.setBackground(Color.LIGHT_GRAY);
        panelTotal.add(labelTotalJudul);
        panelTotal.add(labelTotal);
        panelTotal.setBorder(BorderFactory.createEmptyBorder(5, 50, 5, 50));
        
        add(panelTotal);
        
        //tabel transaksi
        tableModel = new DefaultTableModel(new String[]{ "ID", "Nama", "Layanan", "Total Bayar" }, 0);
        tbl = new JTable(tableModel);
        add(new JScrollPane(tbl));

        panelTombol.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));

        //tombol hitung total
        panelTombol.setLayout(layoutTombol);
        panelTombol.setBackground(Color.LIGHT_GRAY);
        
        panelTombol.add(tombolKembali);
        tombolKembali.addActionListener(e -> resetPesanan());

        panelTombol.add(tombolHitung);
        tombolHitung.addActionListener(e -> hitungTotal());
        
        panelTombol.add(tombolTambahTransaksi);
        tombolTambahTransaksi.addActionListener(e -> tambahTransaksi());

        panelTombol.add(tombolRefresh);
        tombolRefresh.addActionListener(e -> loadTransaksi());

        add(panelTombol);


    }
}
