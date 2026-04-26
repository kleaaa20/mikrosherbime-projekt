package com.mikrosherbime.produktet.repository;

import com.mikrosherbime.produktet.model.Produkt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * REPOSITORY - ProduktRepository
 *
 * DIP - Dependency Inversion Principle:
 *       Sherbimi varet nga kjo interface (abstraksion),
 *       jo nga implementimi konkret i JPA.
 *       Spring Data JPA gjeneron implementimin automatikisht.
 *
 * OCP - Open/Closed Principle:
 *       Mund te shtojme metoda te reja kerkimi pa modifikuar
 *       kodin ekzistues — thjesht deklarojme firmen e metodes.
 *
 * Metoda te trasheguara nga JpaRepository:
 *   findAll(), findById(), save(), deleteById(), existsById(), count()...
 */
@Repository
public interface ProduktRepository extends JpaRepository<Produkt, Long> {

    // Spring Data JPA gjeneron SQL automatikisht nga emri i metodes:

    /** SELECT * FROM produktet WHERE aktiv = true */
    List<Produkt> findByAktivTrue();

    /** SELECT * FROM produktet WHERE kategoria = ? */
    List<Produkt> findByKategoria(String kategoria);

    /** SELECT * FROM produktet WHERE kategoria = ? AND aktiv = true */
    List<Produkt> findByKategoriaAndAktivTrue(String kategoria);

    /** SELECT COUNT(*) > 0 FROM produktet WHERE emri = ? */
    boolean existsByEmri(String emri);
}
