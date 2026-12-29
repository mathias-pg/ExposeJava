# ExposeJava

Projet de démonstration pour un exposé sur l'analyse automatique de la qualité du code Java.

À chaque pull request, GitHub Actions compile le projet, lance les tests (JUnit), mesure la couverture (JaCoCo) puis demande l'avis de Sonar. Si le quality gate échoue, la fusion est bloquée.

Lancer les tests en local (Java 21 ou plus récent) :

    .\mvnw.cmd verify
