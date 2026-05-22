```java
package com.acme.fineract.loan.starter;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.acme.fineract.loan.processor.AcmeLoanRepaymentScheduleTransactionProcessor;
import com.acme.fineract.loan.processor.LoanRepaymentScheduleTransactionProcessorFactory;
import org.apache.fineract.portfolio.loanaccount.domain.LoanRepaymentScheduleTransactionProcessorFactory as DefaultLoanRepaymentScheduleTransactionProcessorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AcmeLoanAutoConfigurationTest {

    @Mock
    private AcmeLoanRepaymentScheduleTransactionProcessor defaultLoanRepaymentScheduleTransactionProcessor;

    @Mock
    private List<LoanRepaymentScheduleTransactionProcessor> processors;

    @InjectMocks
    private AcmeLoanAutoConfiguration acmeLoanAutoConfiguration;

    @BeforeEach
    public void setup() {
        acmeLoanAutoConfiguration = new AcmeLoanAutoConfiguration();
    }

    @Test
    public void testLoanRepaymentScheduleTransactionProcessorFactory_NoProcessors_ReturnsDefaultProcessor() {
        // Given
        when(processors).thenReturn(Collections.emptyList());

        // When
        LoanRepaymentScheduleTransactionProcessorFactory factory = acmeLoanAutoConfiguration.loanRepaymentScheduleTransactionProcessorFactory(
                defaultLoanRepaymentScheduleTransactionProcessor, processors);

        // Then
        assertThat(factory.getDefaultProcessor()).isEqualTo(defaultLoanRepaymentScheduleTransactionProcessor);
    }

    @Test
    public void testLoanRepaymentScheduleTransactionProcessorFactory_Processors_ReturnsFactoryWithProcessors() {
        // Given
        when(processors).thenReturn(List.of(defaultLoanRepaymentScheduleTransactionProcessor));

        // When
        LoanRepaymentScheduleTransactionProcessorFactory factory = acmeLoanAutoConfiguration.loanRepaymentScheduleTransactionProcessorFactory(
                defaultLoanRepaymentScheduleTransactionProcessor, processors);

        // Then
        assertThat(factory.getProcessors()).contains(defaultLoanRepaymentScheduleTransactionProcessor);
    }

    @Test
    public void testLoanRepaymentScheduleTransactionProcessorFactory_NullProcessors_ThrowsNullPointerException() {
        // Given
        when(processors).thenReturn(null);

        // When
        NullPointerException exception = assertThrows(NullPointerException.class, () -> acmeLoanAutoConfiguration.loanRepaymentScheduleTransactionProcessorFactory(
                defaultLoanRepaymentScheduleTransactionProcessor, processors));

        // Then
        assertThat(exception.getMessage()).contains("processors");
    }

    @Test
    public void testLoanRepaymentScheduleTransactionProcessorFactory_EmptyProcessors_ThrowsIllegalArgumentException() {
        // Given
        when(processors).thenReturn(Collections.emptyList());

        // When
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> acmeLoanAutoConfiguration.loanRepaymentScheduleTransactionProcessorFactory(
                defaultLoanRepaymentScheduleTransactionProcessor, processors));

        // Then
        assertThat(exception.getMessage()).contains("processors");
    }
}
```