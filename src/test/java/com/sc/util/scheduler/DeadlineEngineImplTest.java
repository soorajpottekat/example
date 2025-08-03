package com.sc.util.scheduler;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DeadlineEngineImplTest {
    private DeadlineEngineImpl engine = new DeadlineEngineImpl();

    @BeforeEach
    void setUp() {
        engine = new DeadlineEngineImpl();
    }

    @Test
    void testSchedule() {
        long processId1 = engine.schedule(10L);
        long processId2 = engine.schedule(20L);
        Assertions.assertNotEquals(processId1, processId2);
    }

    @Test
    void testCancel() {
        long processId1 = engine.schedule(10L);
        long processId2 = engine.schedule(20L);
        assertTrue(engine.cancel(processId1));
        assertEquals(1, engine.size());
    }

    @Test
    void testExpiringTasks() {
        long processId1 = engine.schedule(10L);
        long processId2 = engine.schedule(20L);
        Consumer<Long> consumer = (l) -> {
        };
        int pollCount = engine.poll(15L, consumer, 10);
        assertEquals(1, pollCount);
        assertEquals(1, engine.size());
    }

    @Test
    void testingExpiringTaskReachingMaxPoll() {
        long processId1 = engine.schedule(10L);
        long processId2 = engine.schedule(20L);
        engine.schedule(30L);
        engine.schedule(40L);
        engine.schedule(50L);
        engine.schedule(60L);
        engine.schedule(70L);
        engine.schedule(80L);
        Consumer<Long> consumer = (l) -> {
        };
        int pollCount = engine.poll(60L, consumer, 4);
        assertEquals(4, pollCount);
        assertEquals(4, engine.size());
    }

    @Test
    void testSize() {
        long processId1 = engine.schedule(10L);
        long processId2 = engine.schedule(20L);
        Assertions.assertEquals(2, engine.size());
    }
}