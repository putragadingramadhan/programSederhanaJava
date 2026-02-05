//import java.io.ByteArrayInputStream;
import java.util.Scanner;
public class Mynoted{//panggil file
    public static void main(String[]args){//untuk run
        System.out.println("Hallo world");
        //variabel
        //no -> var name;, yes var name = ""; 
        var berat = 0.00;
        final float age = 30; 
        System.err.println(age);
        //tipe data

        /*
        ========
        Tipe data bulat
        ========
        */
        byte nik = 123;//kek int, tapi hanya terdiri dari max 3 angka saja
        System.out.println("Ini adalah tipe data byte, dan maksimal "+(nik)+ "angka saja");
        // short
        short stokGudang = 5000;//max 5 angka
        System.out.println("Ini adalah tipe data short, stok gudang "+(stokGudang)+ "tipe data ini maks 16-bit(5 angka)");
        //int
        int saldoBank = 1234567891;
        System.out.println("Ini adalah tipe data integer, saldo bank "+(saldoBank)+ "maks 10 angka atau 32-bit");
        int biner = 0b0101;//binary
        int hexa = 0xFFFF;//hexaDecimal
        //long
        long pendudukDunia = 8_000_000_000L;
        System.out.println("Ini adalah tipe data long, penduduk dunia "+(pendudukDunia)+ "maks 64-bit");
        
        /*
        ========
        Tipe data desimal
        ========
        */
        float berat_badan = 89.09f;
        System.out.println("Ini tipe data float dapat menyimpan 6-7 angka d belakang coma, berat badan "+(berat_badan));
        double harga_dolar = 15750.85;
        System.out.println("Double dapat menyimpan 15-16 angka d balakang coma, harga dolar "+(harga_dolar));
        /*==============
        Casting tipe data number
        =============== */
        // 1. Widening Casting (otomatis) : byte-> short-> int-> long-> float-> double
        byte iniByte = 10;
        short iniShort = iniByte;
        int iniInt = iniShort;
        long iniLong = iniInt;
        float iniFloat = iniLong;
        double iniDouble = iniFloat;//akan di konversi otomatis

        // 2. Narrowing Casting (manual) : double-> float-> -> long-> int-> char-> short->byte
        double iniDouble2 = 10.00;
        float iniFloat2 = (float) iniDouble2;
        long iniLong2 = (long) iniFloat2;
        int iniInt2 = (int) iniLong2;
        short iniShort2 = (short)iniInt2;
        byte iniByte2 = (byte) iniShort2;//Casting manual
        //when you want to casting with Narrowing Casting, remember in java have a Number overflow
        
        /*
        ========
        Tipe data kalimat
        ========
        */
       char nilai = 'A';
       System.out.println("char hanya bisa menampung 1 huruf/simbol, grade nilai "+(nilai));
       String nama_temen = "putra gading ramadhan";//tanda petik harus dua
        System.out.println("Ini string, nama teman aku "+(nama_temen));

        // string
        String nama = "Putra gading ramadhan";
        System.out.println(nama);
        /*
        ========
        Tipe data boolean
        ========
        */
        boolean isLogin = true;
        boolean sudahNikah = false;
        boolean x = isLogin && sudahNikah;
        System.out.println(x);
        System.out.println("ini boolean, aku naik kelas "+(isLogin));
        /*
        ========
        Tipe data bukan primitif
        ========
        */
        Byte v = null;
        Short s = null;
        Integer i = null;
        Long l = null;
        Float f = null;
        Double d = null;
        Character c = null;//char
        Boolean b = null;
        //casting
        int ikan = 30;
        Integer IKAN = ikan;//dari tipe data yang sama
        short shortAge = IKAN.shortValue();//ketipe data berbeda
        System.err.println(shortAge);
        /*
        ========
        tipe data Array
        ========
        */
        String[] arrayString;//tipe dataa
        arrayString = new String[3];//jumlah index
        //masukkan data
        arrayString[0] = "Putra";
        arrayString[1] = "Gading";
        arrayString[2] = "Ramadhan";
        System.out.println(arrayString[0]);
        
        int[]arrayint = new int[]{
           10,90,80,67,29 // masukkan data secara langsung
        };
        long[] arraylong ={
            10,90,80,67,39
        };
        System.out.println(arraylong);
        
        //array di dalam array
        String [][] members = {
            {"Putra","Gading","Ramadhan"},
            {"Budi","Nugroho"},
            {"Joko","Widodo"},
        };
        String[]member1 = members[2];//index array awal
        System.out.println(member1[0]);
        
        System.out.println(members[1][0]);//index 1 untuk {}, index ke-2 untuk data didalam{}
        System.out.println(members[2][1]);

        // array dengan tipe data Objeck (bisa dimasukkan banyak jenis tipe data)
        Object [] Biodata = {"Putra",25, true, 184.02};
        // jika ingin mengambil data di index, perlu melakukan casting terlebih dahulu
        String Xingming = (String) Biodata[0];
        int Nianling = (int) Biodata[1];
        System.out.println("Nama : " + Xingming);
        System.out.println("Umur : "+ Nianling);

        /*
        ========
        Operasi Matematika (+,-,*,/,%)
        ========
        */
        int op = 100;
        int w = 10;
        System.out.println(op+w);
        System.out.println(op-w);
        System.out.println(op*w);
        System.out.println(op/w);
        System.out.println(op%w);
        
        //Augmented Assignment(+=,-=,*=,/=,%=)
        System.out.println(op+=10);
        System.out.println(op-=10);
        System.out.println(op/=10);
        System.out.println(op*=10);
        System.out.println(op%=10);

        //Unary Operator(++(a=a+1),--(a = a+1),-(negative),+(positive),!(bool))
        int unary = +100;
        int eee = + 10;
        unary++;
        System.out.println(unary);
        eee--;
        System.out.println(eee);
        System.out.println(!true);

        //Operator perbandingan (>,<,>=,<=,==,!=)
        int q = 100;
        int wow = 100;
        System.out.printf("%d > %d = %b%n",q,wow,q>wow);
        System.out.printf("%d < %d = %b%n",q,wow,q<wow);
        System.out.printf("%d >= %d = %b%n",q,wow,q>=wow);
        System.out.printf("%d <= %d = %b%n",q,wow,q<=wow);
        System.out.printf("%d == %d = %b%n",q,wow,q==wow);
        System.out.printf("%d != %d = %b%n",q,wow,q!=wow);

        //Operasi Boolean (&&(and),||(or),!(kebalikan))
        var absen = 70;
        var nilaiAkhir = 80;

        var lulusAbsen = absen >=75;
        var lulusAkhir = nilaiAkhir >=75;

        var lulus = lulusAbsen && lulusAkhir;
        System.out.println(lulus);

        /*
        ========
        Expression, Stetement & Block
        ========
        */
       //Expression adalah konstruksi dari variabel, operator, dan pemanggilan method yang mengevaluasi menjadi sebuah single value
       //Expression adalah core component dari statement
        int VALUE;//expression
        VALUE = 10;
        System.out.println(VALUE=100);//statement
        // Statement, bisa dibilang adalah kalimat lengkap dalam bahasa
        // sebuah statement berisikan execution komplit, biasanya diakhiri dengan titik koma
        // beberapa jenis statement
        // assigment statement
        double aValue = 8933.234;
        //increment statement
        aValue ++;
        //method invocation statement
        System.out.println("Hello world");
        //Object creation satatement
        //Date date = new Date(); //pembuatan object baru
        
        //Block adalah kumpulan statement yang terdiri dari nol atau lebih statement
        //Block diawali dan diakhiri dengan kurung kurawal {}
        {
            System.out.println("Hello world 1");
            System.out.println("Hello world 2");
        }

        /*
        ========
        if, else, else if statement
        ========
        */
        int umur = 19;
        if (umur <18){
            System.out.println("Anak-anak");
        }else if(umur == 18){
            System.out.println("Remaja");
        }else{
            System.out.println("Dewasa");
        }
        var Biaoji = 70;
        var Dianming = 90;
        if(Biaoji >= 75 && Dianming >= 75){
            System.out.println("Anda Lulus");
        }else{
            System.out.println("Belum lulus");
        }
        /*
        ========
        Switch statement //if versi sederhana, kondisi switch hanya menggunakan ==
        ========
        */
        var BIAOJI = 'A';
        switch(BIAOJI) {
            case 'A':
                System.out.println("Anda lulus dengan baik");
                break;
            case 'B':
            case 'C':
                System.out.println("Lulus cukup baik");
                break;
            case 'D':
                System.out.println("Tidak lulus");
            default://mirip else
                System.out.println("Anda mungkin salah jurusan");
                break;
        }

        //switch lamda
        switch (BIAOJI) {
            case 'A' -> System.out.println("Wow, anda lulus dengan baik");
            case 'B','C' -> System.out.println("Anda lulus");
            case 'D' -> System.out.println("Tidak lulus");
            default -> System.out.println("Mungkin anda salah jurusan");
        }

        //switch dengan yield
        var NILAI = 'B';
        String ucapan = switch(NILAI){
            case 'A': yield "Wow anda lulus dengan baik";
            case 'B','C': yield "Anda lulus";
            case 'D':
                yield "Tidak lulus";
            default:
                yield "Mungkin anda salah jurusan";
        };
        System.out.println(ucapan);

        /*
        ========
        Ternary operator (mirip if)
        ========
        */
        // Ternary operator adalah operator sederhana dari if statement
        // Ternary perator terdiri dari kondisi yang dievaluasi, jika menghasilkan trus, maka nilai pertama di ambil, jika false, nilai kedua diambil
        String UCAPAN = Biaoji >= 75 ? "Selamat anda lulus" : "Anda belum lulus";
        System.out.println(UCAPAN);

        /*
        ========
        for loop
        ========
        */
        for (int z = 0; z <=5;z++){
            System.out.println("Angka ke- "+z); // seperti for i in range di python
        }
        // for(;;){
        //     System.out.println("Perulangan"); // akan print terus
        //     break;//kita kasih break
        // }

        /*
        ========
        while loop
        ========
        */
        var counter = 1;
        while(counter <=10){
            System.out.println("Perulangan ke-" + counter);
            counter +=1;
            }
        /*
        ========
        do while loop 
        ========
        */
       // mirip dengan while, perbedaannya  pada pengecekan kondisi
       // Pengecekan kondisi di while loop dilakukan di awal sebelum perulangan dilakukan, sedangkan di di while loop dilakukan setelah perulangan dilakukan
        // Oleh karena itu dalam do while loop, minimal pasti sekali perulangan dilakukan walaupun kondisi tdak bernilai true
        var do_loop = 100;
        do {
            System.out.println("Do while ke-"+do_loop);
            do_loop ++;
        }while(do_loop <=10);

        /*
        ========
        break (berhenti) & continue (menghentikan perulangan saat ini, lalu dilanjutkan ke next loop) keyword
        ========
        */
        var stop = 1;
        while(true){
            System.out.println("Perulangan ke-"+stop);
            stop ++;
            if (stop >= 15){
                break;
            }
        }
        for (int u = 1; u<=100;u++){
            if(u %2==0){
                continue;
            }
            System.out.println("Perulangan ganjil-"+u);
        }

        /*
        ========
        for Each  //untuk akses array
        ========
        */
        //for biasa
        String[]biasa ={
            "Putra","Gading","Ramadhan",
            "Programer","Sukses","Aamiin"
        };
        for (int G =0; G<biasa.length;G++){
            System.out.println(biasa[G]);
        }

        System.out.println("FOR EACH");
        //for each
        for(var value : biasa){
            System.out.println(value);
        }

        /*
        ========
        panggil method/function
        ========
        */
        sayHelloWorld();
        sayName("Putra Gading Ramadhan", 18);
        totalSUM(17, 90);

        //tanpa variabel argument
        int []nile = {80,50,50,50,80};
        sayCongcrats("Eko", nile);

        //dengan variabel argument, tidak perlu membuat array
        saySelamat("Putra", 80,90,79,89);

        //method overloading
        sayHello();
        sayHello("Gading");
        sayHello("Putra","Gading");

        // rekursive method
        System.out.println(factorial(5));




        //like input in python
        Scanner baca = new Scanner(System.in);//make an objeck scanner
        
        System.out.println("Masukkan umur kamu : ");
        int UMUR = baca.nextInt(); //membaca teks
        baca.close();//tutup
        if(UMUR<18){
            System.out.println("Anak-anak");
        }else if(UMUR <=20){
            System.out.println("Remaja");
        }else if(UMUR >20){
            System.out.println("Dewasa");
        }
    }//run | debug


