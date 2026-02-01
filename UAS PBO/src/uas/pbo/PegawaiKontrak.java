/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.pbo;

/**
 *
 * @author mat
 */
public class PegawaiKontrak extends Pegawai {
    private double upahHarian;
    private int hariKerja;
    private String durasiKontrak;

    public PegawaiKontrak(String id, String nama, StatusPegawai status,
                          double upahHarian, int hariKerja, String durasiKontrak) {
        super(id, nama, status);
        this.upahHarian = upahHarian;
        this.hariKerja = hariKerja;
        this.durasiKontrak = durasiKontrak;
    }

    @Override
    public double hitungGaji() {
        return upahHarian * hariKerja;
    }

    @Override
    public void cekStatus() {
        System.out.println("Pegawai Kontrak Status: " + getStatus());
    }

    @Override
    public String getStatusInfo() {
        return "Kontrak (" + durasiKontrak + ") - " + getStatus();
    }
}

