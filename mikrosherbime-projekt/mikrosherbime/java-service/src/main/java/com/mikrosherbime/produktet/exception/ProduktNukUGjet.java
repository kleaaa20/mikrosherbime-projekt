package com.mikrosherbime.produktet.exception;

/**
 * EXCEPTION E PERSONALIZUAR - ProduktNukUGjet
 *
 * SRP: Kjo klase ka vetem nje pergjegjesi:
 *      sinjalizimin kur nje produkt nuk gjendet.
 *
 * OCP: Mund te shtojme exception te tjera (StokiBosh, CmimiGabim)
 *      pa modifikuar kete klase.
 */
public class ProduktNukUGjet extends RuntimeException {

    private final Long id;

    public ProduktNukUGjet(String mesazh) {
        super(mesazh);
        this.id = null;
    }

    public ProduktNukUGjet(Long id) {
        super("Produkti me ID " + id + " nuk u gjet!");
        this.id = id;
    }

    public Long getId() { return id; }
}
