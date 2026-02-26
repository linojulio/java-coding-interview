package org.example.usecase;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ExampleUseCaseTest {

    @Test
    void exampleTest() {
        ExampleUseCase useCase = new ExampleUseCase();

        assertNotNull(useCase);
    }

}
