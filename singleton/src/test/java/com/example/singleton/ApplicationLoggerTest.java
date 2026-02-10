package com.example.singleton;

import com.example.singleton.logger.ApplicationLogger;
import com.example.singleton.logger.LogEntry;
import com.example.singleton.logger.LogLevel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour le Singleton ApplicationLogger.
 */
class ApplicationLoggerTest {

    private ApplicationLogger logger;

    @BeforeEach
    void setUp() {
        logger = ApplicationLogger.getInstance();
        logger.clearHistory();
        logger.setMinimumLevel(LogLevel.DEBUG);
    }

    @Test
    @DisplayName("getInstance retourne toujours la même instance")
    void getInstance_ReturnsSameInstance() {
        ApplicationLogger instance1 = ApplicationLogger.getInstance();
        ApplicationLogger instance2 = ApplicationLogger.getInstance();

        assertSame(instance1, instance2, "Les deux instances doivent être identiques");
    }

    @Test
    @DisplayName("log ajoute une entrée à l'historique")
    void log_AddsEntryToHistory() {
        logger.info("Test message", "TestSource");

        List<LogEntry> history = logger.getLogHistory();

        assertEquals(1, history.size());
        assertEquals("Test message", history.get(0).getMessage());
        assertEquals(LogLevel.INFO, history.get(0).getLevel());
    }

    @Test
    @DisplayName("Les méthodes de log par niveau fonctionnent")
    void logMethods_WorkCorrectly() {
        logger.debug("Debug message", "Test");
        logger.info("Info message", "Test");
        logger.warn("Warn message", "Test");
        logger.error("Error message", "Test");
        logger.fatal("Fatal message", "Test");

        ApplicationLogger.LogStatistics stats = logger.getStatistics();

        assertEquals(1, stats.debugCount());
        assertEquals(1, stats.infoCount());
        assertEquals(1, stats.warnCount());
        assertEquals(1, stats.errorCount());
        assertEquals(1, stats.fatalCount());
        assertEquals(5, stats.getTotalCount());
    }

    @Test
    @DisplayName("Le niveau minimum filtre les logs")
    void minimumLevel_FiltersLogs() {
        logger.setMinimumLevel(LogLevel.WARN);

        logger.debug("Debug message", "Test");
        logger.info("Info message", "Test");
        logger.warn("Warn message", "Test");
        logger.error("Error message", "Test");

        List<LogEntry> history = logger.getLogHistory();

        assertEquals(2, history.size());
        assertTrue(history.stream().allMatch(e ->
                e.getLevel() == LogLevel.WARN || e.getLevel() == LogLevel.ERROR));
    }

    @Test
    @DisplayName("getRecentLogs retourne les dernières entrées")
    void getRecentLogs_ReturnsLastEntries() {
        for (int i = 1; i <= 10; i++) {
            logger.info("Message " + i, "Test");
        }

        List<LogEntry> recentLogs = logger.getRecentLogs(3);

        assertEquals(3, recentLogs.size());
        assertEquals("Message 8", recentLogs.get(0).getMessage());
        assertEquals("Message 9", recentLogs.get(1).getMessage());
        assertEquals("Message 10", recentLogs.get(2).getMessage());
    }

    @Test
    @DisplayName("clearHistory efface l'historique et les compteurs")
    void clearHistory_ClearsHistoryAndCounters() {
        logger.info("Test message", "Test");
        logger.error("Error message", "Test");

        logger.clearHistory();

        assertTrue(logger.getLogHistory().isEmpty());
        assertEquals(0, logger.getStatistics().getTotalCount());
    }

    @Test
    @DisplayName("setMinimumLevel change le niveau de log")
    void setMinimumLevel_ChangesLogLevel() {
        logger.setMinimumLevel(LogLevel.ERROR);

        assertEquals(LogLevel.ERROR, logger.getMinimumLevel());
    }

    @Test
    @DisplayName("LogEntry contient les bonnes informations")
    void logEntry_ContainsCorrectInfo() {
        logger.warn("Warning message", "TestComponent");

        LogEntry entry = logger.getLogHistory().get(0);

        assertEquals(LogLevel.WARN, entry.getLevel());
        assertEquals("Warning message", entry.getMessage());
        assertEquals("TestComponent", entry.getSource());
        assertNotNull(entry.getTimestamp());
        assertNotNull(entry.getFormattedTimestamp());
    }

    @Test
    @DisplayName("LogLevel.isLoggable fonctionne correctement")
    void logLevel_IsLoggable_WorksCorrectly() {
        assertTrue(LogLevel.ERROR.isLoggable(LogLevel.DEBUG));
        assertTrue(LogLevel.ERROR.isLoggable(LogLevel.WARN));
        assertTrue(LogLevel.ERROR.isLoggable(LogLevel.ERROR));
        assertFalse(LogLevel.WARN.isLoggable(LogLevel.ERROR));
        assertFalse(LogLevel.DEBUG.isLoggable(LogLevel.INFO));
    }

    @Test
    @DisplayName("Singleton est thread-safe")
    void singleton_IsThreadSafe() throws InterruptedException {
        int threadCount = 100;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch latch = new CountDownLatch(threadCount);
        AtomicReference<ApplicationLogger> firstInstance = new AtomicReference<>();

        for (int i = 0; i < threadCount; i++) {
            final int index = i;
            executor.submit(() -> {
                try {
                    ApplicationLogger instance = ApplicationLogger.getInstance();
                    firstInstance.compareAndSet(null, instance);
                    assertSame(firstInstance.get(), instance);
                    instance.info("Message from thread " + index, "ThreadTest");
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();

        assertEquals(threadCount, logger.getLogHistory().size());
    }

    @Test
    @DisplayName("Les logs sont partagés entre les accès")
    void logs_AreSharedBetweenAccesses() {
        ApplicationLogger logger1 = ApplicationLogger.getInstance();
        logger1.info("Message from logger1", "Test");

        ApplicationLogger logger2 = ApplicationLogger.getInstance();
        logger2.info("Message from logger2", "Test");

        assertEquals(2, logger1.getLogHistory().size());
        assertEquals(2, logger2.getLogHistory().size());
    }

    @Test
    @DisplayName("getLogHistory retourne une copie défensive")
    void getLogHistory_ReturnsDefensiveCopy() {
        logger.info("Test message", "Test");

        List<LogEntry> history = logger.getLogHistory();
        int originalSize = history.size();
        history.clear();

        assertEquals(originalSize, logger.getLogHistory().size());
    }
}
