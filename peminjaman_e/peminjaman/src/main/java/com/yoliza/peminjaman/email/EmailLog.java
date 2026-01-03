package com.yoliza.peminjaman.email;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class EmailLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long peminjamanId;
    private String emailTujuan;
    private String subject;
    private String message;
    private String status;
    private LocalDateTime waktuKirim;

    public EmailLog() {}

    public EmailLog(Long peminjamanId, String emailTujuan, String subject, String message, String status) {
        this.peminjamanId = peminjamanId;
        this.emailTujuan = emailTujuan;
        this.subject = subject;
        this.message = message;
        this.status = status;
        this.waktuKirim = LocalDateTime.now();
    }

    // Getter & Setter
    public Long getId() { return id; }
    public Long getPeminjamanId() { return peminjamanId; }
    public void setPeminjamanId(Long peminjamanId) { this.peminjamanId = peminjamanId; }
    public String getEmailTujuan() { return emailTujuan; }
    public void setEmailTujuan(String emailTujuan) { this.emailTujuan = emailTujuan; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getWaktuKirim() { return waktuKirim; }
    public void setWaktuKirim(LocalDateTime waktuKirim) { this.waktuKirim = waktuKirim; }
}
