package com.mikrosherbime.produktet.dto;

/**
 * API RESPONSE WRAPPER - ApiPergjigje
 *
 * SRP: Kjo klase ka nje pergjegjesi: pergjigjja standarte e API-t.
 *
 * Te gjitha pergjigjet e API-t kane te njejten strukture JSON:
 * {
 *   "sukses": true/false,
 *   "mesazh": "...",
 *   "te_dhenat": { ... }
 * }
 *
 * OCP: Perdor generic <T> per te mbeshetur cdo lloj te dhene
 *      pa modifikuar kete klase.
 */
public class ApiPergjigje<T> {

    private boolean sukses;
    private String  mesazh;
    private T       te_dhenat;

    // ── Konstruktoret ──────────────────────────────────
    public ApiPergjigje() {}

    public ApiPergjigje(boolean sukses, String mesazh, T te_dhenat) {
        this.sukses     = sukses;
        this.mesazh     = mesazh;
        this.te_dhenat  = te_dhenat;
    }

    // ── Factory Methods (metoda statike ndertimi) ──────
    public static <T> ApiPergjigje<T> sukses(T te_dhenat, String mesazh) {
        return new ApiPergjigje<>(true, mesazh, te_dhenat);
    }

    public static <T> ApiPergjigje<T> gabim(String mesazh) {
        return new ApiPergjigje<>(false, mesazh, null);
    }

    // ── Getters & Setters ──────────────────────────────
    public boolean isSukses()               { return sukses; }
    public void    setSukses(boolean s)     { this.sukses = s; }

    public String  getMesazh()              { return mesazh; }
    public void    setMesazh(String m)      { this.mesazh = m; }

    public T       getTe_dhenat()           { return te_dhenat; }
    public void    setTe_dhenat(T t)        { this.te_dhenat = t; }
}
