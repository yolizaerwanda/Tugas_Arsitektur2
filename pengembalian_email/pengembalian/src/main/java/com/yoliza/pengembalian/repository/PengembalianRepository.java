package com.yoliza.pengembalian.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yoliza.pengembalian.model.Pengembalian;

@Repository
public interface PengembalianRepository extends JpaRepository<Pengembalian, UUID>{
    List<Pengembalian> findByStatus(Pengembalian.PengembalianStatus status);
    List<Pengembalian> findByCustomerEmail(String customerEmail);
}
