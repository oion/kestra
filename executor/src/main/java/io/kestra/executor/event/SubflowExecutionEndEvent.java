package io.kestra.executor.event;

import io.kestra.core.models.HasUID;
import io.kestra.core.models.executions.Execution;
import io.kestra.core.models.executions.Variables;
import io.kestra.core.models.flows.State;
import io.kestra.core.queues.event.DispatchEvent;
import io.micronaut.core.annotation.Introspected;

@Introspected
public record SubflowExecutionEndEvent(
    Execution childExecution,
    String parentExecutionId,
    String taskRunId,
    String taskId,
    State.Type state,
    Variables outputs) implements HasUID, DispatchEvent {

    public String toStringState() {
        return "SubflowExecutionEnd(" +
            "childExecutionId=" + childExecution.getId() +
            ", parentExecutionId=" + parentExecutionId +
            ", taskId=" + taskId +
            ", taskRunId=" + taskRunId +
            ", state=" + state +
            ")";
    }

    @Override
    public String uid() {
        return parentExecutionId;
    }

    @Override
    public String key() {
        return uid();
    }
}
