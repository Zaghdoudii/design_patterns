package com.example.decorator.model.coffee;

/**
 * ═══════════════════════════════════════════════════════════════════════════
 * EXEMPLE 1 : Système de Commande de Café
 * ═══════════════════════════════════════════════════════════════════════════
 *
 * Interface COMPONENT du pattern Decorator.
 *
 * Cette interface définit le contrat commun pour toutes les boissons,
 * qu'elles soient des boissons de base (ConcreteComponent) ou des
 * boissons décorées (Decorator).
 *
 * RÔLE DANS LE PATTERN :
 * ──────────────────────
 * Component → Définit l'interface que les ConcreteComponents et Decorators
 *             doivent implémenter.
 *
 * POURQUOI CE PATTERN ICI ?
 * ─────────────────────────
 * Sans le pattern Decorator, on aurait une explosion de sous-classes :
 * - EspressoAvecLait
 * - EspressoAvecLaitEtSucre
 * - EspressoAvecLaitEtChantilly
 * - LatteAvecSucre
 * - ... (explosion combinatoire !)
 *
 * Avec le pattern Decorator, on compose les comportements dynamiquement.
 */
public interface Beverage {

    /**
     * Retourne la description complète de la boisson.
     * Chaque décorateur enrichit cette description.
     *
     * @return la description de la boisson avec tous ses ingrédients
     */
    String getDescription();

    /**
     * Calcule le coût total de la boisson.
     * Chaque décorateur ajoute son propre coût.
     *
     * @return le prix total en euros
     */
    double getCost();

    /**
     * Retourne les informations nutritionnelles (calories).
     * Chaque ingrédient ajouté augmente les calories.
     *
     * @return le nombre total de calories
     */
    int getCalories();
}
