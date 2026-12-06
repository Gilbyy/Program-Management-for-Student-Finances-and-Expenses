package UTS2;// package UTS2 adalah kelompok (folder) tempat file program ini berada

import java.util.Scanner;// tambahkan java.util.Scanner dengan import agar user bisa input

public class UTS2 {// buat class bernama UTS2A sebagai wadah seluruh program pencatat pengeluaran

    static Scanner input = new Scanner(System.in);// buat Scanner dengan var input sebagai atribut static milik class agar bisa dipakai bersama oleh main dan semua method tanpa membuat Scanner baru

    public static void main(String[] args) {// tambahkan psvm
        int pilihan, i = 0, putar = 0;// pilihan = menu yang dipilih user, i = jumlah pengeluaran tersimpan (sekaligus indeks kotak kosong berikutnya), putar = penanda 1 jika sudah ada pengeluaran dan 0 jika belum, ketiganya bertipe integer
        double uangMasuk = 0, total = 0;// uangMasuk = pemasukan bulanan, total = saldo sisa (boleh minus), keduanya bertipe double karena bisa berupa bilangan pecahan dan diberi nilai awal 0
        int batas = 100;// batas = kapasitas maksimum data pengeluaran yang bisa disimpan, yaitu 100
        double[] uangKeluar;// deklarasi array uangKeluar bertipe double untuk menyimpan nominal setiap pengeluaran
        int[] uangKeluarKategori;// deklarasi array uangKeluarKategori bertipe integer untuk menyimpan kode kategori (1 sampai 4) dari setiap pengeluaran, kotak ke i berpasangan dengan kotak ke i pada uangKeluar

        uangKeluar = new double[batas];// array uangKeluar dibuat dengan ukuran batas (100 kotak)
        uangKeluarKategori = new int[batas];// array uangKeluarKategori dibuat dengan ukuran yang sama agar indeks kedua array tetap berpasangan
        System.out.println("Halo");// tampilkan sapaan awal
        System.out.println("MENU");// tampilkan judul menu
        do {// lakukan perintah menu minimal sekali lalu cek kondisi while
            System.out.println(// tampilkan seluruh pilihan menu, dirangkai dari beberapa String dengan tanda + dan tanda \n untuk pindah baris
                    "1. Masukkan Pemasukan Bulanan anda\n"// pilihan 1 untuk mengisi pemasukan bulanan
                    + "2. Masukkan Pengeluaran Anda\n"// pilihan 2 untuk mencatat pengeluaran
                    + "3. Riwayat Pengeluaran\n"// pilihan 3 untuk melihat riwayat pengeluaran
                    + "4. Sisa Uang \n"// pilihan 4 untuk melihat sisa uang
                    + "5. Hapus Pengeluaran terakhir \n"// pilihan 5 untuk menghapus pengeluaran terakhir
                    + "6. Total Pengeluaran\n"// pilihan 6 untuk melihat total pengeluaran
                    + "7. Total Pengeluaran per Kategori\n"// pilihan 7 untuk melihat total pengeluaran per kategori
                    + "0. Keluar");// pilihan 0 untuk keluar dari program, tanda kurung tutup mengakhiri println

            System.out.print("Pilih menu: ");// tampilkan perintah untuk meminta pilihan user
            pilihan = input.nextInt();// masukkan pilihan user ke variabel pilihan dengan tipe integer, jika yang diketik bukan angka program berhenti dengan InputMismatchException karena tidak ada pemeriksaan
input.nextLine();//  untuk menghapus enter
            switch (pilihan) {// switch memeriksa nilai pilihan lalu menjalankan case yang cocok
                case 1:// case 1: masukkan uang bulanan

                    uangMasuk = Pemasukan();// panggil method Pemasukan yang meminta uang bulanan sampai valid (lebih dari 0), hasilnya disimpan ke var uangMasuk
                    total = uangMasuk;// saldo awal sama dengan pemasukan
                    for (int j = 0; j < i; j++) {// perulangan j dari 0 sampai kurang dari i untuk menelusuri semua pengeluaran yang sudah tersimpan (jika ada)
                        total = total - uangKeluar[j];// kurangi saldo dengan pengeluaran ke j, sehingga jika pemasukan diubah saldo dihitung ulang dari pemasukan yang baru
                    }// kurung kurawal penutup perulangan for
                    // putar = 1 jika sudah ada pengeluaran, 0 jika belum
                    if (i > 0) {// jika sudah ada pengeluaran yang tersimpan (i lebih dari 0)
                        putar = 1;// maka putar diisi 1
                    } else {// jika belum ada pengeluaran
                        putar = 0;// maka putar diisi 0
                    }// kurung kurawal penutup if else
                    break;// keluar dari switch, kembali ke menu

                case 2:// case 2: masukkan pengeluaran

                    if (uangMasuk <= 0) {// jika pemasukan bulanan belum diisi (masih 0), pengeluaran belum boleh dicatat
                        System.out.println("Masukkan data terlebih dahulu");// tampilkan pesan untuk meminta user memasukkan data terlebih dahulu
                        System.out.println();// cetak baris kosong agar tampilan lebih rapi
                    } else if (i >= batas) {// jika tidak, dan jumlah pengeluaran tersimpan sudah mencapai batas (100)
                        //Mengecek  jika array sudah penuh, tidak boleh menyimpan lagi
                        System.out.println("Data pengeluaran sudah penuh");// tampilkan pesan bahwa tempat penyimpanan sudah penuh
                    } else {// jika pemasukan sudah ada dan array belum penuh, maka pengeluaran baru boleh dicatat
                        //Menampung pada variabel sementaraa, belum masuk array
                        //Sehingga bisa dibatalkan jika pengguna memilih kembali
                        double pengeluaranBaru = Pengeluaran();// panggil method Pengeluaran untuk meminta nominal (harus lebih dari 0), hasilnya disimpan sementara di var pengeluaranBaru
                        int kategoriBaru = PengeluaranKategori();// panggil method PengeluaranKategori untuk meminta kode kategori 0 sampai 4, hasilnya disimpan sementara di var kategoriBaru

                        if (kategoriBaru == 0) {// jika user memilih kategori 0 berarti dibatalkan dan tidak ada yang disimpan (angka 0 ini tidak tertulis pada daftar kategori yang ditampilkan)
                            System.out.println("Dibatalkan, pengeluaran tidak disimpan");// tampilkan pesan bahwa pengeluaran dibatalkan dan tidak disimpan
                            System.out.println();// cetak baris kosong
                        } else {// jika kategori 1 sampai 4 berarti data valid dan boleh disimpan
                            uangKeluar[i] = pengeluaranBaru;// simpan nominal pengeluaran ke array uangKeluar pada indeks i
                            uangKeluarKategori[i] = kategoriBaru;// simpan kode kategori ke array uangKeluarKategori pada indeks yang sama

                            if (putar == 0) {// jika putar masih 0 (belum ada pengeluaran sebelumnya)
                                total = uangMasuk - uangKeluar[i];// saldo dihitung dari pemasukan dikurangi pengeluaran pertama ini
                                putar++;// putar dinaikkan menjadi 1 sebagai tanda sudah ada pengeluaran
                            } else {// jika sudah ada pengeluaran sebelumnya
                                total = total - uangKeluar[i];// saldo langsung dikurangi pengeluaran yang baru

                            }// kurung kurawal penutup if else putar
                            i++;// jumlah pengeluaran tersimpan i ditambah 1, sekaligus menunjuk kotak kosong berikutnya
                        }// kurung kurawal penutup else data valid
                    }// kurung kurawal penutup else pengeluaran boleh dicatat
                    break;// keluar dari switch

                case 3:// case 3: tampilkan riwayat
                    System.out.println("===".repeat(30));// cetak garis pembatas dari "===" yang diulang 30 kali dengan repeat(30)
                    System.out.println(" Tabel Riwayat Pengeluaran");// tampilkan judul tabel riwayat
                    System.out.println("===".repeat(30));// cetak garis pembatas lagi
                    if (uangMasuk <= 0) {// jika pemasukan bulanan belum diisi
                        System.out.println("Masukkan data terlebih dahulu");// tampilkan pesan untuk meminta user memasukkan data terlebih dahulu
                        System.out.println();// cetak baris kosong
                    } else {// jika data sudah tersedia
                        for (int j = 0; j < i; j++) {// perulangan j dari 0 sampai kurang dari i untuk menelusuri semua pengeluaran yang tersimpan
                            riwayatPengeluaran(uangKeluar[j], uangKeluarKategori[j], j);// panggil method riwayatPengeluaran dengan mengirim nominal, kode kategori, dan nomor urut j untuk ditampilkan satu per satu
                        }// kurung kurawal penutup for

                    }// kurung kurawal penutup else
                    break;// keluar dari switch

                case 4:// case 4: tampilkan sisa
                    if (uangMasuk <= 0) {// jika pemasukan bulanan belum diisi
                        System.out.println("Masukkan data terlebih dahulu");// tampilkan pesan untuk meminta user memasukkan data terlebih dahulu
                        System.out.println();// cetak baris kosong
                    } else {// jika data sudah tersedia

                        sisaPengeluaran(total);// panggil method sisaPengeluaran dengan mengirim saldo total untuk ditampilkan

                    }// kurung kurawal penutup else
                    break;// keluar dari switch
                case 5:// case 5: hapus pengeluaran terakhir
                    // Mengecek apakah uang bulanan sudah dimasukkan
                    if (uangMasuk <= 0) {// jika pemasukan bulanan belum diisi
                        System.out.println("Uang bulanan belum dimasukkan");// tampilkan pesan bahwa uang bulanan belum dimasukkan
                        System.out.println();// cetak baris kosong
                    } else if (i == 0) {// jika tidak, cek apakah ada pengeluaran yang bisa dihapus (i sama dengan 0 berarti belum ada)
                        System.out.println("Belum ada pengeluaran");// tampilkan pesan bahwa belum ada pengeluaran
                    } else {// jika ada, panggil method untuk mengambil nominal pengeluaran terakhir
                        total = total + hapusPengeluaranTerakhir(uangKeluar, i);// nominal yang diambil dari method ditambahkan kembali ke saldo total
                        i--;// kurangi jumlah data pengeluaran sebanyak satu, data lama tidak dihapus dari array tetapi tertimpa saat ada pengeluaran baru
                        if (i == 0) {// jika sudah tidak ada pengeluaran tersisa
                            putar = 0;// maka putar dikembalikan menjadi 0
                        }// kurung kurawal penutup if
                    }// kurung kurawal penutup else
                    break;// keluar dari switch
                case 0:// case 0: keluar dari program
                    System.out.println("Terima kasih");// tampilkan ucapan terima kasih, perulangan menu akan berhenti karena pilihan sama dengan 0
                    break;// keluar dari switch

                case 6:// case 6: total pengeluaran
                    if (uangMasuk <= 0) {// jika pemasukan bulanan belum diisi
                        System.out.println("Masukkan data terlebih dahulu");// tampilkan pesan untuk meminta user memasukkan data terlebih dahulu
                        System.out.println();// cetak baris kosong
                    } else {// jika data sudah tersedia
                        double sisaPengeluaran = 0;// buat var sisaPengeluaran bertipe double diberi nilai 0 sebagai penampung jumlah semua pengeluaran (walau namanya sisa, isinya adalah total pengeluaran)
                        for (int j = 0; j < i; j++) {// perulangan j dari 0 sampai kurang dari i untuk menelusuri semua pengeluaran
                            sisaPengeluaran = uangKeluar[j] + sisaPengeluaran;// tambahkan pengeluaran ke j ke dalam penampung

                        }// kurung kurawal penutup for

                        totalPengeluaran(sisaPengeluaran);// panggil method totalPengeluaran untuk menampilkan jumlah semua pengeluaran
                    }// kurung kurawal penutup else
                    break;// keluar dari switch

                case 7:// case 7: total pengeluaran per kategori
                    if (uangMasuk <= 0) {// jika pemasukan bulanan belum diisi
                        System.out.println("Masukkan data terlebih dahulu");// tampilkan pesan untuk meminta user memasukkan data terlebih dahulu
                    } else if (i == 0) {// jika tidak, cek apakah belum ada pengeluaran sama sekali (i sama dengan 0)
                        System.out.println("Belum ada pengeluaran");// tampilkan pesan bahwa belum ada pengeluaran
                    } else {// jika sudah ada pengeluaran
                        totalPengeluaranPerKategori(uangKeluar, uangKeluarKategori, i);// panggil method totalPengeluaranPerKategori dengan mengirim kedua array dan jumlah data i untuk menampilkan pengeluaran per kategori
                    }// kurung kurawal penutup if else
                    break;// keluar dari switch
            }// kurung kurawal penutup switch

            if (pilihan > 7 || pilihan < 0) {// jika pilihan lebih dari 7 atau kurang dari 0 maka dianggap tidak valid, batasnya 7 karena menu terakhir adalah 7
                System.out.println("Berikan pilihan anda dengan benar");// tampilkan pesan bahwa pilihan menu tidak valid
            }// kurung kurawal penutup if

        } while (pilihan != 0);// ulangi menu selama pilihan tidak sama dengan 0, jika pilihan 0 maka kondisi false dan program selesai
    }// kurung kurawal penutup main

