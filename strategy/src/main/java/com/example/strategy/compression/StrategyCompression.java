package com.example.strategy.compression;

import java.util.List;

/**
 * Interface Strategy pour les différents algorithmes de compression.
 *
 * Cette interface définit le contrat que toutes les stratégies
 * de compression doivent respecter.
 */
public interface StrategyCompression {

    /**
     * Compresse une liste de fichiers.
     *
     * @param fichiers la liste des chemins de fichiers à compresser
     * @param nomArchive le nom de l'archive de sortie (sans extension)
     * @return le chemin complet de l'archive créée
     */
    String compresser(List<String> fichiers, String nomArchive);

    /**
     * Retourne l'extension du format de compression.
     *
     * @return l'extension (ex: ".zip", ".rar", ".gz")
     */
    String getExtension();

    /**
     * Retourne le nom de l'algorithme de compression.
     *
     * @return le nom de l'algorithme
     */
    String getNomAlgorithme();

    /**
     * Retourne le taux de compression estimé (en pourcentage).
     *
     * @return le taux de compression
     */
    int getTauxCompression();
}
