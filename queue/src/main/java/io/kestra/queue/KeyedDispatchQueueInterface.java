package io.kestra.queue;

import io.kestra.core.queues.QueueException;

import java.util.List;

public interface KeyedDispatchQueueInterface<T extends io.kestra.core.queues.event.KeyedDispatchEvent> extends GenericQueueInterface<T> {
    void emit(String key, T message) throws QueueException;

    void emit(String key, List<T> messages) throws QueueException;

    QueueSubscriber<T> subscriber(String key);
}