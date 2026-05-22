```java
package org.apache.fineract.accounting.closure.exception;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.apache.fineract.infrastructure.core.exception.AbstractPlatformDomainRuleException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GLClosureInvalidExceptionTest {

    @Mock
    private AbstractPlatformDomainRuleException abstractPlatformDomainRuleException;

    @InjectMocks
    private GLClosureInvalidException glClosureInvalidException;

    @BeforeEach
    public void setUp() {
        glClosureInvalidException = new GLClosureInvalidException(null, null);
    }

    @Test
    public void testConstructor_GlClosureInvalidReason_FUTURE_DATE() {
        // Given
        GlClosureInvalidReason reason = GlClosureInvalidReason.FUTURE_DATE;
        LocalDate date = LocalDate.now();

        // When
        GLClosureInvalidException exception = new GLClosureInvalidException(reason, date);

        // Then
        assertThat(exception.getReason()).isEqualTo(reason);
        assertThat(exception.getDate()).isEqualTo(date);
        assertThat(exception.getMessage()).isEqualTo(reason.errorMessage());
        assertThat(exception.getErrorCode()).isEqualTo(reason.errorCode());
    }

    @Test
    public void testConstructor_GlClosureInvalidReason_ACCOUNTING_CLOSED() {
        // Given
        GlClosureInvalidReason reason = GlClosureInvalidReason.ACCOUNTING_CLOSED;
        LocalDate date = LocalDate.now();

        // When
        GLClosureInvalidException exception = new GLClosureInvalidException(reason, date);

        // Then
        assertThat(exception.getReason()).isEqualTo(reason);
        assertThat(exception.getDate()).isEqualTo(date);
        assertThat(exception.getMessage()).isEqualTo(reason.errorMessage());
        assertThat(exception.getErrorCode()).isEqualTo(reason.errorCode());
    }

    @Test
    public void testConstructor_Null_GlClosureInvalidReason() {
        // Given
        GlClosureInvalidReason reason = null;
        LocalDate date = LocalDate.now();

        // When
        GLClosureInvalidException exception = new GLClosureInvalidException(reason, date);

        // Then
        assertThat(exception.getReason()).isNull();
        assertThat(exception.getDate()).isEqualTo(date);
        assertThat(exception.getMessage()).isEqualTo("null");
        assertThat(exception.getErrorCode()).isNull();
    }

    @Test
    public void testConstructor_Null_LocalDate() {
        // Given
        GlClosureInvalidReason reason = GlClosureInvalidReason.FUTURE_DATE;
        LocalDate date = null;

        // When
        GLClosureInvalidException exception = new GLClosureInvalidException(reason, date);

        // Then
        assertThat(exception.getReason()).isEqualTo(reason);
        assertThat(exception.getDate()).isNull();
        assertThat(exception.getMessage()).isEqualTo(reason.errorMessage());
        assertThat(exception.getErrorCode()).isEqualTo(reason.errorCode());
    }

    @Test
    public void testConstructor_Null_GlClosureInvalidReason_Null_LocalDate() {
        // Given
        GlClosureInvalidReason reason = null;
        LocalDate date = null;

        // When
        GLClosureInvalidException exception = new GLClosureInvalidException(reason, date);

        // Then
        assertThat(exception.getReason()).isNull();
        assertThat(exception.getDate()).isNull();
        assertThat(exception.getMessage()).isEqualTo("null");
        assertThat(exception.getErrorCode()).isNull();
    }

    @Test
    public void testConstructor_Invalid_GlClosureInvalidReason() {
        // Given
        GlClosureInvalidReason reason = GlClosureInvalidReason.values()[GlClosureInvalidReason.values().length - 1];
        LocalDate date = LocalDate.now();

        // When
        GLClosureInvalidException exception = new GLClosureInvalidException(reason, date);

        // Then
        assertThat(exception.getReason()).isEqualTo(reason);
        assertThat(exception.getDate()).isEqualTo(date);
        assertThat(exception.getMessage()).isEqualTo(reason.name());
        assertThat(exception.getErrorCode()).isEqualTo(reason.name());
    }

    @Test
    public void testConstructor_Invalid_LocalDate() {
        // Given
        GlClosureInvalidReason reason = GlClosureInvalidReason.FUTURE_DATE;
        LocalDate date = LocalDate.MAX;

        // When
        GLClosureInvalidException exception = new GLClosureInvalidException(reason, date);

        // Then
        assertThat(exception.getReason()).isEqualTo(reason);
        assertThat(exception.getDate()).isEqualTo(date);
        assertThat(exception.getMessage()).isEqualTo(reason.errorMessage());
        assertThat(exception.getErrorCode()).isEqualTo(reason.errorCode());
    }

    @Test
    public void testConstructor_Invalid_GlClosureInvalidReason_Invalid_LocalDate() {
        // Given
        GlClosureInvalidReason reason = GlClosureInvalidReason.values()[GlClosureInvalidReason.values().length - 1];
        LocalDate date = LocalDate.MAX;

        // When
        GLClosureInvalidException exception = new GLClosureInvalidException(reason, date);

        // Then
        assertThat(exception.getReason()).isEqualTo(reason);
        assertThat(exception.getDate()).isEqualTo(date);
        assertThat(exception.getMessage()).isEqualTo(reason.name());
        assertThat(exception.getErrorCode()).isEqualTo(reason.name());
    }

    @Test
    public void testGetReason() {
        // Given
        GlClosureInvalidReason reason = GlClosureInvalidReason.FUTURE_DATE;

        // When
        GLClosureInvalidException exception = new GLClosureInvalidException(reason, LocalDate.now());
        GlClosureInvalidReason actualReason = exception.getReason();

        // Then
        assertThat(actualReason).isEqualTo(reason);
    }

    @Test
    public void testGetDate() {
        // Given
        GlClosureInvalidReason reason = GlClosureInvalidReason.FUTURE_DATE;
        LocalDate date = LocalDate.now();

        // When
        GLClosureInvalidException exception = new GLClosureInvalidException(reason, date);
        LocalDate actualDate = exception.getDate();

        // Then
        assertThat(actualDate).isEqualTo(date);
    }

    @Test
    public void testGetMessage() {
        // Given
        GlClosureInvalidReason reason = GlClosureInvalidReason.FUTURE_DATE;

        // When
        GLClosureInvalidException exception = new GLClosureInvalidException(reason, LocalDate.now());
        String actualMessage = exception.getMessage();

        // Then
        assertThat(actualMessage).isEqualTo(reason.errorMessage());
    }

    @Test
    public void testGetErrorCode() {
        // Given
        GlClosureInvalidReason reason = GlClosureInvalidReason.FUTURE_DATE;

        // When
        GLClosureInvalidException exception = new GLClosureInvalidException(reason, LocalDate.now());
        String actualErrorCode = exception.getErrorCode();

        // Then
        assertThat(actualErrorCode).isEqualTo(reason.errorCode());
    }

    @Test
    public void testGetReason_Null() {
        // Given
        GLClosureInvalidException exception = new GLClosureInvalidException(null, LocalDate.now());

        // When
        GlClosureInvalidReason actualReason = exception.getReason();

        // Then
        assertThat(actualReason).isNull();
    }

    @Test
    public void testGetDate_Null() {
        // Given
        GLClosureInvalidException exception = new GLClosureInvalidException(GlClosureInvalidReason.FUTURE_DATE, null);

        // When
        LocalDate actualDate = exception.getDate();

        // Then
        assertThat(actualDate).isNull();
    }

    @Test
    public void testGetMessage_Null() {
        // Given