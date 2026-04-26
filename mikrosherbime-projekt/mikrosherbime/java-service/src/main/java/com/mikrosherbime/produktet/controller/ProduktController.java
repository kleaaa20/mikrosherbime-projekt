package com.mikrosherbime.produktet.controller;

import com.mikrosherbime.produktet.dto.ApiPergjigje;
import com.mikrosherbime.produktet.dto.ProduktDTO;
import com.mikrosherbime.produktet.service.ProduktSherbim;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ============================================================
 * REST CONTROLLER - ProduktController
 * ============================================================
 *
 * SRP — Single Responsibility Principle
 * ─────────────────────────────────────
 * Kjo klase ka VETEM nje pergjegjesi:
 * menaxhimin e kerkesave dhe pergjigjet HTTP.
 * Nuk permban logjike biznesi — ajo eshte ne ProduktSherbim.
 *
 * DIP — Dependency Inversion Principle
 * ─────────────────────────────────────
 * Varet nga ProduktSherbim (INTERFACE),
 * jo nga ProduktSherbimImpl (implementimi konkret).
 *
 * Spring injekton implementimin automatikisht — nese do
 * te ndryshojme implementimin (p.sh. me cache), Controller-i
 * nuk ndryshohet aspak.
 *
 * Endpoints:
 *   GET    /api/produktet                      → lista e produkteve
 *   GET    /api/produktet/{id}                 → produkt sipas ID
 *   POST   /api/produktet                      → krijo produkt
 *   PUT    /api/produktet/{id}                 → perditeso produkt
 *   DELETE /api/produktet/{id}                 → fshij produkt
 *   GET    /api/produktet/aktive               → vetem aktive
 *   GET    /api/produktet/kategoria/{kat}      → sipas kategorise
 *   GET    /api/produktet/{id}/disponibiliteti → kontrollo stock
 *   GET    /api/produktet/health               → health check
 * ============================================================
 */
@RestController
@RequestMapping("/api/produktet")
@CrossOrigin(origins = "*")  // Lejon kerkesa nga frontendi (CORS)
public class ProduktController {

    // DIP: Varet nga INTERFACE, jo nga implementimi
    private final ProduktSherbim produktSherbim;

    // Constructor Injection (praktika me e mire)
    @Autowired
    public ProduktController(ProduktSherbim produktSherbim) {
        this.produktSherbim = produktSherbim;
    }

    // ── GET /api/produktet ─────────────────────────────────
    @GetMapping
    public ResponseEntity<ApiPergjigje<List<ProduktDTO>>> merreTeGjitha() {
        List<ProduktDTO> lista = produktSherbim.merreTeGjitha();
        return ResponseEntity.ok(
                ApiPergjigje.sukses(lista, "Produktet u moren me sukses"));
    }

    // ── GET /api/produktet/aktive ──────────────────────────
    @GetMapping("/aktive")
    public ResponseEntity<ApiPergjigje<List<ProduktDTO>>> merreAktive() {
        return ResponseEntity.ok(
                ApiPergjigje.sukses(produktSherbim.merreAktive(), "Produktet aktive"));
    }

    // ── GET /api/produktet/kategoria/{kategoria} ───────────
    @GetMapping("/kategoria/{kategoria}")
    public ResponseEntity<ApiPergjigje<List<ProduktDTO>>> sipasKategorise(
            @PathVariable String kategoria) {
        return ResponseEntity.ok(
                ApiPergjigje.sukses(
                        produktSherbim.kerkoSipasKategorise(kategoria),
                        "Produktet ne kategorine: " + kategoria));
    }

    // ── GET /api/produktet/{id} ────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<ApiPergjigje<ProduktDTO>> merreNgaId(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiPergjigje.sukses(produktSherbim.merreNgaId(id), "Produkti u gjet"));
    }

    // ── GET /api/produktet/{id}/disponibiliteti?sasia=X ───
    @GetMapping("/{id}/disponibiliteti")
    public ResponseEntity<ApiPergjigje<Boolean>> kontrolloDisponibilitetin(
            @PathVariable Long id,
            @RequestParam int sasia) {
        boolean disponibel = produktSherbim.kontrolloDisponibilitetin(id, sasia);
        String msg = disponibel
                ? "Produkti eshte ne dispozicion"
                : "Sasia e kerkuar nuk eshte ne stok";
        return ResponseEntity.ok(ApiPergjigje.sukses(disponibel, msg));
    }

    // ── POST /api/produktet ────────────────────────────────
    @PostMapping
    public ResponseEntity<ApiPergjigje<ProduktDTO>> krijo(
            @RequestBody ProduktDTO produktDTO) {
        ProduktDTO i_krijuar = produktSherbim.krijo(produktDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiPergjigje.sukses(i_krijuar, "Produkti u krijua me sukses!"));
    }

    // ── PUT /api/produktet/{id} ────────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<ApiPergjigje<ProduktDTO>> perditeso(
            @PathVariable Long id,
            @RequestBody ProduktDTO produktDTO) {
        return ResponseEntity.ok(
                ApiPergjigje.sukses(
                        produktSherbim.perditeso(id, produktDTO),
                        "Produkti u perditesua me sukses!"));
    }

    // ── DELETE /api/produktet/{id} ─────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiPergjigje<Void>> fshij(@PathVariable Long id) {
        produktSherbim.fshij(id);
        return ResponseEntity.ok(
                ApiPergjigje.sukses(null, "Produkti u fshi me sukses!"));
    }

    // ── GET /api/produktet/health ──────────────────────────
    @GetMapping("/health")
    public ResponseEntity<ApiPergjigje<String>> healthCheck() {
        return ResponseEntity.ok(
                ApiPergjigje.sukses("OK", "Product Service po funksionon!"));
    }
}
