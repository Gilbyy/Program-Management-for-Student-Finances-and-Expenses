package UTS2;

import java.util.Scanner;

public class UTS2 {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan, i = 0, putar = 0;
        double uangMasuk = 0, total = 0;
        int batas = 100;
        double[] uangKeluar;
        int[] uangKeluarKategori;

        uangKeluar = new double[batas];
        uangKeluarKategori = new int[batas];

        System.out.println("Halo");
        System.out.println("MENU");

        do {
            System.out.println(
                    "1. Masukkan Pemasukan Bulanan anda\n"
                    + "2. Masukkan Pengeluaran Anda\n"
                    + "3. Riwayat Pengeluaran\n"
                    + "4. Sisa Uang \n"
                    + "5. Hapus Pengeluaran terakhir \n"
                    + "6. Total Pengeluaran\n"
                    + "7. Total Pengeluaran per Kategori\n"
                    + "0. Keluar");

            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    uangMasuk = Pemasukan();
                    total = uangMasuk;

                    for (int j = 0; j < i; j++) {
                        total = total - uangKeluar[j];
                    }

                    if (i > 0) {
                        putar = 1;
                    } else {
                        putar = 0;
                    }
                    break;

                case 2:
                    if (uangMasuk <= 0) {
                        System.out.println("Masukkan data terlebih dahulu");
                        System.out.println();
                    } else if (i >= batas) {
                        System.out.println("Data pengeluaran sudah penuh");
                    } else {
                        double pengeluaranBaru = Pengeluaran();
                        int kategoriBaru = PengeluaranKategori();

                        if (kategoriBaru == 0) {
                            System.out.println("Dibatalkan, pengeluaran tidak disimpan");
                            System.out.println();
                        } else {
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

                case 3:
                    System.out.println("===".repeat(30));
                    System.out.println(" Tabel Riwayat Pengeluaran");
                    System.out.println("===".repeat(30));

                    if (uangMasuk <= 0) {
                        System.out.println("Masukkan data terlebih dahulu");
                        System.out.println();
                    } else {
                        for (int j = 0; j < i; j++) {
                            riwayatPengeluaran(uangKeluar[j], uangKeluarKategori[j], j);
                        }
                    }
                    break;

                case 4:
                    if (uangMasuk <= 0) {
                        System.out.println("Masukkan data terlebih dahulu");
                        System.out.println();
                    } else {
                        sisaPengeluaran(total);
                    }
                    break;

                case 5:
                    if (uangMasuk <= 0) {
                        System.out.println("Uang bulanan belum dimasukkan");
                        System.out.println();
                    } else if (i == 0) {
                        System.out.println("Belum ada pengeluaran");
                    } else {
                        total = total + hapusPengeluaranTerakhir(uangKeluar, i);
                        i--;

                        if (i == 0) {
                            putar = 0;
                        }
                    }
                    break;

                case 6:
                    if (uangMasuk <= 0) {
                        System.out.println("Masukkan data terlebih dahulu");
                        System.out.println();
                    } else {
                        double jumlahPengeluaran = 0;

                        for (int j = 0; j < i; j++) {
                            jumlahPengeluaran = uangKeluar[j] + jumlahPengeluaran;
                        }

                        totalPengeluaran(jumlahPengeluaran);
                    }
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

                case 0:
                    System.out.println("Terima kasih");
                    break;
            }

            if (pilihan > 7 || pilihan < 0) {
                System.out.println("Berikan pilihan anda dengan benar");
            }

        } while (pilihan != 0);
    }

    static double Pemasukan() {
        double uangMasuk = 0;

        do {
            System.out.print("Masukkan uang bulanan anda terima : ");
            uangMasuk = input.nextDouble();

            if (uangMasuk <= 0) {
                System.out.println("Angka yang diberikan tidak boleh bernilai 0 atau negatif!!");
                System.out.println("===".repeat(30));
                System.out.println();
            }
        } while (uangMasuk <= 0);

        return uangMasuk;
    }

    static double Pengeluaran() {
        double uangKeluar;

        do {
            System.out.print("Masukkan Pengeluaran anda: ");
            uangKeluar = input.nextDouble();
            input.nextLine();

            if (uangKeluar <= 0) {
                System.out.println("Angka yang diberikan tidak boleh bernilai 0 atau negatif!!");
                System.out.println("===".repeat(30));
                System.out.println();
                System.out.println();
            }
        } while (uangKeluar <= 0);

        System.out.println("Enter untuk Melanjutkan...");
        input.nextLine();

        return uangKeluar;
    }

    static int PengeluaranKategori() {
        int kategori;

        do {
            System.out.println("================Kategori Pengeluaran================");
            System.out.println("1. Transportasi  2. Makan  3. Utilitas  4. Lain-lain");
            System.out.println("0. Batal");
            System.out.println("===".repeat(30));
            System.out.println("Isi nilai menggunakan nomor!!!");
            System.out.print("Masukkan Kategori Pengeluaran anda: ");

            kategori = input.nextInt();
            input.nextLine();

            if (kategori < 0 || kategori > 4) {
                System.out.println("Masukkan angka yang valid !!");
                System.out.println("===".repeat(30));
                System.out.println();
            }
        } while (kategori < 0 || kategori > 4);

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
                System.out.println("Lain lain");
        }

        System.out.println();
        System.out.println();
    }

    static void sisaPengeluaran(double total) {
        System.out.println("Sisa uang anda setelah pengeluaran adalah :" + total);

        if (total < 0) {
            System.out.println("PERINGATAN: pengeluaran melebihi uang bulanan sebesar " + (-total));
        }

        System.out.println();
    }

    static double hapusPengeluaranTerakhir(double[] uangKeluar, int i) {
        System.out.println("Pengeluaran berhasil dihapus");
        return uangKeluar[i - 1];
    }

    static void totalPengeluaran(double totalPengeluaran) {
        System.out.println("===".repeat(30));
        System.out.print("Total Pengeluaran Anda Adalah \t");
        System.out.println(totalPengeluaran);
        System.out.println("===".repeat(30));
        System.out.println();
    }

    static void totalPengeluaranPerKategori(double[] uangKeluar, int[] uangKeluarKategori, int n) {
        double Transportasi = 0, Makan = 0, Utilitas = 0, Lainlain = 0;

        for (int i = 0; i < n; i++) {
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
                default:
                    Lainlain += uangKeluar[i];
                    break;
            }
        }

        System.out.println("Pengeluaran untuk Transportasi anda adalah : " + Transportasi);
        System.out.println("Pengeluaran untuk Makan anda adalah : " + Makan);
        System.out.println("Pengeluaran untuk Utilitas anda adalah : " + Utilitas);
        System.out.println("Pengeluaran untuk Lain lain anda adalah : " + Lainlain);
    }
}
