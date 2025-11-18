import java.util.Scanner;

public class latuts {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String username, pasword;

        do {
        System.out.println("Masukkan Username: ");
        username = sc.nextLine();
        System.out.println("Masukkan Password: ");
        pasword = sc.nextLine(); 
        }
        while() {
        if (username.equals("admin") && pasword.equals("1234")){
        System.out.println("login berhasil");
        } else 
         System.out.println("login gagal");
    }
        double Dasarpempro, Matdis, Sistemop, Jaringankom, Sdl;

        System.out.println("masukkan nilai dasar pemprograman ");
        Dasarpempro = sc.nextDouble();
        System.out.println("masukkan nilai matematika diskrit");
        Matdis = sc.nextDouble();
        System.out.println("masukkan nilai sistem operasi");
        Sistemop = sc.nextDouble();
        System.out.println("masukkan nilai jaringan komputer");
        Jaringankom = sc.nextDouble();
        System.out.println("masukkan nilai struktur data lanjut");
        Sdl = sc.nextDouble();
        double rataRata = (Dasarpempro + Matdis + Sistemop + Jaringankom + Sdl) / 5;
        System.out.println("Nilai rata rata= " + rataRata );

         String Predikat; 
        if ( rataRata >= 85) {
            Predikat = "A";
        } else if (rataRata >= 75 && rataRata <= 84){
            Predikat = "B";
        } else if (rataRata >= 65 && rataRata <= 74){
            Predikat = "C";
        }else {
            Predikat = "D";
        }
        System.out.println("Predikat = "+ Predikat);

        
        if (Predikat.equals("A") || Predikat.equals("B")){
            System.out.println("selamat anda lanjut seleksi");
            System.out.println("pilih matkul yang diajukan menjadi asprak");
            System.out.println("1. Dasar pemrograman");
            System.out.println("2. Matematika Diskret");
            System.out.println("3. Sistem Operasi");
            System.out.println("4. Jaringan Komputer");
            System.out.println("5. Struktur data lanjut");
            int mataKuliah = sc.nextInt();
            switch (mataKuliah) {
                case 1:
                    if (Dasarpempro >= 78){
                        System.out.println("anda lulus");
                    } else {
                        System.out.println("anda tidak lulus");
                    }
                    break;
                    
                case 2:
                    if (Matdis >= 78){
                        System.out.println("anda lulus");
                    } else {
                        System.out.println("anda tidak lulus");
                    }
                        break;
                case 3:
                    if (Sistemop >= 78){
                        System.out.println("anda lulus");
                    } else {
                        System.out.println("anda tidak lulus");
                    }
                        break;
                case 4:
                    if (Jaringankom >= 78){
                        System.out.println("anda lulus");
                    } else {
                        System.out.println("anda tidak lulus");
                    }
                        break;
                case 5:
                    if (Sdl >= 78){
                        System.out.println("anda lulus");
                    } else {
                        System.out.println("anda tidak lulus");
                        }
                        break;              
                default:
                    break;
            }
        }else{
            System.out.println("maaf anda gagal seleksi");
        }
           
            } 

        
        
        
    }