    static double Pemasukan() {// buat method Pemasukan tanpa parameter, static agar bisa dipakai dari main, double karena mengembalikan nilai pemasukan bertipe double

        double uangMasuk = 0;// buat var lokal uangMasuk bertipe double diberi nilai awal 0 untuk menampung input pemasukan

        do {// lakukan perintah ini minimal sekali lalu cek kondisi while
            System.out.print("Masukkan uang bulanan anda terima : ");// tampilkan perintah untuk meminta uang bulanan yang diterima
            uangMasuk = input.nextDouble();// masukkan jawaban user ke variabel uangMasuk dengan tipe double
            if (uangMasuk <= 0) {// jika uangMasuk kurang dari atau sama dengan 0
                System.out.println("Angka yang diberikkan tidak boleh bernilai 0 atau negatif!!");// tampilkan peringatan bahwa angka tidak boleh bernilai 0 atau negatif
                System.out.println("===".repeat(30));// cetak garis pembatas
                System.out.println("");// cetak baris kosong
            }// kurung kurawal penutup if
        } while (uangMasuk <= 0);// jika uangMasuk kurang dari atau sama dengan 0 maka ulangi input pemasukan, jika sudah positif perulangan berhenti

        return uangMasuk;// kembalikan nilai uangMasuk ke pemanggil (main)
    }// kurung kurawal penutup method Pemasukan

