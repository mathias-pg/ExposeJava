package fr.expose.qualite;

/** Calcule le prix d'un article après remise, en centimes pour éviter les erreurs d'arrondi. */
public class CalculateurRemise {

    private static final int POURCENTAGE_MAX = 100;

    public long appliquer(long prixEnCentimes, int pourcentage) {
        if (prixEnCentimes < 0) {
            throw new IllegalArgumentException("Le prix doit être positif");
        }
        if (pourcentage < 0 || pourcentage > POURCENTAGE_MAX) {
            throw new IllegalArgumentException("La remise doit être comprise entre 0 et 100");
        }
        return prixEnCentimes - prixEnCentimes * pourcentage / POURCENTAGE_MAX;
    }
}
