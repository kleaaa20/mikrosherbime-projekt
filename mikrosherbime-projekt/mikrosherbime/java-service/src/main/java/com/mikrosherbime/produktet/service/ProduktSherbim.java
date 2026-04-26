package com.mikrosherbime.produktet.service;

import com.mikrosherbime.produktet.dto.ProduktDTO;
import java.util.List;

/**
 * ============================================================
 * INTERFACE E SHERBIMIT - ProduktSherbim
 * ============================================================
 *
 * OCP — Open/Closed Principle  ★ PARIMI KRYESOR KETU ★
 * ─────────────────────────────────────────────────────
 * Kjo interface eshte:
 *   ✅ E MBYLLUR per modifikim  → nuk e ndryshojme kontraten
 *   ✅ E HAPUR   per zgjerim   → shtojme implementime te reja
 *
 * Shembull:
 *   ProduktSherbimImpl     → implementimi standard (aktual)
 *   ProduktSherbimCache    → implementim me cache (mund te shtosh)
 *   ProduktSherbimPremium  → implementim per produkte premium (mund te shtosh)
 *
 *   Asnje nga keto nuk prek kete interface ose Controller-in.
 *   Spring injekton implementimin e zgjedhur automatikisht (DIP).
 *
 * DIP — Dependency Inversion Principle
 * ─────────────────────────────────────
 * ProduktController varet nga kjo interface (abstraksion),
 * JO nga ProduktSherbimImpl (implementimi konkret).
 * ============================================================
 */
public interface ProduktSherbim {

    /** Merr te gjitha produktet */
    List<ProduktDTO> merreTeGjitha();

    /** Merr nje produkt sipas ID — hedh exception nese nuk ekziston */
    ProduktDTO merreNgaId(Long id);

    /** Krijo produkt te ri ne database */
    ProduktDTO krijo(ProduktDTO produktDTO);

    /** Perditeso produkt ekzistues */
    ProduktDTO perditeso(Long id, ProduktDTO produktDTO);

    /** Fshij produkt nga database */
    void fshij(Long id);

    /** Merr vetem produktet aktive */
    List<ProduktDTO> merreAktive();

    /** Kerko produkte sipas kategorise */
    List<ProduktDTO> kerkoSipasKategorise(String kategoria);

    /** Kontrollo nese nje produkt ka sasi te mjaftueshme */
    boolean kontrolloDisponibilitetin(Long id, int sasiaKerkuar);
}