        /*
        ========
        method/function
        ========
        */
        static void sayHelloWorld(){
            System.out.println("Hello world 1");
            System.out.println("Hello world 2");
            System.out.println("Hello world 3");
        }

        static void sayName (String fullName, int AGE){
            System.out.println("Hallo nama aku " + fullName+", usia aku"+ AGE);
        }

        //method return value

        static int totalSUM(int VaLue1, int VaLue2){
            var total = VaLue1+VaLue2;
            return total;
        }

        //method variabel argument
        //tanpa variabel argument, kita perlu membuat array dulu
        static void sayCongcrats(String NAME, int[] nile){
            var sum = 0;
            for(var value : nile){
                sum += value;
            }
            var finalValue = sum/nile.length;
            if (finalValue >= 75){
                System.out.println("Selamat " + NAME + ", anda Lulus");
            }else{
                System.out.println("Selamat " + NAME + ", anda tidak Lulus");
            }
        }

        // dengan variabel argument
        static void saySelamat (String jeneng, int...NILE){
            int TOTAL= 0;
            for (var value : NILE){
                TOTAL+=value;
            }
            int finalVALUE = TOTAL/NILE.length;
            if(finalVALUE >= 75){
                System.out.println("Selamat "+jeneng+", Anda lulus");
            }else{
                System.out.println(NILE+"Anda belum lulus");
            }
        }

        //method overloading
        //adalah kemampuan method membuat method dengan nama yang sama lebih dari sekali
        // ada ketentuannya, yaitu data parameter di method tersebut harus berbeda-beda, entah tipe data yang berbeda, atau parameternya
        static void sayHello (){
            System.out.println("Hello");
        }
        static void sayHello(String stName){
            System.out.println("Hello " + stName);
        }
        static void sayHello(String FirstName, String LastName){
            System.out.println("Hello "+FirstName +" "+ LastName);
        }

        //Recursive Method, adalah kemampuan method memanggil dirinya sendiri
        // kadang memang banyak problem, yang lebih mudah diselesaikan menggunakan recursive method, contihnya c
        static int factorial(int masukanAngka) {
            var result = 1;
            for (int k = 1; k<=masukanAngka;k++){
                result*=k;
            }
            return result;
        }

        /*
        ========
        Scope (variabel local)
        ========
        */
        
        // di java, variable hanya bisa diakses di dalam area mereka dibuat. Hal ini disebut scope
        // Contoh, jika sebuah variabel dibuat didalam method, maka hanya bisa diakses di method tersebut

}