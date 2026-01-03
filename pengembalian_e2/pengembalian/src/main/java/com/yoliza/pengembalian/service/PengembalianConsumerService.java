package com.yoliza.pengembalian.service;

import com.yoliza.pengembalian.config.RabbitMQConfig;
import com.yoliza.pengembalian.model.EmailMessage;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PengembalianConsumerService {

    @Autowired
    private EmailService emailService;

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receiveMessage(EmailMessage emailMessage) {
        System.out.println("📩 Pesan diterima dari RabbitMQ untuk " + emailMessage.getEmailPenerima());
        emailService.sendEmail(emailMessage);
    }
}
