/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.pbo;

/**
 *
 * @author mat
 */
public class PegawaiTetap extends Pegawai {
    private double gajiPokok;
    private int jamKerja;
    private String departemen;

    public PegawaiTetap(String id, String nama, StatusPegawai status,
                        double gajiPokok, int jamKerja, String departemen) {
        super(id, nama, status);
        this.gajiPokok = gajiPokok;
        this.jamKerja = jamKerja;
        this.departemen = departemen;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + (jamKerja * 50000);
    }

    @Override
    public void cekStatus() {
        System.out.println("Pegawai Tetap Status: " + getStatus());
    }

    @Override
    public String getStatusInfo() {
        return "Tetap - " + getStatus();
    }
}

