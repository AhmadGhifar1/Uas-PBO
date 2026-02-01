/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.pbo;

/**
 *
 * @author mat
 */
import java.io.*;
import java.util.*;

public class DataManager {
    private List<Pegawai> daftarPegawai = new ArrayList<>();

    public void tambahPegawai(Pegawai p) {
        daftarPegawai.add(p);
        simpanKeFile();
    }

    public void tampilkanSemua() {
        for (Pegawai p : daftarPegawai) {
            p.tampilkanData();
            System.out.println("Gaji: " + p.hitungGaji());
            System.out.println("--------------------");
        }
    }
    
    public boolean ubahData(String id, String namaBaru, StatusPegawai statusBaru) {
    for (Pegawai p : daftarPegawai) {
        if (p.getIdPegawai().equals(id)) {
            p.setNama(namaBaru);
            p.setStatus(statusBaru);
            simpanKeFile();
            return true;
        }
    }
    return false;
}


    public Pegawai cariID(String id) {
        for (Pegawai p : daftarPegawai) {
            if (p.getIdPegawai().equals(id)) {
                return p;
            }
        }
        return null;
    }

    // File Handling
    private void simpanKeFile() {
        try (FileWriter fw = new FileWriter("data_pegawai.txt")) {
            for (Pegawai p : daftarPegawai) {
                fw.write(p.getIdPegawai() + "," + p.getNama() + "," + p.getStatus() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data");
        }
    }
}