    static double Pengeluaran() {// buat method Pengeluaran tanpa parameter yang meminta nominal satu pengeluaran dan mengembalikannya dengan tipe double

        double uangKeluar;// buat var lokal uangKeluar bertipe double untuk menampung nominal (berbeda dengan array uangKeluar di main karena berada di method lain)
        do {// lakukan perintah ini minimal sekali lalu cek kondisi while
            System.out.print("Masukkan Pengeluaran anda:");// tampilkan perintah untuk meminta nominal pengeluaran
            uangKeluar = input.nextDouble();// masukkan jawaban user ke variabel uangKeluar dengan tipe double
            input.nextLine();// membuang sisa baris (enter) setelah angka yang diketik pada nextDouble, dijalankan di setiap putaran sehingga tetap aman jika angka salah dan diminta ulang
            if (uangKeluar <= 0) {// jika nominal kurang dari atau sama dengan 0
                System.out.println("Angka yang diberikan tidak boleh bernilai 0 atau negatif!!");// tampilkan peringatan bahwa angka tidak boleh bernilai 0 atau negatif
                System.out.println("===".repeat(30));// cetak garis pembatas
                System.out.println("");// cetak baris kosong
                System.out.println("");// cetak baris kosong sekali lagi
            }// kurung kurawal penutup if
        } while (uangKeluar <= 0);// ulangi input nominal selama masih kurang dari atau sama dengan 0
        System.out.println("Enter untuk Melanjutkan...");// tampilkan tulisan Enter untuk Melanjutkan
        input.nextLine();// sisa baris dari nominal sudah dibuang oleh nextLine di dalam perulangan, jadi di sini program benar-benar berhenti menunggu user menekan Enter

        return uangKeluar;// kembalikan nominal pengeluaran ke pemanggil (main)

    }// kurung kurawal penutup method Pengeluaran

