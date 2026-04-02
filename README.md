# Path Traversal False-Positive Pattern (Java)

This project intentionally demonstrates a control-flow pattern that can trigger a taint-analysis false positive:

- Source: `--path` CLI argument (`inputPath`)
- Guard: `if (!inputPath.isEmpty()) { return inputPath; }`
- Sink: `Files.readString(...)` appears later in the same function

The key detail: the sink executes only when `inputPath` is empty.
So there is no runtime path where a non-empty attacker-controlled `--path` value reaches `Files.readString`.

## Build

```bash
cd path-traversal-fp-pattern-java
mvn package -q
```

## Run

```bash
java -jar target/path-traversal-fp-pattern-java-1.0-SNAPSHOT.jar --path "../../../../etc/passwd"
```

Expected output:

```text
resolved path: ../../../../etc/passwd
```

No file read is performed in this case because the method returns at the guard.

Now run with an empty path:

```bash
java -jar target/path-traversal-fp-pattern-java-1.0-SNAPSHOT.jar
```

Expected output:

```text
resolved path: ./safe-default/location
```

In this case, `Files.readString(Path.of("fixtures/default_path.txt"))` is executed, but no attacker-controlled path is involved.

## Why this is useful

It reproduces the **same branch-exclusivity pattern** behind reports like:

- "tainted CLI argument reaches `Files.readString`"

even though:

- non-empty input takes an early return path
- sink path is reachable only for empty input
