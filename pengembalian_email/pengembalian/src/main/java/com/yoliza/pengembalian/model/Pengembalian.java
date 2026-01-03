package com.yoliza.pengembalian.model;

import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.UUID;

import com.yoliza.pengembalian.service.AnggotaService;
import com.yoliza.pengembalian.service.BukuService;
import com.yoliza.pengembalian.service.PeminjamanService;
import com.yoliza.pengembalian.vo.AnggotaVO;
import com.yoliza.pengembalian.vo.BukuVO;
import com.yoliza.pengembalian.vo.PeminjamanVO;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "pengembalian")
public class Pengembalian {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull(message = "ID peminjaman wajib diisi")
    @Column(nullable = false)
    private Long peminjamanId;

    @NotBlank(message = "Tanggal dikembalikan wajib diisi")
    @Column(nullable = false)
    private String tanggal_dikembalikan;

    @Min(value = 0, message = "Jumlah hari terlambat minimal 0")
    @Column(nullable = false)
    private Integer terlambat;

    @DecimalMin(value = "0.0", inclusive = true, message = "Denda tidak boleh negatif")
    @Column(nullable = false)
    private Double denda;

    @Email(message = "Email tidak valid")
    @NotBlank(message = "Email anggota wajib diisi")
    @Column(nullable = false)
    private String customerEmail;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PengembalianStatus status;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime processedAt;

    // ENUM status pengembalian
    public enum PengembalianStatus {
        REQUESTED, BORROWED, RETURNED, OVERDUE
    }

    // Constructor default
    public Pengembalian() {
        this.status = PengembalianStatus.REQUESTED;
        this.createdAt = LocalDateTime.now();
    }

    // Constructor custom
    public Pengembalian(Long peminjamanId, String tanggal_dikembalikan, Integer terlambat, Double denda, String customerEmail) {
        this();
        this.peminjamanId = peminjamanId;
        this.tanggal_dikembalikan = tanggal_dikembalikan;
        this.terlambat = terlambat;
        this.denda = denda;
        this.customerEmail = customerEmail;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // === GETTERS & SETTERS ===
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public Long getPeminjamanId() { return peminjamanId; }
    public void setPeminjamanId(Long peminjamanId) { this.peminjamanId = peminjamanId; }

    public String getTanggal_dikembalikan() { return tanggal_dikembalikan; }
    public void setTanggal_dikembalikan(String tanggal_dikembalikan) { this.tanggal_dikembalikan = tanggal_dikembalikan; }

    public Integer getTerlambat() { return terlambat; }
    public void setTerlambat(Integer terlambat) { this.terlambat = terlambat; }

    public Double getDenda() { return denda; }
    public void setDenda(Double denda) { this.denda = denda; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public PengembalianStatus getStatus() { return status; }
    public void setStatus(PengembalianStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getProcessedAt() { return processedAt; }
    public void setProcessedAt(LocalDateTime processedAt) { this.processedAt = processedAt; }

    // === GENERATE PESAN EMAIL ===
    public String getEmailMessage(PeminjamanService peminjamanService,
                                  BukuService bukuService,
                                  AnggotaService anggotaService) {
        DecimalFormat df = new DecimalFormat("#,##0.00");

        // 🔹 Ambil data peminjaman, buku, dan anggota dari microservice lain
        PeminjamanVO peminjaman = peminjamanService.findById(this.peminjamanId);
        BukuVO buku = bukuService.findById(peminjaman.getBukuId());
        AnggotaVO anggota = anggotaService.findById(peminjaman.getAnggotaId());

        double totalDenda = (terlambat != null && denda != null) ? (terlambat * denda) : 0.0;

        // 🔹 Susun isi email
        StringBuilder sb = new StringBuilder();
        sb.append("📚 Terima kasih telah melakukan pengembalian buku.\n\n");
        sb.append("=== DETAIL PENGEMBALIAN ===\n");
        sb.append("ID Pengembalian  : ").append(id).append("\n");
        sb.append("Tanggal Kembali  : ").append(tanggal_dikembalikan).append("\n");
        sb.append("Status           : ").append(status).append("\n");
        sb.append("Terlambat        : ").append(terlambat).append(" hari\n");
        sb.append("Denda per Hari   : Rp ").append(df.format(denda)).append("\n");
        sb.append("Total Denda      : Rp ").append(df.format(totalDenda)).append("\n\n");

        sb.append("=== DATA BUKU ===\n");
        sb.append("Judul            : ").append(buku.getJudul()).append("\n");
        sb.append("Pengarang        : ").append(buku.getPengarang()).append("\n");
        sb.append("Penerbit         : ").append(buku.getPenerbit()).append("\n");
        sb.append("Tahun Terbit     : ").append(buku.getTahun_terbit()).append("\n\n");

        sb.append("=== DATA ANGGOTA ===\n");
        sb.append("Nama             : ").append(anggota.getNama()).append("\n");
        sb.append("NIM              : ").append(anggota.getNim()).append("\n");
        sb.append("Alamat           : ").append(anggota.getAlamat()).append("\n");
        sb.append("Jenis Kelamin    : ").append(anggota.getJenis_kelamin()).append("\n\n");

        sb.append("Terima kasih telah mematuhi ketentuan perpustakaan.\n");
        sb.append("Salam hangat,\nPerpustakaan Digital 💡");

        return sb.toString();
    }

    @Override
    public String toString() {
        return "Pengembalian{" +
                "id=" + id +
                ", peminjamanId=" + peminjamanId +
                ", tanggal_dikembalikan='" + tanggal_dikembalikan + '\'' +
                ", terlambat=" + terlambat +
                ", denda=" + denda +
                ", customerEmail='" + customerEmail + '\'' +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", processedAt=" + processedAt +
                '}';
    }
}
