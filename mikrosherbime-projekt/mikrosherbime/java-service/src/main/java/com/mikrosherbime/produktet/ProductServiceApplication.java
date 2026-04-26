package com.mikrosherbime.produktet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ============================================================
 * MIKROSHERBIMI 1 - Java Spring Boot
 * Product Service - Menaxhon produktet
 * Port: 8080  →  mvn spring-boot:run
 * ============================================================
 *
 * Parimet SOLID te aplikuara ne gjithe projektin:
 *
 *  SRP  - Single Responsibility Principle:
 *         Produkt       → modeli i te dhenave (entiteti)
 *         ProduktDTO    → transferimi i te dhenave (API)
 *         ProduktRepository → aksesi ne database
 *         ProduktSherbim    → logjika e biznesit (interface)
 *         ProduktSherbimImpl → implementimi konkret
 *         ProduktController → menaxhimi i kerkesave HTTP
 *
 *  OCP  - Open/Closed Principle:
 *         ProduktSherbim (interface) eshte e mbyllur per modifikim.
 *         Mund te shtosh ProduktSherbimCache, ProduktSherbimPremium
 *         pa prekur kodin ekzistues.
 *
 *  LSP  - Liskov Substitution Principle:
 *         Cdo implementim i ProduktSherbim mund te zevendesohet
 *         me tjetrin pa prishur funksionimin.
 *
 *  ISP  - Interface Segregation Principle:
 *         Interface-at jane te vogla dhe te fokusuara —
 *         vetem metodat e nevojshme.
 *
 *  DIP  - Dependency Inversion Principle:
 *         ProduktController varet nga ProduktSherbim (interface),
 *         jo nga ProduktSherbimImpl (implementimi konkret).
 *         Spring injekton varshmerine automatikisht.
 */
@SpringBootApplication
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║   ✅ Produkt Mikrosherbimi (Java) duke xhiruar!  ║");
        System.out.println("║   📦 URL: http://localhost:8080/api/produktet    ║");
        System.out.println("║   🔍 H2:  http://localhost:8080/h2-console       ║");
        System.out.println("╚══════════════════════════════════════════════════╝\n");
    }
}
