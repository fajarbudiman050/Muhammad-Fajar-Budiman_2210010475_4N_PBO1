import java.util.Scanner;

public class RentalMobil {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Mobil[] daftar = new Mobil[3];

        daftar[0] = new Mobil("Toyota","DA1234AA","Avanza",350000);
        daftar[1] = new Mobil("Honda","DA5678BB","Brio",300000);
        daftar[2] = new Mobil("Mitsubishi","DA9012CC","Xpander",400000);

        int pilih;

        do{

            System.out.println("\n===== RENTAL MOBIL =====");
            System.out.println("1. Lihat Mobil");
            System.out.println("2. Sewa Mobil");
            System.out.println("3. Kembalikan Mobil");
            System.out.println("4. Keluar");
            System.out.print("Pilih : ");

            try{

                pilih = input.nextInt();

                switch(pilih){

                    case 1:

                        for(int i=0;i<daftar.length;i++){

                            System.out.println("\nMobil ke-"+(i+1));
                            daftar[i].tampilInfo();

                        }

                        break;

                    case 2:

                        System.out.print("Nomor Mobil : ");
                        int s = input.nextInt()-1;

                        if(daftar[s].isTersedia()){

                            daftar[s].sewa();
                            System.out.println("Mobil berhasil disewa.");

                        }else{

                            System.out.println("Mobil sedang disewa.");

                        }

                        break;

                    case 3:

                        System.out.print("Nomor Mobil : ");
                        int k = input.nextInt()-1;

                        daftar[k].kembali();

                        System.out.println("Mobil berhasil dikembalikan.");

                        break;

                    case 4:

                        System.out.println("Terima kasih.");

                        break;

                    default:

                        System.out.println("Menu tidak tersedia.");

                }

            }catch(Exception e){

                System.out.println("Input harus berupa angka.");
                input.nextLine();
                pilih = 0;

            }

        }while(pilih!=4);

    }

}