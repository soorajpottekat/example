package com.sc.util.scheduler;

import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;

public class DeadlineEngineImpl implements DeadlineEngine {
    private final AtomicLong currentID = new AtomicLong(0);
    private final ConcurrentSkipListMap<Long, Long> deadlines = new ConcurrentSkipListMap<>();

    @Override
    public long schedule(long deadlineMs) {
        long processId = currentID.incrementAndGet();
        deadlines.put(processId, deadlineMs);
        return processId;
    }

    @Override
    public boolean cancel(long requestId) {
        Long remove = deadlines.remove(requestId);
        return remove != null;
    }

    @Override
    public int poll(long nowMs, Consumer<Long> handler, int maxPoll) {
        int noProcess = 0;
        for (Map.Entry<Long, Long> entry : deadlines.entrySet()) {
            Long value = entry.getValue();
            if (noProcess < maxPoll && value <= nowMs) {
                handler.accept(value);
                deadlines.remove(entry.getKey());
                noProcess++;
            } else {
                break;
            }
        }
        return noProcess;
    }

    @Override
    public int size() {
        return deadlines.size();
    }
}
