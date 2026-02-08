package com.example.adapter.prise;

/**
 * Classe représentant une prise américaine (110V).
 * C'est la classe "Adaptee" - celle qu'on veut adapter.
 */
public class PriseAmericaine {

    /**
     * Fournit du courant en 110V.
     * @return description du courant fourni
     */
    public String fournirCourant110V() {
        return "Courant 110V depuis prise américaine";
    }
}
