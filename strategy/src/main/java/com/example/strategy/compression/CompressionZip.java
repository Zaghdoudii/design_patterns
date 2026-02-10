package com.example.strategy.compression;

import java.util.List;

/**
 * Stratégie concrète pour la compression au format ZIP.
 *
 * ZIP est un format de compression largement compatible,
 * offrant un bon équilibre entre vitesse et taux de compression.
 */
public class CompressionZip implements StrategyCompression {

    @Override
    public String compresser(List<String> fichiers, String nomArchive) {
        System.out.println("=== Compression ZIP ===");
        System.out.println("Algorithme: DEFLATE");
        System.out.println("Fichiers à compresser: " + fichiers.size());

        for (String fichier : fichiers) {
            System.out.println("  - Ajout de: " + fichier);
        }

        String archivePath = nomArchive + getExtension();
        System.out.println("Archive créée: " + archivePath);
        System.out.println("Taux de compression estimé: " + getTauxCompression() + "%");

        return archivePath;
    }

    @Override
    public String getExtension() {
        return ".zip";
    }

    @Override
    public String getNomAlgorithme() {
        return "ZIP (DEFLATE)";
    }

    @Override
    public int getTauxCompression() {
        return 60;
    }
}
