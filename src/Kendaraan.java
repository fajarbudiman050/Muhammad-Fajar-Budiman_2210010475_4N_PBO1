public class Kendaraan {

    protected String merk;
    protected String platNomor;

    public Kendaraan(String merk, String platNomor){
        this.merk = merk;
        this.platNomor = platNomor;
    }

    public void tampilInfo(){
        System.out.println("Merk : " + merk);
        System.out.println("Plat : " + platNomor);
    }
}