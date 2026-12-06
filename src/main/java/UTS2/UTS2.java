package UTS2;
import java.util.Scanner;
public class UTS2A{
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {// tambahkan psvm
        int pilihan, i = 0, putar = 0;// pilihan = menu, i = jumlah pengeluaran tersimpan, putar = penanda sudah ada pengeluaran
        //kategori usia, dan N untuk jumlah data
        double uangMasuk = 0, total = 0;// uangMasuk = pemasukan bulanan, total = saldo sisa (boleh minus)
        //bertipe double untuk menyimpan data usia, jumlah data, jumlah kuadrat, rata-rata, variansi, dan deviasi standar
        int batas = 100; // kapasitas maksimum data pengeluaran
        double[] uangKeluar;
        int[] uangKeluarKategori;

        uangKeluar = new double[batas];
        uangKeluarKategori = new int[batas];
        System.out.println("Halo");
        System.out.println("MENU");// tampilkan judul menu
        do {// lakukan perintah menu minimal sekali lalu cek kondisi while
            System.out.println(
                    "1. Masukkan Pemasukan Bulanan anda\n"
                    + "2. Masukkan Pengeluaran Anda\n"
                    + "3. Riwayat Pengeluaran\n"
                    + "4. Sisa Uang \n"
                    + "5. Hapus Pengeluaran terakhir \n"
                    + "6. Total Pengeluaran\n"
                    + "7. Total Pengeluaran per Kategori\n"
                    + "0. Keluar");// tampilkan seluruh pilihan menu

            System.out.print("Pilih menu: ");// tampilkan perintah untuk meminta pilihan user
            pilihan = input.nextInt();// masukkan pilihan user ke variabel pilihan dengan tipe integer

            switch (pilihan) {
                case 1:// masukkan uang bulanan                    
                    
                    uangMasuk = Pemasukan();
                    total = uangMasuk; // saldo awal sama dengan pemasukan
                    for (int j = 0; j <i; j++) { // kurangi dengan semua pengeluaran yang sudah tersimpan (jika ada
                        total = total - uangKeluar[j];
                    }
                    // putar = 1 jika sudah ada pengeluaran, 0 jika belum
                    if ( i > 0) {
                        putar = 1;
                    }else{ 
                        putar = 0;
                    }
                    break;

                case 2:// masukkan pengeluaran

                    if (uangMasuk <= 0) {// jika jumlah data belum dimasukkan
                        System.out.println("Masukkan data terlebih dahulu");
                        System.out.println();// tampilkan pesan untuk meminta user memasukkan data terlebih dahulu
                    } else if (i >= batas) {
                        //Mengecek  jika array sudah penuh, tidak boleh menyimpan lagi
                         System.out.println("Data pengeluaran sudah penuh");
                    }else {
                        //Menampung pada variabel sementaraa, belum masuk array
                        //Sehingga bisa dibatalkan jika pengguna memilih kembali
                        double pengeluaranBaru = Pengeluaran();
                        int kategoriBaru = PengeluaranKategori();
                        
                        if (kategoriBaru == 0) { //Memilih 0 berarti kembali, tidak ada  yang disimpan
                            System.out.println("Dibatalkan, pengeluaran tidak disimpan");
                            System.out.println();                       
                    } else {// jika data sudah tersedia, dan valid
                        uangKeluar[i] = pengeluaranBaru;
                        uangKeluarKategori[i] = kategoriBaru;
                        
                        if (putar == 0) {
                            total = uangMasuk - uangKeluar[i];
                            putar++;
                        } else {
                            total = total - uangKeluar[i];
                            
                        }
                        i++;
                       }
                    }
                    break;

                case 3:// tampilkan riwayat
                    System.out.println("===".repeat(30));
                    System.out.println(" Tabel Riwayat Pengeluaran");
                    System.out.println("===".repeat(30));
                    if (uangMasuk <= 0) {// jika jumlah data belum dimasukkan
                        System.out.println("Masukkan data terlebih dahulu");
                        System.out.println();// tampilkan pesan untuk meminta user memasukkan data terlebih dahulu
                    } else {// jika data sudah tersedia
                        for (int j = 0; j < i; j++) {
                            riwayatPengeluaran(uangKeluar[j], uangKeluarKategori[j], j);
                        }

                       
                    } break;

                case 4:// tampilkan sisa
                    if (uangMasuk <= 0) {// jika jumlah data belum dimasukkan
                        System.out.println("Masukkan data terlebih dahulu");
                        System.out.println();// tampilkan pesan untuk meminta user memasukkan data terlebih dahulu
                    } else {// jika data sudah tersedia

                        sisaPengeluaran(total);
                        
                    }
                    break;
               case 5:
                    // Mengecek apakah uang bulanan sudah dimasukkan
                   if (uangMasuk <= 0) {
                       System.out.println("Uang bulanan belum dimasukkan");
                       System.out.println ();
                    }else if (i == 0) {  // Mengecek apakah ada pengeluaran yang bisa dihapus
                       System.out.println("Belum ada pengeluaran");
                    }else { // Memanggil method untuk mengambil nominal pengeluaran terakhir
                       total = total + hapusPengeluaranTerakhir(uangKeluar, i); // Nominal yang diambil ditambahkan kembali ke saldo
                       i--; // Mengurangi jumlah data pengeluaran sebanyak satu
                       if (i == 0) { //tidak ada pengeluaran tersisa
                           putar = 0;
                       }
                    }
                    break;
                case 0:
                    System.out.println("Terima kasih");
                    break;
                    
                case 6:
                    if (uangMasuk <= 0) {// jika jumlah data belum dimasukkan
                        System.out.println("Masukkan data terlebih dahulu");
                        System.out.println();// tampilkan pesan untuk meminta user memasukkan data terlebih dahulu
                    }else{
                    double sisaPengeluaran = 0;
                    for (int j = 0; j < i; j++) {
                         sisaPengeluaran = uangKeluar[j] + sisaPengeluaran;
                        
                    }
                    
                    
                    totalPengeluaran(sisaPengeluaran);}
                    break;
                    
                    case 7:
    if (uangMasuk <= 0) {
        System.out.println("Masukkan data terlebih dahulu");
    } else if (i == 0) {
        System.out.println("Belum ada pengeluaran");
    } else {
        totalPengeluaranPerKategori(uangKeluar, uangKeluarKategori, i);
    }
    break;
            }
            
            
            
            
            if (pilihan > 7 || pilihan < 0) {// jika pilihan lebih dari 5 atau kurang dari 1
                System.out.println("Berikan pilihan anda dengan benar");// tampilkan pesan bahwa pilihan menu tidak valid
            }

        } while (pilihan != 0 );// ulangi menu selama pilihan tidak sama dengan 5
    }

