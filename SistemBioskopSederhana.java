import java.util.Scanner;

public class Master {
    public static void main(String[] args) {
        //sistem bioskop
        Scanner age = new Scanner(System.in);
        System.out.println("Berapa jumlah tiket yang ingin di beli : ");
        int jumlah = age.nextInt();

        int [] usia = new int [jumlah];
        int totalBayar = 0;
        String[]namaPenonton = new String[jumlah];
        

        for(int l=0;l<jumlah;l++){
            System.out.println("Masukkan usia penonton ke-" + (l+1) + ": ");
            usia[l] = age.nextInt();
            System.out.println("Nama penonton ke-"+(l+1)+": ");
            namaPenonton[l] = age.next();
            if (usia[l] <17){
                totalBayar += 3500;
            } else{
                totalBayar+=50000;
            }
        }
        // cari usia tertinggi
        String namaTertua ="";
        int usiaTertua =0;
        for (int k=0; k<usia.length;k++){
            if (usia[k]>usiaTertua){
                usiaTertua=usia[k];
                namaTertua=namaPenonton[k];
            }
        }
        
        System.out.println("\n--- HASIL ---");
        System.out.println("Total bayar Rp"+totalBayar);
        System.out.println("Usia tertua : "+usiaTertua+" Tahun, adalah "+namaTertua);
    }
}
