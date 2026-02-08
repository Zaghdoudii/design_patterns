package com.example.factory.forme;

/**
 * Simple Factory pour créer des formes géométriques.
 *
 * Cette classe encapsule la logique de création des objets Forme.
 * Le client n'a pas besoin de connaître les classes concrètes.
 */
public class FormeFactory {

    /**
     * Crée une forme selon le type demandé.
     *
     * @param type le type de forme (cercle, rectangle, triangle)
     * @param params les paramètres de la forme
     * @return la forme créée
     * @throws IllegalArgumentException si le type est inconnu
     */
    public static Forme creerForme(String type, double... params) {
        return switch (type.toLowerCase()) {
            case "cercle" -> new Cercle(params[0]);
            case "rectangle" -> new Rectangle(params[0], params[1]);
            case "triangle" -> new Triangle(params[0], params[1]);
            default -> throw new IllegalArgumentException("Type de forme inconnu: " + type);
        };
    }
}
