package com.yoliza.peminjaman.email;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmailLogRepository extends JpaRepository<EmailLog, Long> {
    Optional<EmailLog> findByPeminjamanId(Long peminjamanId);
}
