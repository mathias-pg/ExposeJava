package fr.expose.qualite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.IOException;

import org.junit.jupiter.api.Test;

class LecteurConfigTest {

    private static final String FICHIER = "src/test/resources/config.txt";

    private final LecteurConfig lecteur = new LecteurConfig();

    @Test
    void unAdministrateurLitLaConfiguration() throws IOException {
        assertEquals("mode=demo", lecteur.lire("ADMIN", FICHIER));
    }

    @Test
    void unVisiteurNeLitRien() throws IOException {
        assertNull(lecteur.lire("VISITEUR", FICHIER));
    }
}
