package com.yoliza.pengembalian.service;

import com.yoliza.pengembalian.model.EmailMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(EmailMessage emailMessage) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(emailMessage.getEmailPenerima());
        message.setSubject("Konfirmasi Pengembalian Buku");
        message.setText(
                "Halo " + emailMessage.getNamaAnggota() + ",\n\n" +
                "Terima kasih telah mengembalikan buku.\n" +
                "📘 Judul Buku: " + emailMessage.getJudulBuku() + "\n" +
                "📅 Tanggal Pinjam: " + emailMessage.getTanggalPinjam() + "\n" +
                "📅 Tanggal Kembali: " + emailMessage.getTanggalKembali() + "\n" +
                "Status: " + emailMessage.getStatusPengembalian() + "\n\n" +
                "Salam,\nPerpustakaan Kampus"
        );

        mailSender.send(message);
        System.out.println("✅ Email terkirim ke " + emailMessage.getEmailPenerima());
    }
}