    static int PengeluaranKategori() {// buat method PengeluaranKategori tanpa parameter yang meminta kode kategori dan mengembalikannya dengan tipe int
        int kategori;// buat var kategori bertipe integer untuk menampung kode kategori
        do {// lakukan perintah ini minimal sekali lalu cek kondisi while
            System.out.println("================Kategori Pengeluaran================");// tampilkan judul pilihan kategori yang diapit tanda sama dengan
            System.out.println("1. Transportasi  2. Makan  3. Utilitas  4. Lain-lain 0.Batal");// tampilkan daftar kategori: 1 Transportasi, 2 Makan, 3 Utilitas, 4 Lain-lain
            System.out.println("===".repeat(30));// cetak garis pembatas
            System.out.println("Isi nilai menggunakan nomor!!!");// tampilkan petunjuk agar kategori diisi memakai nomor, bukan huruf
            System.out.print("Masukkan Kategori Pengeluaran anda:");// tampilkan perintah untuk meminta kategori pengeluaran
            kategori = input.nextInt();// masukkan jawaban user ke variabel kategori dengan tipe integer
             input.nextLine();// membuang sisa baris (enter) setelah angka kategori pada nextInt, dijalankan di setiap putaran sehingga tetap aman jika kategori salah dan diminta ulang
            if (kategori < 0 || kategori > 4) {// jika kategori kurang dari 0 atau lebih dari 4 (angka 0 diterima karena dipakai sebagai tanda batal)
                System.out.println("Masukkan angka yang valid !!");// tampilkan peringatan agar user memasukkan angka yang valid
                System.out.println("===".repeat(30));// cetak garis pembatas
                System.out.println("");// cetak baris kosong
            }// kurung kurawal penutup if
        } while (kategori < 0 || kategori > 4);// ulangi input kategori selama masih di luar 0 sampai 4
        System.out.println("Enter untuk Melanjutkan...");// tampilkan tulisan Enter untuk Melanjutkan
        input.nextLine();// sisa baris dari angka kategori sudah dibuang oleh nextLine di dalam perulangan, jadi di sini program benar-benar berhenti menunggu user menekan Enter

        return kategori;// kembalikan kode kategori ke pemanggil (main)
    }// kurung kurawal penutup method PengeluaranKategori

