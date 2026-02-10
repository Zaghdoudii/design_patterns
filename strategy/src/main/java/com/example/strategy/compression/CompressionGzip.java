package com.example.strategy.compression;

import java.util.List;

/**
 * Stratégie concrète pour la compression au format GZIP.
 *
 * GZIP est très utilisé sur les systèmes Unix/Linux et pour
 * la compression HTTP. Il ne compresse qu'un seul fichier à la fois.
 */
public class CompressionGzip implements StrategyCompression {

    private int niveauCompression;

    public CompressionGzip() {
        this.niveauCompression = 6; // Niveau par défaut
    }

    public CompressionGzip(int niveauCompression) {
        if (niveauCompression < 1 || niveauCompression > 9) {
            throw new IllegalArgumentException("Le niveau de compression doit être entre 1 et 9");
        }
        this.niveauCompression = niveauCompression;
    }

    @Override
    public String compresser(List<String> fichiers, String nomArchive) {
        System.out.println("=== Compression GZIP ===");
        System.out.println("Algorithme: DEFLATE (GZIP)");
        System.out.println("Niveau de compression: " + niveauCompression + "/9");

        if (fichiers.size() > 1) {
            System.out.println("Note: GZIP ne supporte qu'un fichier. Création d'un tar.gz recommandé.");
        }

        System.out.println("Fichiers à compresser: " + fichiers.size());

        for (String fichier : fichiers) {
            System.out.println("  - Compression de: " + fichier);
        }

        String archivePath = nomArchive + getExtension();
        System.out.println("Archive créée: " + archivePath);
        System.out.println("Taux de compression estimé: " + getTauxCompression() + "%");

        return archivePath;
    }

    @Override
    public String getExtension() {
        return ".gz";
    }

    @Override
    public String getNomAlgorithme() {
        return "GZIP";
    }

    @Override
    public int getTauxCompression() {
        // Le taux varie selon le niveau de compression
        return 50 + (niveauCompression * 3);
    }

    public int getNiveauCompression() {
        return niveauCompression;
    }
}
