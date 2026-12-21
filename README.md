# Java dependency-free build preview

A local composite action for the dependency-free Java example. It compiles or checks the source, runs positive and negative tests, verifies entrypoint output and returns a local SHA-256. Run only on a disposable Linux worker without credentials. The hash covers the entrypoint, not a complete release or provenance statement.

From examples/basic on a machine with the matching runtime installed run

```sh
javac -d classes app/Main.java tests/Check.java && java -cp classes Check
```

The sample checks a valid greeting, blank input rejection and executable output. See [roadmap](roadmap.md) and [progress](docs/progress.md). No Core route or major release is available.
