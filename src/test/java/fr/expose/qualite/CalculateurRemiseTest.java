package fr.expose.qualite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculateurRemiseTest {

    private final CalculateurRemise calculateur = new CalculateurRemise();

    @Test
    void appliqueUneRemiseDeDixPourcent() {
        assertEquals(9_000, calculateur.appliquer(10_000, 10));
    }

    @Test
    void neChangeRienSansRemise() {
        assertEquals(10_000, calculateur.appliquer(10_000, 0));
    }

    @Test
    void refuseUnPrixNegatif() {
        assertThrows(IllegalArgumentException.class, () -> calculateur.appliquer(-1, 10));
    }

    @Test
    void refuseUneRemiseNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculateur.appliquer(10_000, -1));
    }

    @Test
    void refuseUneRemiseSuperieureACent() {
        assertThrows(IllegalArgumentException.class, () -> calculateur.appliquer(10_000, 101));
    }
}
