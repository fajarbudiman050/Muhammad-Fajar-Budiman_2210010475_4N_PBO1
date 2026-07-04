public class Mobil extends Kendaraan{

    private String namaMobil;
    private int hargaSewa;
    private boolean tersedia;

    public Mobil(String merk, String platNomor,
                 String namaMobil,
                 int hargaSewa){

        super(merk, platNomor);

        this.namaMobil = namaMobil;
        this.hargaSewa = hargaSewa;
        tersedia = true;
    }

    // Mutator
    public void setHargaSewa(int harga){
        hargaSewa = harga;
    }

    // Accessor
    public String getNamaMobil(){
        return namaMobil;
    }

    public boolean isTersedia(){
        return tersedia;
    }

    public void sewa(){
        tersedia = false;
    }

    public void kembali(){
        tersedia = true;
    }

    // Polymorphism
    @Override
    public void tampilInfo(){

        super.tampilInfo();

        System.out.println("Mobil : " + namaMobil);
        System.out.println("Harga : Rp." + hargaSewa);

        if(tersedia){
            System.out.println("Status : Tersedia");
        }else{
            System.out.println("Status : Disewa");
        }
    }
}