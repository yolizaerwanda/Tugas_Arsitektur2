package com.yoliza.pengembalian.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.yoliza.pengembalian.model.EmailMessage;
import com.yoliza.pengembalian.model.Pengembalian;
import com.yoliza.pengembalian.repository.PengembalianRepository;
import com.yoliza.pengembalian.vo.Anggota;
import com.yoliza.pengembalian.vo.Buku;
import com.yoliza.pengembalian.vo.Peminjaman;
import com.yoliza.pengembalian.vo.ResponseTemplate;

@Service
public class PengembalianService {
    @Autowired
    private PengembalianRepository pengembalianRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private PengembalianProducerService producerService;

    public List<Pengembalian> getAllPengembalians() {
        return pengembalianRepository.findAll();
    }
    public Pengembalian getPengembalianById(long id) {
        return pengembalianRepository.findById(id).orElse(null);
    }
    public Pengembalian createPengembalian(Pengembalian pengembalian) {
        return pengembalianRepository.save(pengembalian);
    }
    public void deletePengembalian(Long id) {
        pengembalianRepository.deleteById(id);
    }
    public List<ResponseTemplate> getPengembalianWithPeminjamanById(Long id){
        List<ResponseTemplate> responseList = new ArrayList<>();
        Pengembalian pengembalian = getPengembalianById(id);
        Peminjaman peminjaman = restTemplate.getForObject("http://localhost:8086/api/peminjaman/"
                + pengembalian.getPeminjamanId(), Peminjaman.class);
        Buku buku = restTemplate.getForObject("http://localhost:8085/api/buku/"
                + peminjaman.getBukuId(), Buku.class);
        Anggota anggota = restTemplate.getForObject("http://localhost:8084/api/anggota/"
                + peminjaman.getAnggotaId(), Anggota.class);
        ResponseTemplate vo = new ResponseTemplate();
        vo.setPengembalian(pengembalian);
        vo.setPeminjaman(peminjaman);
        vo.setBuku(buku);
        vo.setAnggota(anggota);
        responseList.add(vo);
        return responseList;
    }

    public Pengembalian simpanPengembalian(Pengembalian pengembalian) {
        Pengembalian saved = pengembalianRepository.save(pengembalian);
        List<ResponseTemplate> responseList = getPengembalianWithPeminjamanById(saved.getId());
        ResponseTemplate response = responseList.get(0);

        Anggota anggota = response.getAnggota();
        Buku buku = response.getBuku();
        Peminjaman peminjaman = response.getPeminjaman();

        // Buat pesan email
        EmailMessage msg = new EmailMessage(
                anggota.getNim() + "yolizaerwanda01@gmail.com",     // pastikan ada di entity
                anggota.getNama(),
                anggota.getAlamat(),
                anggota.getJenis_kelamin(),
                buku.getJudul(),
                buku.getPengarang(),
                buku.getPenerbit(),
                buku.getTahun_terbit().toString(),
                peminjaman.getTanggal_pinjam().toString(),
                peminjaman.getTanggal_kembali().toString(),
                saved.getTanggal_dikembalikan().toString(),
                saved.getTerlambat(),
                saved.getDenda().toString(),
                "Sudah dikembalikan"
        );

        // Kirim ke RabbitMQ
        producerService.sendEmailMessage(msg);

        return saved;
    }

}
