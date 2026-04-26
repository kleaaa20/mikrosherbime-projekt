package com.mikrosherbime.produktet.exception;

import com.mikrosherbime.produktet.dto.ApiPergjigje;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * TRAJTUES GLOBAL I GABIMEVE - GabimTrajtues
 *
 * SRP: Kjo klase ka nje pergjegjesi: trajtimin e exception-eve
 *      dhe kthimin e pergjigjes se duhur HTTP.
 *
 * OCP: Shtohen @ExceptionHandler te reja per exception te reja
 *      pa modifikuar Controller-at ekzistues.
 */
@RestControllerAdvice
public class GabimTrajtues {

    /** 404 - Produkti nuk u gjet */
    @ExceptionHandler(ProduktNukUGjet.class)
    public ResponseEntity<ApiPergjigje<Void>> trajtoProduktNukUGjet(
            ProduktNukUGjet ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiPergjigje.gabim(ex.getMessage()));
    }

    /** 400 - Kerkese e gabuar */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiPergjigje<Void>> trajtoKerkeseGabim(
            IllegalArgumentException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiPergjigje.gabim("Kerkese e gabuar: " + ex.getMessage()));
    }

    /** 500 - Gabim i brendshem i serverit */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiPergjigje<Void>> trajtoGabimGjeneral(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiPergjigje.gabim("Gabim i brendshem: " + ex.getMessage()));
    }
}
