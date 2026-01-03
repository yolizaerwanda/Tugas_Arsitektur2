package com.yoliza.rabbitmq;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final PengembalianProducerService pengembalianProducerService;

    public DataInitializer(PengembalianProducerService pengembalianProducerService) {
        this.pengembalianProducerService = pengembalianProducerService;
    }

    @Override
    public void run(String... args) throws Exception {
        // Data sample untuk testing
        Pengembalian pengembalian1 = new Pengembalian("Ceria", "27-07-2025", "27-08-2025", 0, "yolizaerwanda01@gmail.com");
        Pengembalian pengembalian2 = new Pengembalian("Sejarah", "07-07-2025", "07-08-2025", 1, "yolizaerwanda01@gmail.com");
        Pengembalian pengembalian3 = new Pengembalian("IT", "01-01-2025", "01-02-2025", 7, "yolizaerwanda01@gmail.com");
        
        pengembalianProducerService.createAndSendPengembalian(pengembalian1);
        pengembalianProducerService.createAndSendPengembalian(pengembalian2);
        pengembalianProducerService.createAndSendPengembalian(pengembalian3);
        
        System.out.println("Sample data initialized");
    }
}
