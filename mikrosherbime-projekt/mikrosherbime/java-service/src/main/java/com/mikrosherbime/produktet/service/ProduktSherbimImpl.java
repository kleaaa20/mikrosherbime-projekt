package com.mikrosherbime.produktet.service;

import com.mikrosherbime.produktet.dto.ProduktDTO;
import com.mikrosherbime.produktet.exception.ProduktNukUGjet;
import com.mikrosherbime.produktet.model.Produkt;
import com.mikrosherbime.produktet.repository.ProduktRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * ============================================================
 * IMPLEMENTIMI I SHERBIMIT - ProduktSherbimImpl
 * ============================================================
 *
 * SRP — Single Responsibility Principle
 * ─────────────────────────────────────
 * Kjo klase ka VETEM nje pergjegjesi: logjiken e biznesit
 * per produktet. Nuk merret me HTTP (Controller ben ate),
 * nuk merret me DB (Repository ben ate).
 *
 * DIP — Dependency Inversion Principle
 * ─────────────────────────────────────
 * Varet nga:
 *   ProduktSherbim   (interface) — jo nga vete (implementim)
 *   ProduktRepository (interface JPA) — jo nga implementimi konkret
 *
 * Spring injekton automatikisht implementimet konkrete
 * permes Constructor Injection.
 *
 * OCP — Open/Closed Principle
 * ───────────────────────────
 * Implementon ProduktSherbim (interface).
 * Mund te krijohet ProduktSherbimCache duke implementuar
 * te njejten interface, pa modifikuar kete klase.
 * ============================================================
 */
@Service
public class ProduktSherbimImpl implements ProduktSherbim {

    // DIP: Varet nga INTERFACE, jo nga implementimi konkret
    private final ProduktRepository produktRepository;

    // Constructor Injection — praktika me e mire per DIP
    @Autowired
    public ProduktSherbimImpl(ProduktRepository produktRepository) {
        this.produktRepository = produktRepository;
    }

    // ── LEXIM ──────────────────────────────────────────────

    @Override
    public List<ProduktDTO> merreTeGjitha() {
        return produktRepository.findAll()
                .stream()
                .map(this::konvertoNeDTO)    // SRP: konvertimi si metode private
                .collect(Collectors.toList());
    }

    @Override
    public ProduktDTO merreNgaId(Long id) {
        Produkt p = produktRepository.findById(id)
                .orElseThrow(() -> new ProduktNukUGjet(
                        "Produkti me ID " + id + " nuk u gjet!"));
        return konvertoNeDTO(p);
    }

    @Override
    public List<ProduktDTO> merreAktive() {
        return produktRepository.findByAktivTrue()
                .stream()
                .map(this::konvertoNeDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProduktDTO> kerkoSipasKategorise(String kategoria) {
        return produktRepository.findByKategoria(kategoria)
                .stream()
                .map(this::konvertoNeDTO)
                .collect(Collectors.toList());
    }

    // ── SHKRIM ─────────────────────────────────────────────

    @Override
    public ProduktDTO krijo(ProduktDTO dto) {
        Produkt p = konvertoNeEntitet(dto);
        Produkt i_ruajtur = produktRepository.save(p);
        return konvertoNeDTO(i_ruajtur);
    }

    @Override
    public ProduktDTO perditeso(Long id, ProduktDTO dto) {
        Produkt ekzistues = produktRepository.findById(id)
                .orElseThrow(() -> new ProduktNukUGjet(
                        "Produkti me ID " + id + " nuk u gjet!"));

        // Perditeso vetem fushat e dhenura
        if (dto.getEmri()       != null) ekzistues.setEmri(dto.getEmri());
        if (dto.getPershkrimi() != null) ekzistues.setPershkrimi(dto.getPershkrimi());
        if (dto.getCmimi()      != null) ekzistues.setCmimi(dto.getCmimi());
        if (dto.getSasia()      != null) ekzistues.setSasia(dto.getSasia());
        if (dto.getKategoria()  != null) ekzistues.setKategoria(dto.getKategoria());
        if (dto.getAktiv()      != null) ekzistues.setAktiv(dto.getAktiv());

        return konvertoNeDTO(produktRepository.save(ekzistues));
    }

    @Override
    public void fshij(Long id) {
        if (!produktRepository.existsById(id)) {
            throw new ProduktNukUGjet("Produkti me ID " + id + " nuk u gjet!");
        }
        produktRepository.deleteById(id);
    }

    // ── LOGJIKE BIZNESI ────────────────────────────────────

    @Override
    public boolean kontrolloDisponibilitetin(Long id, int sasiaKerkuar) {
        Produkt p = produktRepository.findById(id)
                .orElseThrow(() -> new ProduktNukUGjet(
                        "Produkti me ID " + id + " nuk u gjet!"));
        return p.getAktiv() && p.getSasia() >= sasiaKerkuar;
    }

    // ── KONVERTIM PRIVATE (SRP: nje vend per konvertim) ────

    private ProduktDTO konvertoNeDTO(Produkt p) {
        return new ProduktDTO(
                p.getId(), p.getEmri(), p.getPershkrimi(),
                p.getCmimi(), p.getSasia(), p.getKategoria(), p.getAktiv()
        );
    }

    private Produkt konvertoNeEntitet(ProduktDTO dto) {
        return new Produkt(
                dto.getEmri(), dto.getPershkrimi(), dto.getCmimi(),
                dto.getSasia(), dto.getKategoria()
        );
    }
}
