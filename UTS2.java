/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS2;

import java.util.Scanner;

/*
  @author by ye
 */
public class UTS2 {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {// tambahkan psvm
        int pilihan, i = 0;// tambahkan variabel pilihan untuk menu, a sampai e untuk menghitung 
        //kategori usia, dan N untuk jumlah data
        double uangMasuk = 0, total = 0;// tambahkan variabel
        //bertipe double untuk menyimpan data usia, jumlah data, jumlah kuadrat, rata-rata, variansi, dan deviasi standar

        double[] uangKeluar;
        int[] uangKeluarKategori;

        uangKeluar = new double[i];
        uangKeluarKategori = new int[i];      
        System.out.println("Halo");
        System.out.println("MENU");// tampilkan judul menu
        do {// lakukan perintah menu minimal sekali lalu cek kondisi while
            System.out.println(
                    "1. Memasukkan Pemasukan Bulanan anda\n"
                    + "2. Masukkan Pengeluaran Anda\n"
                    + "3. Riwayat Pengeluaran per Kategori\n"
                    + "4. Sisa Pengeluaran \n"
                    + "5. Hapus Pengeluaran \n"
                    + "6. Keluar");// tampilkan seluruh pilihan menu

            System.out.print("Pilih menu: ");// tampilkan perintah untuk meminta pilihan user
            pilihan = input.nextInt();// masukkan pilihan user ke variabel pilihan dengan tipe integer
            

            switch (pilihan) {
                case 1:
                    uangMasuk = Pemasukan();
                    break;

                case 2:

                    if (uangMasuk <= 0) {// jika jumlah data belum dimasukkan
                        System.out.println("Masukkan data terlebih dahulu");// tampilkan pesan untuk meminta user memasukkan data terlebih dahulu
                    } else {// jika data sudah tersedia

                        uangKeluar[i] = Pengeluaran(uangMasuk);
                        uangKeluarKategori[i] = PengeluaranKategori();
                        total = total + pengurangan(uangMasuk, uangKeluar[i]);
                        i++;

                    }
                    break;

                case 3:
                    riwayatPengeluaran();
                    break;

                case 4:
                    sisaPengeluaran(uangMasuk - total);
                    break;

                case 5:
                    hapusPengeluaran();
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
        } while (uangMasuk <= 0);// jika N kurang dari atau sama dengan 0 maka ulangi input jumlah data

        return uangMasuk;
    }

    
    static double Pengeluaran(double uangMasuk) {

        double uangKeluar;

        System.out.println("Masukkan Pengeluaran anda:");
        uangKeluar = input.nextDouble();

        return uangKeluar;

    }

    
    static int PengeluaranKategori() {
        int kategori;

        System.out.println("Kategori Pengeluaran");
        System.out.println("1. Transportasi  2. Makan  3. Utilitas  4. Lain-lain");

        System.out.println("Masukkan Kategori Pengeluaran anda:");
        kategori = input.nextInt();

        return kategori;
    }

    static void riwayatPengeluaran() {

    }

    static void sisaPengeluaran(double total) {
            System.out.println("Sisa Pengeluaran anda adalah :" +total);
    }

    static void hapusPengeluaran() {

        
        
    }

    static double pengurangan(double uangMasuk, double uangKeluar) {

        return (uangMasuk - uangKeluar);

    }

}
