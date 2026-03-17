import java.io.BufferedWriter;
import java.io.FileWriter;

public class Buku {
    //data field
    String daftarPenulis[];
    private int jumlahPenulis;
    private String judul;
    private String sinopsis;
    public int terjual;

    //Constructor default(tidak ada atribut)
    public Buku(){
        this.daftarPenulis = null;
        this.jumlahPenulis = 0;
        this. judul = "Tidak ditemukan";
        this.sinopsis = "Tidak ditemukan";
        this.terjual =0;
    }
    //Constructor dengan parameter
    public Buku(int jumlahPenulis, String penulis[],String judul,String sinopsis){
        this.jumlahPenulis =jumlahPenulis;
        this.judul = judul;
        this.sinopsis =sinopsis;
        this.daftarPenulis = penulis;
    }


    //Getter dan setter
    //Set judul
    public void setJudul(String judul){
        this.judul = judul;
    }
    //Set penulis
    public void setPenulis(String penulis){
        for(int i=0; i<jumlahPenulis ; i++){
            if(daftarPenulis[i]!=(null)){
                daftarPenulis[i] = penulis;
            }
        }
    }

    //Set jumlah penulis
    public void setJumlahPenulis(int jumlahPenulis){
        this.jumlahPenulis = jumlahPenulis;
    }
    //Set sinopsis
    public void setSinopsis(String sinopsis){
        this.sinopsis = sinopsis;
    }
    //Set terjual
    public void setTerjual(int terjual){
        this.terjual = terjual;
    }

    //Untuk mengambil judul
    public String getJudul(){
        return this.judul;
    }
    //Untuk mengambil jumlah penulis
    public int getJumlahPenulis(){
        return this.jumlahPenulis;
    }
    //Untuk mengambil penulis
    public String getPenulis(){
        String penulisP = "";
        for(String penulis : daftarPenulis){
            penulisP += penulis;
        }
        return penulisP;
    }
    public String getPenulis(int i){
        return this.daftarPenulis[i];
    }
    //Untuk mengambil sinopsis
    public String getSinopsis(){
        return this.sinopsis;
    }
    public int getTerjual(){
        return terjual;
    }


    //Method untuk menampilkan hanya 1 buku
    public void tampilkanBuku(){
        System.out.printf("%-10s : %s\n","Judul",this.judul);
        System.out.printf("%-10s : %s\n","Sinopsis",this.sinopsis);
        System.out.printf("%-10s : %s\n","Penulis",this.getPenulis());
    }


    
    //Method untuk menghitung royalti
    //--------
    //dengan 1 parameter
    public double hitungRoyalti(int hargaBuku){
        double royalti = 10/100.0*this.terjual*hargaBuku;
        return royalti;
    }
    //dengan 2 parameter
    public double hitungRoyalti(int hargaBuku, int persenPenjualan){
        double royalti = persenPenjualan/100.0*this.terjual*hargaBuku;
        return royalti;
    }


    //Method untuk simpan file
    //--------
    public void simpanFile(String namaFile){

        try{
            BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile,true));
            writer.write(this.getPenulis() + " ; " + this.getJumlahPenulis() + " ; " + this.getJudul() + " ; " + this.getSinopsis());
            writer.newLine();
            writer.close();
            System.out.println("Berhasil menambahkan");
        }
        catch(Exception e){
            System.out.println("Terjadi kesalahan");
        }
    }


    

}