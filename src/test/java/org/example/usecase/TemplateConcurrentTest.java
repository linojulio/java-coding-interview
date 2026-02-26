package org.example.usecase;

import org.example.domain.ExampleDomainClass;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

public class TemplateConcurrentTest {

    @Test
    void shouldHaveATemplateOfMultiThreadingTest() throws InterruptedException {

        //Given
        ExampleDomainClass exampleDomainClass = new ExampleDomainClass();
        AtomicInteger atomicCounter = new AtomicInteger();
        int expectedFinalCounter = 1000;


        ExecutorService executorService = Executors.newFixedThreadPool(100);
        int numberOfExecutions = 1000;
        CountDownLatch countDownLatch = new CountDownLatch(numberOfExecutions);

        //When
        try {
            IntStream.range(0, numberOfExecutions).forEach(i -> {
                executorService.submit(() -> {
                    try {

                        // logic
                        atomicCounter.getAndIncrement();
                        System.out.println("Execution num:" + i);

                    } finally {
                        countDownLatch.countDown();
                    }
                });
            });

            assertTrue(countDownLatch.await(5, TimeUnit.SECONDS));
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
            finally {
            executorService.shutdown();
        }


        //Then
        assertNotNull(exampleDomainClass);
        assertEquals(expectedFinalCounter, atomicCounter.get());
    }

    @Test
    void shouldFailToKeepCounterConsistencyOnConcurrentIncrementation() throws InterruptedException {

        //Given
        ExampleDomainClass exampleDomainClass = new ExampleDomainClass();
       ArrayList<Integer> nonAtomicList = new ArrayList<>();
       nonAtomicList.add(0);
        int expectedFinalCounter = 1000;


        ExecutorService executorService = Executors.newFixedThreadPool(100);
        int numberOfExecutions = 1000;
        CountDownLatch countDownLatch = new CountDownLatch(numberOfExecutions);

        //When
        try {
            IntStream.range(0, numberOfExecutions).forEach(i -> {
                executorService.submit(() -> {
                    try {

                        // logic
                        nonAtomicList.set(0, nonAtomicList.getFirst() + 1);

                    } finally {
                        countDownLatch.countDown();
                    }
                });
            });

            assertTrue(countDownLatch.await(5, TimeUnit.SECONDS));
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
        finally {
            executorService.shutdown();
        }


        //Then
        assertNotNull(exampleDomainClass);
        System.out.println(expectedFinalCounter + " " + nonAtomicList.getFirst());
        assertNotEquals(expectedFinalCounter, nonAtomicList.getFirst().intValue());
    }

}
