package com.mikrosherbime.produktet.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * MODELI / ENTITETI - Produkt
 *
 * SRP: Kjo klase perfaqeson vetem strukturen e te dhenave
 *      te nje produkti ne database. Nuk permban logjike biznesi.
 *
 * Ruhet ne tabelen "produktet" te H2 database (in-memory).
 */
@Entity
@Table(name = "produktet")
public class Produkt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Emri nuk mund te jete bosh!")
    @Column(nullable = false)
    private String emri;

    @Column(length = 500)
    private String pershkrimi;

    @NotNull(message = "Cmimi eshte i detyrueshëm!")
    @Positive(message = "Cmimi duhet te jete pozitiv!")
    @Column(nullable = false)
    private Double cmimi;

    @NotNull(message = "Sasia eshte e detyrueshme!")
    @Min(value = 0, message = "Sasia nuk mund te jete negative!")
    @Column(nullable = false)
    private Integer sasia;

    @NotBlank(message = "Kategoria eshte e detyrueshme!")
    @Column(nullable = false)
    private String kategoria;

    @Column(nullable = false)
    private Boolean aktiv = true;

    // ── Konstruktoret ──────────────────────────────────
    public Produkt() {}

    public Produkt(String emri, String pershkrimi, Double cmimi,
                   Integer sasia, String kategoria) {
        this.emri       = emri;
        this.pershkrimi = pershkrimi;
        this.cmimi      = cmimi;
        this.sasia      = sasia;
        this.kategoria  = kategoria;
        this.aktiv      = true;
    }

    // ── Getters & Setters ──────────────────────────────
    public Long    getId()          { return id; }
    public void    setId(Long id)   { this.id = id; }

    public String  getEmri()              { return emri; }
    public void    setEmri(String emri)   { this.emri = emri; }

    public String  getPershkrimi()                    { return pershkrimi; }
    public void    setPershkrimi(String pershkrimi)   { this.pershkrimi = pershkrimi; }

    public Double  getCmimi()               { return cmimi; }
    public void    setCmimi(Double cmimi)   { this.cmimi = cmimi; }

    public Integer getSasia()               { return sasia; }
    public void    setSasia(Integer sasia)  { this.sasia = sasia; }

    public String  getKategoria()                   { return kategoria; }
    public void    setKategoria(String kategoria)   { this.kategoria = kategoria; }

    public Boolean getAktiv()               { return aktiv; }
    public void    setAktiv(Boolean aktiv)  { this.aktiv = aktiv; }
}
