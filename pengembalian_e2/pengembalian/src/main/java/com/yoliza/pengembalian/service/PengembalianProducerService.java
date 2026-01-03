package com.yoliza.pengembalian.service;

import com.yoliza.pengembalian.config.RabbitMQConfig;
import com.yoliza.pengembalian.model.EmailMessage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PengembalianProducerService {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendEmailMessage(EmailMessage emailMessage) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, emailMessage);
        System.out.println("📤 Pesan dikirim ke RabbitMQ: " + emailMessage.getJudulBuku());
    }
}
