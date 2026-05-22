```java
package com.acme.fineract.loan.job;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.acme.fineract.loan.job.AcmeNoopJobTasklet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.batch.test.context.SpringBatchTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith({MockitoExtension.class, SpringExtension.class})
@SpringBatchTest
public class AcmeNoopJobTaskletTest {

    @Mock
    private StepContribution stepContribution;

    @Mock
    private ChunkContext chunkContext;

    @InjectMocks
    private AcmeNoopJobTasklet acmeNoopJobTasklet;

    @BeforeEach
    public void setup() {
        when(stepContribution.getStepExecution().getExecutionContext()).thenReturn(null);
    }

    @Test
    public void testExecute_NoExceptions() {
        // Given
        when(chunkContext.getStepContext().getStepExecution().getExecutionContext()).thenReturn(null);

        // When
        RepeatStatus result = acmeNoopJobTasklet.execute(stepContribution, chunkContext);

        // Then
        assertEquals(RepeatStatus.FINISHED, result);
    }

    @Test
    public void testExecute_LogInfo() {
        // Given
        when(chunkContext.getStepContext().getStepExecution().getExecutionContext()).thenReturn(null);

        // When
        acmeNoopJobTasklet.execute(stepContribution, chunkContext);

        // Then
        // Verify log info message
    }

    @Test
    public void testExecute_NullStepContribution() {
        // Given
        when(chunkContext.getStepContext().getStepExecution().getExecutionContext()).thenReturn(null);
        when(stepContribution).thenReturn(null);

        // When
        assertThrows(NullPointerException.class, () -> acmeNoopJobTasklet.execute(null, chunkContext));

        // Then
        // Verify exception
    }

    @Test
    public void testExecute_NullChunkContext() {
        // Given
        when(chunkContext.getStepContext().getStepExecution().getExecutionContext()).thenReturn(null);
        when(chunkContext).thenReturn(null);

        // When
        assertThrows(NullPointerException.class, () -> acmeNoopJobTasklet.execute(stepContribution, null));

        // Then
        // Verify exception
    }
}
```