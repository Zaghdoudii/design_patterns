package com.example.strategy;

import com.example.strategy.compression.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour l'exemple des stratégies de compression.
 */
class CompressionStrategyTest {

    private GestionnaireFichiers gestionnaire;

    @BeforeEach
    void setUp() {
        gestionnaire = new GestionnaireFichiers();
        gestionnaire.ajouterFichier("document.pdf");
        gestionnaire.ajouterFichier("image.png");
        gestionnaire.ajouterFichier("video.mp4");
    }

    @Test
    void testCompressionZip() {
        // Arrange
        StrategyCompression strategie = new CompressionZip();
        gestionnaire.setStrategyCompression(strategie);

        // Act
        String archive = gestionnaire.compresser("mon_archive");

        // Assert
        assertEquals("mon_archive.zip", archive);
        assertEquals(".zip", strategie.getExtension());
        assertEquals("ZIP (DEFLATE)", strategie.getNomAlgorithme());
        assertEquals(60, strategie.getTauxCompression());
    }

    @Test
    void testCompressionRar() {
        // Arrange
        StrategyCompression strategie = new CompressionRar(true);
        gestionnaire.setStrategyCompression(strategie);

        // Act
        String archive = gestionnaire.compresser("mon_archive");

        // Assert
        assertEquals("mon_archive.rar", archive);
        assertEquals(".rar", strategie.getExtension());
        assertEquals("RAR5", strategie.getNomAlgorithme());
        assertEquals(70, strategie.getTauxCompression());
    }

    @Test
    void testCompressionGzip() {
        // Arrange
        StrategyCompression strategie = new CompressionGzip(9);
        gestionnaire.setStrategyCompression(strategie);

        // Act
        String archive = gestionnaire.compresser("mon_archive");

        // Assert
        assertEquals("mon_archive.gz", archive);
        assertEquals(".gz", strategie.getExtension());
        assertEquals("GZIP", strategie.getNomAlgorithme());
        // Niveau 9 = 50 + (9 * 3) = 77%
        assertEquals(77, strategie.getTauxCompression());
    }

    @Test
    void testCompressionSansStrategie() {
        // Act & Assert
        assertThrows(IllegalStateException.class,
                () -> gestionnaire.compresser("archive"));
    }

    @Test
    void testCompressionSansFichiers() {
        // Arrange
        GestionnaireFichiers gestionnaireVide = new GestionnaireFichiers();
        gestionnaireVide.setStrategyCompression(new CompressionZip());

        // Act & Assert
        assertThrows(IllegalStateException.class,
                () -> gestionnaireVide.compresser("archive"));
    }

    @Test
    void testChangementStrategie() {
        // Arrange
        gestionnaire.setStrategyCompression(new CompressionZip());
        String archiveZip = gestionnaire.compresser("backup");
        assertTrue(archiveZip.endsWith(".zip"));

        // Changement de stratégie
        gestionnaire.setStrategyCompression(new CompressionRar());
        String archiveRar = gestionnaire.compresser("backup");
        assertTrue(archiveRar.endsWith(".rar"));

        // Encore un changement
        gestionnaire.setStrategyCompression(new CompressionGzip());
        String archiveGz = gestionnaire.compresser("backup");
        assertTrue(archiveGz.endsWith(".gz"));
    }

    @Test
    void testPolymorphisme() {
        // Arrange
        StrategyCompression[] strategies = {
                new CompressionZip(),
                new CompressionRar(),
                new CompressionGzip()
        };

        // Act & Assert
        for (StrategyCompression strategie : strategies) {
            gestionnaire.setStrategyCompression(strategie);

            assertNotNull(strategie.getNomAlgorithme());
            assertNotNull(strategie.getExtension());
            assertTrue(strategie.getTauxCompression() > 0);

            String archive = gestionnaire.compresser("test");
            assertTrue(archive.endsWith(strategie.getExtension()));
        }
    }

    @Test
    void testNiveauCompressionGzipInvalide() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> new CompressionGzip(10));
        assertThrows(IllegalArgumentException.class,
                () -> new CompressionGzip(0));
    }
}
