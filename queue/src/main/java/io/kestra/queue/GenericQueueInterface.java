package io.kestra.queue;

import io.kestra.core.queues.event.Event;

import java.util.function.Consumer;

public interface GenericQueueInterface<T extends Event> {
    void addListener(Consumer<T> listener);
}
