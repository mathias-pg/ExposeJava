package fr.expose.qualite;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class LecteurConfig {

    public String lire(String role, String path) throws IOException {
        if ("ADMIN".equals(role)) {
            try (BufferedReader r = new BufferedReader(new FileReader(path, StandardCharsets.UTF_8))) {
                return r.readLine();
            }
        }
        return null;
    }
}
