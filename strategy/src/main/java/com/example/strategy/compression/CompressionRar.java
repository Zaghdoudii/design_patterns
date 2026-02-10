package com.example.strategy.compression;

import java.util.List;

/**
 * Stratégie concrète pour la compression au format RAR.
 *
 * RAR offre généralement un meilleur taux de compression que ZIP,
 * mais est un format propriétaire.
 */
public class CompressionRar implements StrategyCompression {

    private boolean recoveryRecord;

    public CompressionRar() {
        this.recoveryRecord = true;
    }

    public CompressionRar(boolean recoveryRecord) {
        this.recoveryRecord = recoveryRecord;
    }

    @Override
    public String compresser(List<String> fichiers, String nomArchive) {
        System.out.println("=== Compression RAR ===");
        System.out.println("Algorithme: RAR5");
        System.out.println("Recovery Record: " + (recoveryRecord ? "Activé" : "Désactivé"));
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
        return ".rar";
    }

    @Override
    public String getNomAlgorithme() {
        return "RAR5";
    }

    @Override
    public int getTauxCompression() {
        return 70;
    }

    public boolean isRecoveryRecordEnabled() {
        return recoveryRecord;
    }
}
