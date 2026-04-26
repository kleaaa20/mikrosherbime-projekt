package com.mikrosherbime.produktet;

import com.mikrosherbime.produktet.model.Produkt;
import com.mikrosherbime.produktet.repository.ProduktRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * INITIALIZER I TE DHENAVE - TedhenaFillestare
 *
 * SRP: Kjo klase ka vetem nje pergjegjesi:
 *      ngarkimin e te dhenave fillestare kur starton aplikacioni.
 *
 * Xhirohet automatikisht nga Spring Boot pas startimit.
 * Shton produkte demo per testim ne dashboard.
 */
@Component
public class TedhenaFillestare implements CommandLineRunner {

    private final ProduktRepository repository;

    @Autowired
    public TedhenaFillestare(ProduktRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        // Shto te dhena vetem nese baza eshte bosh
        if (repository.count() > 0) return;

        repository.save(new Produkt(
                "Laptop Dell XPS 15",
                "Laptop i performances se larte me ekran 15.6 inch OLED",
                1299.99, 25, "Elektronike"));

        repository.save(new Produkt(
                "iPhone 15 Pro",
                "Smartphone Apple me chip A17 Pro dhe kamera 48MP",
                999.00, 40, "Telefone"));

        repository.save(new Produkt(
                "Samsung TV 4K 55\"",
                "Televizor Smart 4K QLED me HDR dhe Dolby Atmos",
                799.50, 15, "Elektronike"));

        repository.save(new Produkt(
                "AirPods Pro 2",
                "Kufje wireless me noise cancellation aktiv",
                249.99, 60, "Aksesor"));

        repository.save(new Produkt(
                "Tastiere Mekanike Logitech",
                "Tastiere gaming mekanike me ndricim RGB",
                129.99, 35, "Aksesor"));

        repository.save(new Produkt(
                "Monitor LG UltraWide 34\"",
                "Monitor ultrawide 34 inch me rezolucion 3440x1440",
                549.00, 10, "Elektronike"));

        repository.save(new Produkt(
                "Karte Grafike RTX 4070",
                "GPU NVIDIA GeForce RTX 4070 me 12GB VRAM",
                599.99, 8, "Elektronike"));

        System.out.println("✅ Te dhenat fillestare u ngarkuan: 7 produkte");
    }
}
