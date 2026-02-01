/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uas.pbo;

/**
 *
 * @author mat
 */
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DataManager dm = new DataManager();
        Integer pilihan; // Wrapper Class

        do {
            System.out.println("\n=== MENU PEGAWAI ===");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Data");
            System.out.println("3. Cari Data");
            System.out.println("4. Ubah Data");
            System.out.println("5. Cek Status");
            System.out.println("6. Keluar");
            System.out.print("Pilih: ");

            while (!sc.hasNextInt()) {
                System.out.print("Masukkan angka: ");
                sc.next();
            }
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1 -> {
                    System.out.print("ID Pegawai: ");
                    String id = sc.nextLine();
                    System.out.print("Nama: ");
                    String nama = sc.nextLine();

                    Pegawai p = new PegawaiTetap(
                            id, nama, StatusPegawai.AKTIF,
                            3000000, 20, "IT"
                    );
                    dm.tambahPegawai(p);
                }
                case 2 ->
                    dm.tampilkanSemua();
                case 3 -> {
                    System.out.print("Cari ID: ");
                    Pegawai p = dm.cariID(sc.nextLine());
                    if (p != null) {
                        p.tampilkanData();
                    } else {
                        System.out.println("Data tidak ditemukan");
                    }
                }

                case 4 -> {
                    System.out.print("ID Pegawai: ");
                    String id = sc.nextLine();

                    Pegawai p = dm.cariID(id);
                    if (p != null) {
                        System.out.print("Nama Baru: ");
                        String namaBaru = sc.nextLine();

                        System.out.print("Status Baru (AKTIF/CUTI/RESIGN): ");
                        StatusPegawai statusBaru
                                = StatusPegawai.valueOf(sc.nextLine().toUpperCase());

                        dm.ubahData(id, namaBaru, statusBaru);
                        System.out.println("Data berhasil diubah");
                    } else {
                        System.out.println("Data tidak ditemukan");
                    }
                }

                case 5 -> {
                    System.out.print("ID Pegawai: ");
                    Pegawai p = dm.cariID(sc.nextLine());
                    if (p != null) {
                        p.cekStatus();
                    }
                }
            }
        } while (pilihan != 6);
    }
}
