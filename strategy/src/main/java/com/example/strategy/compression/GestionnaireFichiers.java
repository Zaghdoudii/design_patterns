package com.example.strategy.compression;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Context qui utilise une stratégie de compression.
 *
 * Le gestionnaire de fichiers peut utiliser différentes stratégies
 * de compression de manière interchangeable.
 */
public class GestionnaireFichiers {

    private List<String> fichiers;
    private StrategyCompression strategyCompression;

    public GestionnaireFichiers() {
        this.fichiers = new ArrayList<>();
    }

    /**
     * Définit la stratégie de compression à utiliser.
     *
     * @param strategyCompression la stratégie de compression
     */
    public void setStrategyCompression(StrategyCompression strategyCompression) {
        this.strategyCompression = strategyCompression;
    }

    /**
     * Retourne la stratégie de compression actuelle.
     *
     * @return la stratégie de compression
     */
    public StrategyCompression getStrategyCompression() {
        return strategyCompression;
    }

    /**
     * Ajoute un fichier à la liste des fichiers à compresser.
     *
     * @param cheminFichier le chemin du fichier
     */
    public void ajouterFichier(String cheminFichier) {
        fichiers.add(cheminFichier);
    }

    /**
     * Ajoute plusieurs fichiers à la liste.
     *
     * @param chemins les chemins des fichiers
     */
    public void ajouterFichiers(List<String> chemins) {
        fichiers.addAll(chemins);
    }

    /**
     * Retourne le nombre de fichiers dans la liste.
     *
     * @return le nombre de fichiers
     */
    public int getNombreFichiers() {
        return fichiers.size();
    }

    /**
     * Retourne la liste des fichiers.
     *
     * @return la liste des fichiers
     */
    public List<String> getFichiers() {
        return new ArrayList<>(fichiers);
    }

    /**
     * Compresse tous les fichiers avec la stratégie configurée.
     *
     * @param nomArchive le nom de l'archive de sortie
     * @return le chemin de l'archive créée
     * @throws IllegalStateException si aucune stratégie n'est définie ou si la liste est vide
     */
    public String compresser(String nomArchive) {
        if (strategyCompression == null) {
            throw new IllegalStateException("Aucune stratégie de compression sélectionnée");
        }

        if (fichiers.isEmpty()) {
            throw new IllegalStateException("Aucun fichier à compresser");
        }

        System.out.println("========================================");
        System.out.println("Gestionnaire de fichiers - Compression");
        System.out.println("Stratégie: " + strategyCompression.getNomAlgorithme());
        System.out.println("========================================");

        return strategyCompression.compresser(fichiers, nomArchive);
    }

    /**
     * Vide la liste des fichiers.
     */
    public void viderListe() {
        fichiers.clear();
    }
}
