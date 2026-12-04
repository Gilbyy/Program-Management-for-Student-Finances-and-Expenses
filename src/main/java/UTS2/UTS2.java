package UTS2;

import java.util.Scanner;

public class UTS2 {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {// tambahkan psvm
        int pilihan, i = 0, putar = 0;// tambahkan variabel pilihan untuk menu, a sampai e untuk menghitung 
        //kategori usia, dan N untuk jumlah data
        double uangMasuk = 0, total = 0;// tambahkan variabel
        //bertipe double untuk menyimpan data usia, jumlah data, jumlah kuadrat, rata-rata, variansi, dan deviasi standar
        int batas = 100;
        double[] uangKeluar;
        int[] uangKeluarKategori;

        uangKeluar = new double[batas];
        uangKeluarKategori = new int[batas];
        System.out.println("Halo");
        System.out.println("MENU");// tampilkan judul menu
        do {// lakukan perintah menu minimal sekali lalu cek kondisi while
            System.out.println(
                    "1. Memasukkan Pemasukan Bulanan anda\n"
                    + "2. Masukkan Pengeluaran Anda\n"
                    + "3. Riwayat Pengeluaran per Kategori\n"
                    + "4. Sisa Pengeluaran \n"
                    + "5. Hapus Pengeluaran terakhir \n"
                    + "6. Keluar");// tampilkan seluruh pilihan menu

            System.out.print("Pilih menu: ");// tampilkan perintah untuk meminta pilihan user
            pilihan = input.nextInt();// masukkan pilihan user ke variabel pilihan dengan tipe integer

            switch (pilihan) {
                case 1:// masukkan uang bulanan
                    uangMasuk = Pemasukan();
                    break;

                case 2:// masukkan pengeluaran

                    if (uangMasuk <= 0) {// jika jumlah data belum dimasukkan
                        System.out.println("Masukkan data terlebih dahulu");
                        System.out.println();// tampilkan pesan untuk meminta user memasukkan data terlebih dahulu
                    } else {// jika data sudah tersedia
                        uangKeluar[i] = Pengeluaran(uangMasuk);
                        uangKeluarKategori[i] = PengeluaranKategori();
                        
                        if (putar == 0) {
                            total = uangMasuk - uangKeluar[i];putar++;
                        } else {
                            total = total - uangKeluar[i];
                        }
                        i++;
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
                        break;
                    }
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
                    }
                    break;
                case 6:
                    System.out.println("Terimakasih");
                    break;
            }
            if (pilihan > 6 || pilihan < 1) {// jika pilihan lebih dari 5 atau kurang dari 1
                System.out.println("Berikan pilihan anda dengan benar");// tampilkan pesan bahwa pilihan menu tidak valid
            }

        } while (pilihan != 6);// ulangi menu selama pilihan tidak sama dengan 5
    }

    static double Pemasukan() {

        double uangMasuk = 0;// atur kembali jumlahData menjadi 0 agar perhitungan dimulai dari awal       

        do {// lakukan perintah ini minimal sekali lalu cek kondisi while
            System.out.print("Masukkan uang bulanan anda terima : ");// tampilkan perintah untuk meminta jumlah data
            uangMasuk = input.nextInt();// masukkan jumlah data dari user ke variabel N dengan tipe integer
            if (uangMasuk <= 0) {
                System.out.println("Angka yang diberikkan tidak boleh bernilai negatif!!");
                System.out.println("===".repeat(30));
                System.out.println("");
            }
        } while (uangMasuk <= 0);// jika N kurang dari atau sama dengan 0 maka ulangi input jumlah data

        return uangMasuk;
    }

    static double Pengeluaran(double uangMasuk) {

        double uangKeluar;
        do { 
            System.out.print("Masukkan Pengeluaran anda:");
            uangKeluar = input.nextDouble();
            if (uangKeluar <=0 ){
                System.out.println("Angka yang diberikan tidak boleh bernilai negatif!!");
                System.out.println("===".repeat(30));
                System.out.println("");
                System.out.println("");
            }
        } while (uangKeluar <= 0);
        
        
        return uangKeluar;

    }

    static int PengeluaranKategori() {
        int kategori;
        do{
            System.out.println("Kategori Pengeluaran");
            System.out.println("1. Transportasi  2. Makan  3. Utilitas  4. Lain-lain");
            System.out.println("===".repeat(30));
            System.out.println("Masukkan Kategori Pengeluaran anda:");
            kategori = input.nextInt();
            if ( kategori <=0 || kategori >= 5 ){
                System.out.println("Masukkan angka yang valid !!");
                System.out.println("===".repeat(30));
                System.out.println("");
            }
        }while( kategori <=0 || kategori >= 5 );
        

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

        System.out.println();
        System.out.println();

    }

    static void sisaPengeluaran(double total) {
        System.out.println("Sisa Pengeluaran anda adalah :" + total);
        System.out.println();
    }

     // Method untuk mengambil nominal pengeluaran terakhir
    static double hapusPengeluaranTerakhir(double[] uangKeluar, int i) {
         // Menampilkan pesan bahwa pengeluaran berhasil dihapus
        System.out.println("Pengeluaran berhasil dihapus");
         // Mengambil nominal pengeluaran terakhir dan mengirimkannya kembali
        return uangKeluar[i - 1];
    }

}


