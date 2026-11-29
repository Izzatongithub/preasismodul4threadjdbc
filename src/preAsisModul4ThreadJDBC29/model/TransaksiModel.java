package preAsisModul4ThreadJDBC29.model;

public class TransaksiModel {
    private int idTransaksi;
    private String nama;
    private String layanan;
    private int totalBayar;

    public TransaksiModel(int idTransaksi, String nama, String layanan, int totalBayar){
        this.idTransaksi = idTransaksi;
        this.nama = nama;
        this.layanan = layanan;
        this.totalBayar = totalBayar;
    }

    public int getIdTransaksi(){
        return idTransaksi;
    }

    public String getNama(){
        return nama;
    }

    public String getLayanan(){
        return layanan;
    }

    public int getTotalBayar(){
        return totalBayar;  
    }
}
