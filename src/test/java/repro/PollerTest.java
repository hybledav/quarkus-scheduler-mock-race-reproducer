package repro;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.when;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import java.time.Duration;
import org.junit.jupiter.api.Test;

/**
 * Run repeatedly (e.g. {@code for i in $(seq 1 20); do mvn -q test; done}) - fails
 * intermittently (~80% locally), always with "real-hello" appearing in the results.
 */
@QuarkusTest
class PollerTest {

  @InjectMock
  GreeterImpl greeter;

  @Test
  void tickShouldNeverSeeTheRealGreeter() throws InterruptedException {
    when(greeter.greet()).thenReturn("mocked-hello");

    Thread.sleep(Duration.ofSeconds(3).toMillis());

    assertFalse(Poller.RESULTS.contains("real-hello"),
        "A scheduled tick observed the real bean instead of the mock: " + Poller.RESULTS);
  }
}
