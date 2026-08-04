package repro;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GreeterImpl {

  public String greet() {
    return "real-hello";
  }
}
