package com.yoliza.rabbitmq;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@RestController
@RequestMapping("/api/pengembalians")
public class PengembalianController {
    private final PengembalianProducerService pengembalianProducerService;
    private final PengembalianRepository pengembalianRepository;

    public PengembalianController(PengembalianProducerService pengembalianProducerService, PengembalianRepository pengembalianRepository) {
        this.pengembalianProducerService = pengembalianProducerService;
        this.pengembalianRepository = pengembalianRepository;
    }

    @PostMapping
    public ResponseEntity<Pengembalian> createOrder(@Valid @RequestBody PengembalianRequest pengembalianRequest) {
        Pengembalian pengembalian = new Pengembalian(
            pengembalianRequest.getNamaBuku(),
            pengembalianRequest.getTanggalPinjam(),
            pengembalianRequest.getTanggalKembali(),
            pengembalianRequest.getTerlambat(),
            pengembalianRequest.getEmailAnggota()
        );
        
        Pengembalian savedPengembalian = pengembalianProducerService.createAndSendPengembalian(pengembalian);
        return ResponseEntity.ok(savedPengembalian);
    }

    @GetMapping
    public ResponseEntity<List<Pengembalian>> getAllPengembalians() {
        return ResponseEntity.ok(pengembalianRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pengembalian> getPengembalianById(@PathVariable UUID id) {
        return pengembalianRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Pengembalian>> getPengembalianByStatus(@PathVariable Pengembalian.PengembalianStatus status) {
        return ResponseEntity.ok(pengembalianRepository.findByStatus(status));
    }

    @GetMapping("/anggota/{email}")
    public ResponseEntity<List<Pengembalian>> getPengembaliansByAnggota(@PathVariable String email) {
        return ResponseEntity.ok(pengembalianRepository.findByEmailAnggota(email));
    }
}

// DTO untuk request
class PengembalianRequest {
    
    @NotBlank(message = "Nama buku wajib diisi")
    private String namaBuku;

    @NotBlank(message = "Tanggal peminjaman wajib diisi")
    private String tanggalPinjam;

    @NotBlank(message = "Tanggal kembalian wajib diisi")
    private String tanggalKembali;
    
    @NotNull(message = "Jika tidak ada keterlambatan maka isi dengan 0")
    private Integer terlambat;
    
    @Email(message = "Email harus valid")
    @NotBlank(message = "Email anggota diperlukan")
    private String emailAnggota;
    
    // Getters and Setters
    public String getNamaBuku() { return namaBuku; }
    public void setNamaBuku(String namaBuku) { this.namaBuku = namaBuku; }

    public String getTanggalPinjam() { return tanggalPinjam; }
    public void setTanggalPinjam(String tanggalPinjam) { this.tanggalPinjam = tanggalPinjam; }

    public String getTanggalKembali() { return tanggalKembali; }
    public void setTanggalKembali(String tanggalKembali) { this.tanggalKembali = tanggalKembali; }
    
    public Integer getTerlambat() { return terlambat; }
    public void setTerlambat(Integer terlambat) { this.terlambat = terlambat; }
    
    public String getEmailAnggota() { return emailAnggota; }
    public void setEmailAnggota(String emailAnggota) { this.emailAnggota = emailAnggota; }
}
