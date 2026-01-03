package com.yoliza.peminjaman.email;

import java.time.LocalDateTime;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.yoliza.peminjaman.dto.EmailRequest;

@Service
public class EmailService {

    @RabbitListener(queues = "email.queue")
public void consume(EmailRequest request) {
    EmailLog log = emailLogRepository.findByPeminjamanId(request.getPeminjamanId()).orElse(null);

    try {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(request.getTo());
        message.setSubject(request.getSubject());
        message.setText(request.getText());
        mailSender.send(message);

        if (log != null) {
            log.setStatus("SENT");
            log.setWaktuKirim(LocalDateTime.now());
            emailLogRepository.save(log);
        }
        System.out.println("✅ Email terkirim ke " + request.getTo());
    } catch (Exception e) {
        if (log != null) {
            log.setStatus("FAILED");
            emailLogRepository.save(log);
        }
        System.out.println("❌ Gagal kirim email ke " + request.getTo());
    }
}

}