    static double Pemasukan() {

        double uangMasuk = 0;// atur kembali jumlahData menjadi 0 agar perhitungan dimulai dari awal       

        do {// lakukan perintah ini minimal sekali lalu cek kondisi while
            System.out.print("Masukkan uang bulanan anda terima : ");// tampilkan perintah untuk meminta jumlah data
            uangMasuk = input.nextDouble();// masukkan jumlah data dari user ke variabel N dengan tipe integer
            if (uangMasuk <= 0) {
                System.out.println("Angka yang diberikkan tidak boleh bernilai 0 atau negatif!!");
                System.out.println("===".repeat(30));
                System.out.println("");
            }
        } while (uangMasuk <= 0);// jika N kurang dari atau sama dengan 0 maka ulangi input jumlah data

        return uangMasuk;
    }

    static double Pengeluaran() {

        double uangKeluar;
        do { 
            System.out.print("Masukkan Pengeluaran anda:");
            uangKeluar = input.nextDouble();
            input.nextLine();
            if (uangKeluar <=0 ){
                System.out.println("Angka yang diberikan tidak boleh bernilai 0 atau negatif!!");
                System.out.println("===".repeat(30));
                System.out.println("");
                System.out.println("");
            }
        } while (uangKeluar <= 0);
        System.out.println("Enter untuk Melanjutkan...");
        input.nextLine();
        
        
        return uangKeluar;

    }

