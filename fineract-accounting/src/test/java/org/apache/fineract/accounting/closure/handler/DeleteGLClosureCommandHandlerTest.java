```java
package org.apache.fineract.accounting.closure.handler;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.apache.fineract.accounting.closure.service.GLClosureWritePlatformService;
import org.apache.fineract.commands.annotation.CommandType;
import org.apache.fineract.commands.handler.NewCommandSourceHandler;
import org.apache.fineract.infrastructure.core.api.JsonCommand;
import org.apache.fineract.infrastructure.core.data.CommandProcessingResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DeleteGLClosureCommandHandlerTest {

    @Mock
    private GLClosureWritePlatformService closureWritePlatformService;

    @InjectMocks
    private DeleteGLClosureCommandHandler deleteGLClosureCommandHandler;

    @BeforeEach
    public void setup() {
        deleteGLClosureCommandHandler = new DeleteGLClosureCommandHandler(closureWritePlatformService);
    }

    @Test
    public void testProcessCommand_GivenValidCommand_ReturnsCommandProcessingResult() {
        // Arrange
        JsonCommand command = new JsonCommand();
        command.setEntityId("entityId");
        when(closureWritePlatformService.deleteGLClosure(any())).thenReturn(CommandProcessingResult.success());

        // Act
        CommandProcessingResult result = deleteGLClosureCommandHandler.processCommand(command);

        // Assert
        assertEquals(CommandProcessingResult.success(), result);
    }

    @Test
    public void testProcessCommand_GivenNullCommand_ThrowsNullPointerException() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> deleteGLClosureCommandHandler.processCommand(null));
    }

    @Test
    public void testProcessCommand_GivenEmptyCommand_ThrowsNullPointerException() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> deleteGLClosureCommandHandler.processCommand(new JsonCommand()));
    }

    @Test
    public void testProcessCommand_GivenCommandWithInvalidEntityId_ReturnsCommandProcessingResultWithFailure() {
        // Arrange
        JsonCommand command = new JsonCommand();
        command.setEntityId("invalidEntityId");
        when(closureWritePlatformService.deleteGLClosure(any())).thenReturn(CommandProcessingResult.failure());

        // Act
        CommandProcessingResult result = deleteGLClosureCommandHandler.processCommand(command);

        // Assert
        assertEquals(CommandProcessingResult.failure(), result);
    }
}
```