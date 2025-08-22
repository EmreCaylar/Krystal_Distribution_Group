package be.kdg.prog6.landside;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Testcontainers
class TestcontainersWithJuperExtension {

    @Container
    private static final MySQLContainer<?> DATABASE = new MySQLContainer<>("mysql:8.0.30");

    @BeforeAll
    static void beforeAll() {
        DATABASE.start();
        // configure your application to talk to the PostgreSQL container
    }

    @AfterAll
    static void afterAll() {
        DATABASE.stop();
    }
    @Test
    void test1() {
        assertTrue(DATABASE.isCreated());
        assertTrue(DATABASE.isRunning());
    }

    @Test
    void test2() {
        // test talking to postgres
    }
}