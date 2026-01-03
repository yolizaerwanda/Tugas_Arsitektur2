package com.yoliza.rabbitmq;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PengembalianConsumerService {
    private final PengembalianRepository pengembalianRepository;
    private final EmailService emailService;

    public PengembalianConsumerService(PengembalianRepository pengembalianRepository, EmailService emailService) {
        this.pengembalianRepository = pengembalianRepository;
        this.emailService = emailService;
    }

    @RabbitListener(queues = "${app.rabbitmq.queue}")
    @Transactional
    public void receiveOrder(@Payload Pengembalian pengembalian) {
        try {
            System.out.println("Pengembalian received from RabbitMQ: " + pengembalian);

            // Update status pengembalian
            pengembalian.setStatus(Pengembalian.PengembalianStatus.PROCESSING);
            pengembalianRepository.save(pengembalian);
            
            // Simulasi proses bisnis
            processPengembalian(pengembalian);
            
            // Update status setelah selesai diproses
            pengembalian.setStatus(Pengembalian.PengembalianStatus.COMPLETED);
            pengembalian.setProcessedAt(java.time.LocalDateTime.now());
            pengembalianRepository.save(pengembalian);
            
            System.out.println("Pengembalian processed successfully: " + pengembalian.getId());

            emailService.sendEmail(
            pengembalian.getEmailAnggota(),
            "Pengembalian Confirmation - " + pengembalian.getId(),
            pengembalian.getEmailMessage()
            );
            
        } catch (Exception e) {     
            System.err.println("Error processing pengembalian: " + pengembalian.getId() + ", Error: " + e.getMessage());
            
            // Update status jika gagal
            pengembalian.setStatus(Pengembalian.PengembalianStatus.FAILED);
            pengembalianRepository.save(pengembalian);       
            // Bisa ditambahkan logic untuk retry atau dead letter queue
            throw new RuntimeException("Failed to process pengembalian", e);
        }
    }

    private void processPengembalian(Pengembalian pengembalian) {
        // Simulasi proses bisnis
        System.out.println("Processing pengembalian: " + pengembalian.getId());
        System.out.println("Sending confirmation email to: " + pengembalian.getEmailAnggota());
        
        // Simulasi delay processing
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }       

        System.out.println("Pengembalian processing completed: " + pengembalian.getId());
    }
}
