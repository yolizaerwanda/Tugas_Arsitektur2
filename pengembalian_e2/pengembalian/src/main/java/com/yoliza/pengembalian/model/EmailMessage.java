package com.yoliza.pengembalian.model;

import java.io.Serializable;

public class EmailMessage implements Serializable {
    private String emailPenerima;
    private String namaAnggota;
    private String alamatAnggota;
    private String jenisKelamin;
    private String judulBuku;
    private String pengarang;
    private String penerbit;
    private String tahunTerbit;
    private String tanggalPinjam;
    private String tanggalKembali;
    private String tanggalDikembalikan;
    private int terlambat;
    private double denda;
    private String statusPengembalian;

    public EmailMessage() {}

    public EmailMessage(String emailPenerima,
                        String namaAnggota,
                        String alamatAnggota,
                        String jenisKelamin,
                        String judulBuku,
                        String pengarang,
                        String penerbit,
                        String tahunTerbit,
                        String tanggalPinjam,
                        String tanggalKembali,
                        String tanggalDikembalikan,
                        int terlambat,
                        double denda,
                        String statusPengembalian) {
        this.emailPenerima = emailPenerima;
        this.namaAnggota = namaAnggota;
        this.alamatAnggota = alamatAnggota;
        this.jenisKelamin = jenisKelamin;
        this.judulBuku = judulBuku;
        this.pengarang = pengarang;
        this.penerbit = penerbit;
        this.tahunTerbit = tahunTerbit;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalKembali = tanggalKembali;
        this.tanggalDikembalikan = tanggalDikembalikan;
        this.terlambat = terlambat;
        this.denda = denda;
        this.statusPengembalian = statusPengembalian;
    }

    // Getter dan Setter
    public String getEmailPenerima() {
        return emailPenerima;
    }

    public void setEmailPenerima(String emailPenerima) {
        this.emailPenerima = emailPenerima;
    }

    public String getNamaAnggota() {
        return namaAnggota;
    }

    public void setNamaAnggota(String namaAnggota) {
        this.namaAnggota = namaAnggota;
    }

    public String getAlamatAnggota() {
        return alamatAnggota;
    }

    public void setAlamatAnggota(String alamatAnggota) {
        this.alamatAnggota = alamatAnggota;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public String getJudulBuku() {
        return judulBuku;
    }

    public void setJudulBuku(String judulBuku) {
        this.judulBuku = judulBuku;
    }

    public String getPengarang() {
        return pengarang;
    }

    public void setPengarang(String pengarang) {
        this.pengarang = pengarang;
    }

    public String getPenerbit() {
        return penerbit;
    }

    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }

    public String getTahunTerbit() {
        return tahunTerbit;
    }

    public void setTahunTerbit(String tahunTerbit) {
        this.tahunTerbit = tahunTerbit;
    }

    public String getTanggalPinjam() {
        return tanggalPinjam;
    }

    public void setTanggalPinjam(String tanggalPinjam) {
        this.tanggalPinjam = tanggalPinjam;
    }

    public String getTanggalKembali() {
        return tanggalKembali;
    }

    public void setTanggalKembali(String tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

    public String getTanggalDikembalikan() {
        return tanggalDikembalikan;
    }

    public void setTanggalDikembalikan(String tanggalDikembalikan) {
        this.tanggalDikembalikan = tanggalDikembalikan;
    }

    public int getTerlambat() {
        return terlambat;
    }

    public void setTerlambat(int terlambat) {
        this.terlambat = terlambat;
    }

    public double getDenda() {
        return denda;
    }

    public void setDenda(double denda) {
        this.denda = denda;
    }

    public String getStatusPengembalian() {
        return statusPengembalian;
    }

    public void setStatusPengembalian(String statusPengembalian) {
        this.statusPengembalian = statusPengembalian;
    }
}