    static int PengeluaranKategori() {
        int kategori;
        do{
            System.out.println("Kategori Pengeluaran");
            System.out.println("1. Transportasi  2. Makan  3. Utilitas  4. Lain-lain");
            System.out.println("===".repeat(30));
            System.out.print("Masukkan Kategori Pengeluaran anda:");
            kategori = input.nextInt();
            if ( kategori < 0 || kategori > 4 ){
                System.out.println("Masukkan angka yang valid !!");
                System.out.println("===".repeat(30));
                System.out.println("");
            }
        }while( kategori <0 || kategori > 4 );
        System.out.println("Enter untuk Melanjutkan...");
        input.nextLine();
        

        return kategori;
    }

    static void riwayatPengeluaran(double uangKeluar, int uangKeluarKategori, int n) {
        
        System.out.print("Uang Keluar ke " + (n + 1) + " adalah :" + uangKeluar);
        System.out.print(" dengan Kategori : ");

        switch (uangKeluarKategori) {
            case 1:
                System.out.println("Transportasi");
                break;
            case 2:
                System.out.println("Makan");
                break;
            case 3:
                System.out.println("Utilitas");
                break;
            default:
                System.out.println("Lain lain ");
        }
        System.out.println("Enter untuk Melanjutkan...");
        input.nextLine();
        System.out.println();
        System.out.println();
    }

    static void sisaPengeluaran(double total) {
        System.out.println("Sisa uang anda setelah pengeluaran adalah :" + total);
        if (total < 0) {
            System.out.println("PERINGATAN: pengeluaran melebihi uang bulanan sebesar " + (-total));
        }
        System.out.println("Enter untuk Melanjutkan...");
        input.nextLine();
        System.out.println();
    }

     // Method untuk mengambil nominal pengeluaran terakhir
    static double hapusPengeluaranTerakhir(double[] uangKeluar, int i) {
         // Menampilkan pesan bahwa pengeluaran berhasil dihapus
        System.out.println("Pengeluaran berhasil dihapus");
         // Mengambil nominal pengeluaran terakhir dan mengirimkannya kembali
        return uangKeluar[i - 1];
    }

    static void totalPengeluaran( double totalPengeluaran)
    {
        System.out.println("===".repeat(30));
        System.out.print("Total Pengeluaran Anda Adalah \t");System.out.println(totalPengeluaran);
        System.out.println("===".repeat(30));
        System.out.println("");
      
        System.out.println("Enter untuk Melanjutkan...");
        input.nextLine();
    
    }
    
    static void  totalPengeluaranPerKategori(double[] uangKeluar, int[] uangKeluarKategori,int n) {
        double Transportasi=0,Makan=0,Utilitas=0,Lainlain=0;
            
            for (int i = 0; i < n; i++)  { 
                switch (uangKeluarKategori[i]) {
            case 1:
                 Transportasi += uangKeluar[i];
                break;
            case 2:
                Makan += uangKeluar[i];
                break;
                
            case 3:
                Utilitas += uangKeluar[i];
                break;
                             
            default: Lainlain += uangKeluar[i];break;
                
        }}
                System.out.println("Pengeluaran untuk Transprotasi anda adalah : "+Transportasi);
                System.out.println("Pengeluaran untuk Makan anda adalah : "+Makan);
                System.out.println("Pengeluaran untuk Utilitas anda adalah : "+Utilitas);
                 System.out.println("Pengeluaran untuk Lain lain anda adalah : "+Lainlain);
    }
    
    
    
    
   
}