    static void riwayatPengeluaran(double uangKeluar, int uangKeluarKategori, int n) {// buat method riwayatPengeluaran dengan parameter nominal, kode kategori, dan n sebagai indeks, void karena hanya menampilkan satu baris riwayat

        System.out.print("Uang Keluar ke " + (n + 1) + " adalah :" + uangKeluar);// tampilkan nomor urut (n + 1 karena indeks mulai dari 0) dan nominal pengeluaran tanpa pindah baris
        System.out.print(" dengan Kategori : ");// tampilkan keterangan kategori tanpa pindah baris

        switch (uangKeluarKategori) {// switch memeriksa kode kategori untuk diubah menjadi nama kategori
            case 1:// jika kode 1
                System.out.println("Transportasi");// tampilkan nama kategori Transportasi
                break;// keluar dari switch
            case 2:// jika kode 2
                System.out.println("Makan");// tampilkan nama kategori Makan
                break;// keluar dari switch
            case 3:// jika kode 3
                System.out.println("Utilitas");// tampilkan nama kategori Utilitas
                break;// keluar dari switch
            default:// selain itu (yaitu kode 4)
                System.out.println("Lain lain ");// tampilkan nama kategori Lain lain
        }// kurung kurawal penutup switch
        System.out.println();// cetak baris kosong
        System.out.println();// cetak baris kosong sekali lagi
    }// kurung kurawal penutup method riwayatPengeluaran

    static void sisaPengeluaran(double total) {// buat method sisaPengeluaran dengan parameter total (saldo), void karena hanya menampilkan
        System.out.println("Sisa uang anda setelah pengeluaran adalah :" + total);// tampilkan sisa uang setelah dikurangi pengeluaran
        if (total < 0) {// jika saldo total kurang dari 0 (minus)
            System.out.println("PERINGATAN: pengeluaran melebihi uang bulanan sebesar " + (-total));// tampilkan peringatan bahwa pengeluaran melebihi uang bulanan sebesar -total, tanda minus di depan membuat angka minus menjadi positif
        }// kurung kurawal penutup if
       System.out.println();// cetak baris kosong
    }// kurung kurawal penutup method sisaPengeluaran

    // Method untuk mengambil nominal pengeluaran terakhir
    static double hapusPengeluaranTerakhir(double[] uangKeluar, int i) {// buat method hapusPengeluaranTerakhir dengan parameter array uangKeluar dan i (jumlah data), mengembalikan nominal bertipe double
        // Menampilkan pesan bahwa pengeluaran berhasil dihapus
        System.out.println("Pengeluaran berhasil dihapus");// tampilkan pesan bahwa pengeluaran berhasil dihapus
        // Mengambil nominal pengeluaran terakhir dan mengirimkannya kembali
        return uangKeluar[i - 1];// kembalikan isi kotak i - 1 karena kotak terakhir yang terisi adalah jumlah data dikurangi 1
    }// kurung kurawal penutup method hapusPengeluaranTerakhir

    static void totalPengeluaran(double totalPengeluaran) {// buat method totalPengeluaran dengan parameter totalPengeluaran (jumlah semua pengeluaran dari main, namanya kebetulan sama dengan nama method), void karena hanya menampilkan
        System.out.println("===".repeat(30));// cetak garis pembatas
        System.out.print("Total Pengeluaran Anda Adalah \t");// tampilkan teks total pengeluaran dengan tab (\t) tanpa pindah baris
        System.out.println(totalPengeluaran);// tampilkan nilai total pengeluaran pada baris yang sama lalu pindah baris
        System.out.println("===".repeat(30));// cetak garis pembatas
        System.out.println("");// cetak baris kosong

       
    }// kurung kurawal penutup method totalPengeluaran

