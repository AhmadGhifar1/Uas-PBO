/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.pbo;

/**
 *
 * @author mat
 */
public abstract class Pegawai implements CekStatus {
    private String idPegawai;
    private String nama;
    private StatusPegawai status;

    public Pegawai(String idPegawai, String nama, StatusPegawai status) {
        this.idPegawai = idPegawai;
        this.nama = nama;
        this.status = status;
    }

    public abstract double hitungGaji();

    // Enkapsulasi
    public String getIdPegawai() { return idPegawai; }
    public String getNama() { return nama; }
    public StatusPegawai getStatus() { return status; }

    public void setNama(String nama) { this.nama = nama; }
    public void setStatus(StatusPegawai status) { this.status = status; }

    public void tampilkanData() {
        System.out.println("ID Pegawai : " + idPegawai);
        System.out.println("Nama       : " + nama);
        System.out.println("Status     : " + status);
    }
}

