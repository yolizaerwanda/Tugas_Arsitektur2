package com.yoliza.pengembalian.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Data;

@Data
@Entity
public class Pengembalian {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long peminjamanId;
    private String tanggal_dikembalikan;
    private Integer terlambat;
    private Integer denda;

    @PrePersist
    @PreUpdate
    public void hitungDenda() {
        if (terlambat != null) {
            denda = terlambat * 5000;
        } else {
            denda = 0;
        }
    }
}
