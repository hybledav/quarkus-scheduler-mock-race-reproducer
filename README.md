# @Scheduled bean sees real bean instead of @InjectMock mock

`Poller` has a `@Scheduled(every = "1s")` method calling `GreeterImpl.greet()`.
`PollerTest` mocks `GreeterImpl` to return `"mocked-hello"`.

The scheduler starts ticking as soon as the app boots (`beforeAll`), before
`@InjectMock` installs the mock (per-test, later). If a tick lands in that gap,
it calls the real bean.

Run:

```bash
for i in $(seq 1 20); do mvn -q test; done
```

Fails ~70-80% of runs with:

```
A scheduled tick observed the real bean instead of the mock: [real-hello, mocked-hello, mocked-hello]
```

First tick: real. Every tick after: correctly mocked.

Confirmed on Quarkus 3.33.2.1, 3.33.3, 3.38.0 (latest). `pom.xml` pinned to 3.38.0.
