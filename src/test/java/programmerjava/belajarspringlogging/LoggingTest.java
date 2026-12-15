package programmerjava.belajarspringlogging;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@Slf4j
@SpringBootTest(classes = LoggingTest.LoggingApplication.class)
@TestPropertySource("classpath:application-first.properties")
public class LoggingTest {
    @Test
    void testLogging() {
        log.info("Hello World");
        log.warn("Hallo Dunia");
        log.error("Uy Saalam Dunia");
    }

    @SpringBootApplication
    public static class LoggingApplication{
    }
}
