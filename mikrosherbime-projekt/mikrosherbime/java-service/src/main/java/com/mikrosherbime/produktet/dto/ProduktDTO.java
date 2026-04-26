package com.mikrosherbime.produktet.dto;

/**
 * DATA TRANSFER OBJECT - ProduktDTO
 *
 * SRP: Kjo klase ka nje pergjegjesi te vetme:
 *      transferimin e te dhenave midis API-t dhe klientit.
 *      Nuk eshte i njejte me modelin Produkt (entitetin JPA).
 *
 * Avantazhet e DTO:
 *  - Kontrollojme saktesisht cfare i dergojme klientit
 *  - Mund te kemi fusha shtese (p.sh. llogaritje) pa ndikuar DB-ne
 *  - Siguri: nuk ekspozojme fushat e brendshme te entitetit
 */
public class ProduktDTO {

    private Long    id;
    private String  emri;
    private String  pershkrimi;
    private Double  cmimi;
    private Integer sasia;
    private String  kategoria;
    private Boolean aktiv;

    // ── Konstruktoret ──────────────────────────────────
    public ProduktDTO() {}

    public ProduktDTO(Long id, String emri, String pershkrimi,
                      Double cmimi, Integer sasia,
                      String kategoria, Boolean aktiv) {
        this.id         = id;
        this.emri       = emri;
        this.pershkrimi = pershkrimi;
        this.cmimi      = cmimi;
        this.sasia      = sasia;
        this.kategoria  = kategoria;
        this.aktiv      = aktiv;
    }

    // ── Getters & Setters ──────────────────────────────
    public Long    getId()                { return id; }
    public void    setId(Long id)         { this.id = id; }

    public String  getEmri()              { return emri; }
    public void    setEmri(String e)      { this.emri = e; }

    public String  getPershkrimi()            { return pershkrimi; }
    public void    setPershkrimi(String p)    { this.pershkrimi = p; }

    public Double  getCmimi()             { return cmimi; }
    public void    setCmimi(Double c)     { this.cmimi = c; }

    public Integer getSasia()             { return sasia; }
    public void    setSasia(Integer s)    { this.sasia = s; }

    public String  getKategoria()             { return kategoria; }
    public void    setKategoria(String k)     { this.kategoria = k; }

    public Boolean getAktiv()             { return aktiv; }
    public void    setAktiv(Boolean a)    { this.aktiv = a; }
}