    static void totalPengeluaranPerKategori(double[] uangKeluar, int[] uangKeluarKategori, int n) {// buat method totalPengeluaranPerKategori dengan parameter kedua array dan n sebagai jumlah data, void karena hanya menampilkan
        double Transportasi = 0, Makan = 0, Utilitas = 0, Lainlain = 0;// buat 4 var bertipe double (Transportasi, Makan, Utilitas, Lainlain) sebagai penampung pengeluaran tiap kategori, diberi nilai awal 0

        for (int i = 0; i < n; i++) {// perulangan i dari 0 sampai kurang dari n untuk menelusuri semua pengeluaran (i ini milik for, bukan i milik main)
            switch (uangKeluarKategori[i]) {// switch memeriksa kode kategori pengeluaran ke i
                case 1:// jika kategori 1 (Transportasi)
                    Transportasi += uangKeluar[i];// Transportasi ditambah nominal pengeluaran ke i dengan += sehingga semua pengeluaran kategori 1 terjumlah
                    break;// keluar dari switch
                case 2:// jika kategori 2 (Makan)
                    Makan += uangKeluar[i];// Makan ditambah nominal pengeluaran ke i dengan +=
                    break;// keluar dari switch
                case 3:// jika kategori 3 (Utilitas)
                    Utilitas += uangKeluar[i];// Utilitas ditambah nominal pengeluaran ke i dengan +=
                    break;// keluar dari switch
                default:// selain itu (kategori 4, Lain-lain)
                    Lainlain += uangKeluar[i];// Lainlain ditambah nominal pengeluaran ke i dengan +=
                    break;// keluar dari switch
            }// kurung kurawal penutup switch
        }// kurung kurawal penutup perulangan for, sehingga keempat println di bawahnya hanya dijalankan satu kali setelah semua pengeluaran dijumlahkan
        System.out.println("Pengeluaran untuk Transprotasi anda adalah : " + Transportasi);// tampilkan pengeluaran kategori Transportasi (pada teks tertulis Transprotasi)
        System.out.println("Pengeluaran untuk Makan anda adalah : " + Makan);// tampilkan pengeluaran kategori Makan
        System.out.println("Pengeluaran untuk Utilitas anda adalah : " + Utilitas);// tampilkan pengeluaran kategori Utilitas
        System.out.println("Pengeluaran untuk Lain lain anda adalah : " + Lainlain);// tampilkan pengeluaran kategori Lain lain
    }// kurung kurawal penutup method totalPengeluaranPerKategori

}// kurung kurawal penutup class UTS2A

