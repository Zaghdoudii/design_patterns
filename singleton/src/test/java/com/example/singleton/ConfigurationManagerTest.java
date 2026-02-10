package com.example.singleton;

import com.example.singleton.configuration.ConfigurationManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour le Singleton ConfigurationManager.
 */
class ConfigurationManagerTest {

    @BeforeEach
    void setUp() {
        // Reset le singleton avant chaque test
        ConfigurationManager.resetInstance();
    }

    @Test
    @DisplayName("getInstance retourne toujours la même instance")
    void getInstance_ReturnsSameInstance() {
        ConfigurationManager instance1 = ConfigurationManager.getInstance();
        ConfigurationManager instance2 = ConfigurationManager.getInstance();

        assertSame(instance1, instance2, "Les deux instances doivent être identiques");
    }

    @Test
    @DisplayName("Les configurations par défaut sont chargées")
    void defaultConfigurations_AreLoaded() {
        ConfigurationManager config = ConfigurationManager.getInstance();

        assertTrue(config.hasConfiguration("app.name"));
        assertTrue(config.hasConfiguration("app.version"));
        assertTrue(config.hasConfiguration("database.host"));
    }

    @Test
    @DisplayName("getConfiguration retourne la valeur correcte")
    void getConfiguration_ReturnsCorrectValue() {
        ConfigurationManager config = ConfigurationManager.getInstance();

        Optional<String> appName = config.getConfiguration("app.name");

        assertTrue(appName.isPresent());
        assertEquals("Singleton Demo Application", appName.get());
    }

    @Test
    @DisplayName("getConfiguration retourne empty pour clé inexistante")
    void getConfiguration_ReturnsEmpty_WhenKeyNotExists() {
        ConfigurationManager config = ConfigurationManager.getInstance();

        Optional<String> value = config.getConfiguration("nonexistent.key");

        assertTrue(value.isEmpty());
    }

    @Test
    @DisplayName("getConfiguration avec valeur par défaut fonctionne")
    void getConfiguration_WithDefaultValue_Works() {
        ConfigurationManager config = ConfigurationManager.getInstance();

        String value = config.getConfiguration("nonexistent.key", "default");

        assertEquals("default", value);
    }

    @Test
    @DisplayName("setConfiguration ajoute une nouvelle configuration")
    void setConfiguration_AddsNewConfiguration() {
        ConfigurationManager config = ConfigurationManager.getInstance();

        config.setConfiguration("test.key", "test.value");

        assertEquals("test.value", config.getConfiguration("test.key").orElse(null));
    }

    @Test
    @DisplayName("setConfiguration met à jour une configuration existante")
    void setConfiguration_UpdatesExistingConfiguration() {
        ConfigurationManager config = ConfigurationManager.getInstance();

        config.setConfiguration("app.name", "New Name");

        assertEquals("New Name", config.getConfiguration("app.name").orElse(null));
    }

    @Test
    @DisplayName("removeConfiguration supprime une configuration")
    void removeConfiguration_RemovesConfiguration() {
        ConfigurationManager config = ConfigurationManager.getInstance();
        config.setConfiguration("temp.key", "temp.value");

        boolean removed = config.removeConfiguration("temp.key");

        assertTrue(removed);
        assertFalse(config.hasConfiguration("temp.key"));
    }

    @Test
    @DisplayName("removeConfiguration retourne false pour clé inexistante")
    void removeConfiguration_ReturnsFalse_WhenKeyNotExists() {
        ConfigurationManager config = ConfigurationManager.getInstance();

        boolean removed = config.removeConfiguration("nonexistent.key");

        assertFalse(removed);
    }

    @Test
    @DisplayName("getAllConfigurations retourne une copie défensive")
    void getAllConfigurations_ReturnsDefensiveCopy() {
        ConfigurationManager config = ConfigurationManager.getInstance();

        Map<String, String> allConfigs = config.getAllConfigurations();
        allConfigs.put("hack.key", "hack.value");

        assertFalse(config.hasConfiguration("hack.key"));
    }

    @Test
    @DisplayName("Singleton est thread-safe")
    void singleton_IsThreadSafe() throws InterruptedException {
        int threadCount = 100;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch latch = new CountDownLatch(threadCount);
        AtomicReference<ConfigurationManager> firstInstance = new AtomicReference<>();

        for (int i = 0; i < threadCount; i++) {
            executor.submit(() -> {
                try {
                    ConfigurationManager instance = ConfigurationManager.getInstance();
                    firstInstance.compareAndSet(null, instance);
                    assertSame(firstInstance.get(), instance);
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();
    }

    @Test
    @DisplayName("Les modifications sont partagées entre les accès")
    void modifications_AreSharedBetweenAccesses() {
        ConfigurationManager config1 = ConfigurationManager.getInstance();
        config1.setConfiguration("shared.key", "shared.value");

        ConfigurationManager config2 = ConfigurationManager.getInstance();

        assertEquals("shared.value", config2.getConfiguration("shared.key").orElse(null));
    }
}
