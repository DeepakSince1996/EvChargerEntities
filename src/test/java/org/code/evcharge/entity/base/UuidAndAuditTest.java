package org.code.evcharge.entity.base;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.entites.UuidV7;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class UuidAndAuditTest {
    @Test
    void generatesUniqueRfcV7IdentifiersAcrossConcurrentCallers() throws Exception {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(4, 4, 0, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(4), new ThreadPoolExecutor.AbortPolicy());
        long before = System.currentTimeMillis();
        try {
            Callable<Set<UUID>> generate = () -> {
                Set<UUID> ids = new HashSet<>();
                for (int i = 0; i < 500; i++) {
                    assertTrue(ids.add(UuidV7.generate()));
                }
                return ids;
            };
            List<Future<Set<UUID>>> results = executor.invokeAll(
                    List.of(generate, generate, generate, generate), 10, TimeUnit.SECONDS);
            Set<UUID> ids = new HashSet<>();
            for (Future<Set<UUID>> result : results) {
                assertFalse(result.isCancelled());
                for (UUID id : result.get()) {
                    assertTrue(ids.add(id));
                }
            }
            long after = System.currentTimeMillis();
            assertEquals(2000, ids.size());
            for (UUID id : ids) {
                assertEquals(7, id.version());
                assertEquals(2, id.variant());
                long millis = id.getMostSignificantBits() >>> 16;
                assertTrue(millis >= before && millis <= after);
            }
        } finally {
            executor.shutdownNow();
            assertTrue(executor.awaitTermination(10, TimeUnit.SECONDS));
        }
    }

    @Test
    void callbacksPreserveAssignedV7AndCreationTimeAndRejectInvalidIds() {
        TestEntity entity = new TestEntity();
        Instant original = Instant.parse("2026-11-25T00:00:00Z");
        UUID id = UuidV7.generate();
        entity.setId(id);
        entity.setCreatedAt(original);
        entity.persist();
        assertEquals(id, entity.getId());
        assertEquals(original, entity.getCreatedAt());
        entity.update();
        assertNotNull(entity.getUpdatedAt());
        assertEquals(original, entity.getCreatedAt());

        TestEntity generated = new TestEntity();
        generated.persist();
        assertEquals(7, generated.getId().version());
        assertNotNull(generated.getCreatedAt());

        TestEntity invalid = new TestEntity();
        invalid.setId(UUID.randomUUID());
        assertThrows(IllegalArgumentException.class, invalid::persist);
    }

    private static final class TestEntity extends AuditedEntity {
        void persist() {
            assignId();
            recordCreation();
        }

        void update() {
            recordUpdate();
        }
    }
}
