package io.kestra.executor.event;

import io.kestra.core.models.executions.TaskRun;
import io.kestra.core.models.flows.State;
import io.kestra.core.runners.SubflowExecutionResult;
import io.kestra.core.queues.event.DispatchEvent;
import io.micronaut.core.annotation.Introspected;

@Introspected
public class SubflowExecutionResultEvent extends SubflowExecutionResult implements DispatchEvent {
    public SubflowExecutionResultEvent(TaskRun parentTaskRun, String executionId, State.Type state) {
        super(parentTaskRun, executionId, state);
    }

    public static SubflowExecutionResultEvent from(SubflowExecutionResult subflowExecutionResult) {
        return new SubflowExecutionResultEvent(subflowExecutionResult.getParentTaskRun(), subflowExecutionResult.getExecutionId(), subflowExecutionResult.getState());
    }

    @Override
    public String key() {
        return getExecutionId();
    }
}
