package com.yoliza.rabbitmq;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "pengembalians")
public class Pengembalian {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @NotBlank(message = "Nama buku wajib diisi")
    @Column(nullable = false)
    private String namaBuku;

    @NotBlank(message = "Tanggal peminjaman wajib diisi")
    @Column(nullable = false)
    private String tanggalPinjam;

    @NotBlank(message = "Tanggal kembalian wajib diisi")
    @Column(nullable = false)
    private String tanggalKembali;
    
    @NotNull(message = "Jika tidak ada keterlambatan maka isi dengan 0")
    @Column(nullable = false)
    private Integer terlambat;
    
    @Email(message = "Email harus valid")
    @NotBlank(message = "Email anggota diperlukan")
    @Column(nullable = false)
    private String emailAnggota;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PengembalianStatus status;

    @Column(updatable = false)
    private LocalDateTime createdAt;
    
    private LocalDateTime processedAt;

    // Enums
    public enum PengembalianStatus {
        PENDING, PROCESSING, COMPLETED, FAILED
    }
    
    // Constructors
    public Pengembalian() {
        this.status = PengembalianStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }
    
    public Pengembalian(String namaBuku, String tanggalPinjam, String tanggalKembali, Integer terlambat, String emailAnggota) {
        this();
        this.namaBuku = namaBuku;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalKembali = tanggalKembali;
        this.terlambat = terlambat;
        this.emailAnggota = emailAnggota;
    }

    // PrePersist callback
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    
    public String getNamaBuku() { return namaBuku; }
    public void setNamaBuku(String namaBuku) { this.namaBuku = namaBuku; }

    public String getTanggalPinjam() { return tanggalPinjam; }
    public void setTanggalPinjam(String tanggalPinjam) { this.tanggalPinjam = tanggalPinjam; }

    public String getTanggalKembali() { return tanggalKembali; }
    public void setTanggalKembali(String tanggalKembali) { this.tanggalKembali = tanggalKembali; }
    
    public Integer getTerlambat() { return terlambat; }
    public void setTerlambat(Integer terlambat) { this.terlambat = terlambat; }
    
    public String getEmailAnggota() { return emailAnggota; }
    public void setEmailAnggota(String emailAnggota) { this.emailAnggota = emailAnggota; }

    public PengembalianStatus getStatus() { return status; }
    public void setStatus(PengembalianStatus status) { this.status = status; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getProcessedAt() { return processedAt; }
    public void setProcessedAt(LocalDateTime processedAt) { this.processedAt = processedAt; }
    
    public String getEmailMessage() {
        DecimalFormat df = new DecimalFormat("#,##0.00");

        double denda = terlambat * 1000.0;

        StringBuilder sb = new StringBuilder();
        sb.append("Terima kasih telah melakukan pengembalian buku.\n\n");
        sb.append("Berikut informasi terkait pengembalian yang Anda lakukan:\n");
        sb.append("Id Kembalian         : ").append(id).append("\n");
        sb.append("Status               : ").append(status).append("\n");
        sb.append("Nama Buku            : ").append(namaBuku).append("\n");
        sb.append("Tanggal Peminjaman   : ").append(tanggalPinjam).append("\n");
        sb.append("Tanggal Pengembalian : ").append(tanggalKembali).append("\n");
        sb.append("Keterlambata         : ").append(terlambat).append("\n");
        sb.append("Denda                : Rp ").append(df.format(denda)).append("\n\n");
        sb.append("Pengembalian yang Anda lakukan sudah diproses dan selesai. Terima kasih!");

        return sb.toString();
    }

    @Override
    public String toString() {
        return "Pengembalian{" +
                "id=" + id +
                ", namaBuku='" + namaBuku + '\'' +
                ", tanggalPinjam='" + tanggalPinjam + '\'' +
                ", tanggalKembali='" + tanggalKembali + '\'' +
                ", terlambat=" + terlambat +
                ", emailAnggota='" + emailAnggota + '\'' +
                ", status=" + status +
                '}';
    }
}