/*
Analisis Hasil

Program UTS2A adalah aplikasi pencatat pengeluaran bulanan berbasis menu yang berjalan di console. Data pengeluaran disimpan memakai dua array yang berpasangan, yaitu uangKeluar (double) untuk nominal dan uangKeluarKategori (integer) untuk kode kategori, dengan kapasitas 100 data (var batas), sehingga kotak ke i pada kedua array selalu milik pengeluaran yang sama. Variabel i menghitung banyak pengeluaran yang tersimpan sekaligus menunjuk kotak kosong berikutnya, uangMasuk menyimpan pemasukan bulanan, total menyimpan saldo sisa yang boleh bernilai minus, dan putar menjadi penanda apakah sudah ada pengeluaran. Menu ditampilkan dengan do-while sehingga muncul minimal sekali dan berulang sampai user memilih 0, sedangkan pekerjaan tiap menu dipecah ke method Pemasukan, Pengeluaran, PengeluaranKategori, riwayatPengeluaran, sisaPengeluaran, hapusPengeluaranTerakhir, totalPengeluaran, dan totalPengeluaranPerKategori, dengan satu Scanner static yang dipakai bersama.

Pada pengujian, pemasukan bulanan diisi 1000000 lalu dicatat empat pengeluaran: 25000 (Makan), 15000 (Transportasi), 40000 (Makan), dan 10000 (Lain-lain). Satu pengeluaran 30000 yang diberi kategori 0 dibatalkan sehingga tidak masuk daftar. Menu riwayat menampilkan keempat data berurutan beserta nama kategorinya, menu sisa uang menampilkan 910000.0 dan menu total pengeluaran menampilkan 90000.0, cocok dengan hitungan 1000000 dikurangi 90000. Menu total per kategori menampilkan Transportasi 15000.0, Makan 65000.0 (25000 + 40000), Utilitas 0.0, dan Lain lain 10000.0, yang bila dijumlahkan kembali menjadi 90000.0 sehingga sama dengan hasil menu total pengeluaran. Hasil itu benar karena setiap pengeluaran ditambahkan ke penampung kategorinya dengan +=, dan keempat hasil baru dicetak satu kali setelah perulangan for selesai. Setelah menu hapus pengeluaran terakhir dipilih, data 10000 dibuang, sisa uang naik menjadi 920000.0, dan menu total per kategori langsung menunjukkan Lain lain 0.0 karena penjumlahan selalu dihitung ulang dari data yang masih tersimpan. Ketika pemasukan diubah menjadi 20000 lewat menu 1, saldo dihitung ulang dari pemasukan yang baru dikurangi semua pengeluaran yang masih tersimpan (25000 + 15000 + 40000 = 80000), hasilnya -60000.0 dan program menampilkan peringatan bahwa pengeluaran melebihi uang bulanan sebesar 60000.0. Angka tampil apa adanya sebagai double (ada .0 di belakang dan tanpa pemisah ribuan) karena dicetak langsung dengan println tanpa format.

Program juga menjaga urutan pemakaian dan data yang tidak masuk akal. Menu 2, 3, 4, 6, dan 7 yang dipilih sebelum pemasukan diisi menampilkan Masukkan data terlebih dahulu, sedangkan menu 5 menampilkan Uang bulanan belum dimasukkan. Setelah pemasukan diisi tetapi belum ada pengeluaran, menu 7 dan menu 5 menampilkan Belum ada pengeluaran. Nominal pemasukan atau pengeluaran 0 dan negatif ditolak lalu diminta ulang oleh do-while, begitu juga kategori di luar 0 sampai 4 (pada uji, kategori 9 diminta ulang). Saat diuji dengan 100 pengeluaran masing-masing 1 dari pemasukan 5000, pengeluaran ke 101 ditolak dengan pesan Data pengeluaran sudah penuh, sisa uang tetap benar yaitu 4900.0, total pengeluaran 100.0, dan total kategori Transportasi 100.0. Menu hapus yang dipilih berulang sampai data habis menampilkan Belum ada pengeluaran, dan karena putar dikembalikan ke 0 saat data habis, pengeluaran berikutnya kembali dihitung benar dari pemasukan (pemasukan 1000, pengeluaran 300 dihapus, pengeluaran baru 100 kategori Lain-lain, sisa 900.0, dan menu 7 hanya menampilkan Lain lain 100.0). Nominal dan kategori ditampung dulu di var sementara dan baru masuk ke array jika kategori bukan 0, itulah yang membuat pembatalan tidak meninggalkan data setengah jadi. Penghapusan cukup dengan mengurangi i karena hanya kotak 0 sampai i - 1 yang pernah dibaca, sehingga data lama di array akan tertimpa pada pengeluaran berikutnya. Pesan Berikan pilihan anda dengan benar muncul hanya untuk pilihan di luar 0 sampai 7 (misalnya 9), karena batas pada if sudah 7 dan switch tidak memakai default.

Ada beberapa hal dari hasil uji yang perlu diperhatikan. Pertama, tulisan Enter untuk Melanjutkan... tidak selalu membuat program berhenti menunggu. Pada method Pengeluaran dan PengeluaranKategori ada input.nextLine() di dalam perulangan yang membuang sisa baris dari angka yang baru diketik, sehingga input.nextLine() sesudah perulangan benar-benar menunggu user menekan Enter, baik setelah nominal maupun setelah kategori (pada uji, angka menu yang diketik tanpa menekan Enter lebih dulu ikut tertelan di situ, sehingga menu 4 tidak dijalankan). Namun input.nextLine() di sisaPengeluaran dan totalPengeluaran berada tepat setelah nextInt pilihan menu dan hanya membuang sisa baris dari angka itu, jadi langsung lewat tanpa menunggu. Pada menu 3 entri pertama langsung lewat dan baru entri ke 2 dan seterusnya benar-benar menunggu Enter, jadi user menekan Enter satu kali lebih sedikit dari jumlah data. Kedua, jika yang diketik pada menu, nominal, atau kategori berupa huruf, nextInt atau nextDouble melempar InputMismatchException dan program berhenti, karena tidak ada try-catch ataupun pemeriksaan hasNextInt. Pada daftar kategori sudah ada petunjuk Isi nilai menggunakan nomor!!!, tetapi petunjuk itu hanya tulisan dan tidak mencegah huruf (pada uji, abc pada kategori menghentikan program). Ketiga, kategori 0 sebagai tanda batal tidak tertulis pada daftar kategori yang ditampilkan (hanya 1 sampai 4), dan nominal diminta lebih dulu sebelum kategori sehingga pembatalan membuang nominal yang sudah diketik. Terakhir, var sisaPengeluaran di menu 6 sebenarnya berisi total pengeluaran dan memakai nama yang sama dengan method sisaPengeluaran, begitu pula parameter totalPengeluaran yang namanya sama dengan method totalPengeluaran (keduanya boleh di Java karena variabel dan method berbeda ruang nama, tetapi membingungkan), serta ada salah ketik pada teks tampilan: Transprotasi dan diberikkan.

Algoritma

1. Mulai.
2. Buat Scanner input sebagai atribut static class agar bisa dipakai semua method.
3. Siapkan pilihan, i = 0, putar = 0 (integer), uangMasuk = 0, total = 0 (double), batas = 100, serta array uangKeluar (double) dan uangKeluarKategori (integer) berukuran batas.
4. Tampilkan sapaan dan judul menu.
5. Tampilkan daftar menu 1 sampai 7 dan 0, lalu baca pilihan.
6. Jika pilihan = 1 (pemasukan bulanan):
   a. Panggil Pemasukan: minta uang bulanan, ulangi sampai lebih dari 0, simpan ke uangMasuk.
   b. Isi total dengan uangMasuk, lalu kurangi total dengan setiap uangKeluar[j] untuk j = 0 sampai i - 1.
   c. Jika i > 0 maka putar = 1, jika tidak maka putar = 0.
7. Jika pilihan = 2 (pengeluaran):
   a. Jika uangMasuk <= 0, tampilkan Masukkan data terlebih dahulu.
   b. Jika tidak dan i >= batas, tampilkan Data pengeluaran sudah penuh.
   c. Jika tidak, panggil Pengeluaran (minta nominal, ulangi sampai lebih dari 0, buang sisa baris, lalu tunggu Enter) dan PengeluaranKategori (minta kategori, ulangi sampai 0 sampai 4, buang sisa baris, lalu tunggu Enter), simpan sementara di pengeluaranBaru dan kategoriBaru.
   d. Jika kategoriBaru = 0, tampilkan pesan dibatalkan dan tidak menyimpan apa pun.
   e. Jika kategoriBaru 1 sampai 4, simpan nominal ke uangKeluar[i] dan kategori ke uangKeluarKategori[i].
   f. Jika putar = 0 maka total = uangMasuk - uangKeluar[i] dan putar = putar + 1, jika tidak maka total = total - uangKeluar[i].
   g. Tambah i dengan 1.
8. Jika pilihan = 3 (riwayat):
   a. Tampilkan garis dan judul tabel riwayat.
   b. Jika uangMasuk <= 0, tampilkan Masukkan data terlebih dahulu.
   c. Jika tidak, untuk j = 0 sampai i - 1 panggil riwayatPengeluaran untuk menampilkan nomor urut, nominal, dan nama kategori (1 Transportasi, 2 Makan, 3 Utilitas, selain itu Lain lain).
9. Jika pilihan = 4 (sisa uang):
   a. Jika uangMasuk <= 0, tampilkan Masukkan data terlebih dahulu.
   b. Jika tidak, panggil sisaPengeluaran untuk menampilkan total, dan jika total < 0 tampilkan peringatan melebihi uang bulanan sebesar -total.
10. Jika pilihan = 5 (hapus pengeluaran terakhir):
   a. Jika uangMasuk <= 0, tampilkan Uang bulanan belum dimasukkan.
   b. Jika tidak dan i = 0, tampilkan Belum ada pengeluaran.
   c. Jika tidak, ambil uangKeluar[i - 1] lewat hapusPengeluaranTerakhir, tambahkan ke total, kurangi i dengan 1, dan jika i = 0 maka putar = 0.
11. Jika pilihan = 6 (total pengeluaran):
   a. Jika uangMasuk <= 0, tampilkan Masukkan data terlebih dahulu.
   b. Jika tidak, jumlahkan uangKeluar[j] untuk j = 0 sampai i - 1, lalu panggil totalPengeluaran untuk menampilkannya.
12. Jika pilihan = 7 (total per kategori):
   a. Jika uangMasuk <= 0, tampilkan Masukkan data terlebih dahulu.
   b. Jika tidak dan i = 0, tampilkan Belum ada pengeluaran.
   c. Jika tidak, panggil totalPengeluaranPerKategori: siapkan penampung Transportasi, Makan, Utilitas, dan Lainlain dengan nilai 0.
   d. Untuk i = 0 sampai n - 1, tambahkan uangKeluar[i] ke penampung sesuai kodenya (1 Transportasi, 2 Makan, 3 Utilitas, selain itu Lainlain).
   e. Setelah perulangan selesai, tampilkan keempat penampung satu kali.
13. Jika pilihan = 0, tampilkan Terima kasih.
14. Jika pilihan lebih dari 7 atau kurang dari 0, tampilkan Berikan pilihan anda dengan benar.
15. Selama pilihan tidak sama dengan 0, kembali ke langkah 5.
16. Selesai.
*/
