package repro;

import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@ApplicationScoped
public class Poller {

  // Records every scheduled tick's result, so the test can detect if ANY tick ever
  // observed the real GreeterImpl instead of the mock, even if a later tick self-corrects.
  public static final List<String> RESULTS = new CopyOnWriteArrayList<>();

  private final GreeterImpl greeter;

  @Inject
  public Poller(GreeterImpl greeter) {
    this.greeter = greeter;
  }

  @Scheduled(every = "1s")
  public void tick() {
    RESULTS.add(greeter.greet());
  }
}
