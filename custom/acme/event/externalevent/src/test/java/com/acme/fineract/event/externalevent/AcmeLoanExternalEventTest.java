```java
package com.acme.fineract.event.externalevent;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AcmeLoanExternalEventTest {

    @Mock
    private Loan loan;

    @InjectMocks
    private AcmeLoanExternalEvent acmeLoanExternalEvent;

    @BeforeEach
    public void setup() {
        when(loan.getType()).thenReturn("Loan");
    }

    @Test
    public void testAcmeLoanExternalEventConstructor() {
        acmeLoanExternalEvent = new AcmeLoanExternalEvent(loan);
        assertThat(acmeLoanExternalEvent.getType()).isEqualTo("AcmeLoanExternalEvent");
    }

    @Test
    public void testGetType() {
        String type = acmeLoanExternalEvent.getType();
        assertThat(type).isEqualTo("AcmeLoanExternalEvent");
    }

    @Test
    public void testGetTypeWithNullLoan() {
        acmeLoanExternalEvent = new AcmeLoanExternalEvent(null);
        assertThatThrownBy(acmeLoanExternalEvent::getType).isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testGetTypeWithEmptyLoan() {
        Loan emptyLoan = new Loan();
        acmeLoanExternalEvent = new AcmeLoanExternalEvent(emptyLoan);
        assertThat(acmeLoanExternalEvent.getType()).isEqualTo("AcmeLoanExternalEvent");
    }
}
```