package fr.expose.qualite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.IOException;
import java.util.Locale;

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

    /** Texte créé à l'exécution, comme un rôle lu en base : ce test échouait avec "==". */
    @Test
    void unRoleConstruitAlExecutionEstReconnu() throws IOException {
        String role = "admin".toUpperCase(Locale.ROOT);

        assertEquals("mode=demo", lecteur.lire(role, FICHIER));
    }
}
