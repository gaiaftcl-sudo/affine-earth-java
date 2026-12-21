# Five-Minute Quickstart (affine-earth-java)

## 1. Install
```bash
mvn dependency:get -Dartifact=earth.affine:affine-earth-java:1.0.0
```

## 2. Configure the Shared `0600` CLI Credentials Vault
All Affine.Earth SDKs share `~/.config/affine-earth/credentials.json` with strict POSIX mode `0600` (Gate `-32609` rejects `0644`/group/world-readable files). Non-commercial and enterprise keys are issued through `rick_gillespie@affine.earth`:

```bash
mkdir -p ~/.config/affine-earth
chmod 0700 ~/.config/affine-earth
# Inspect shared wallet balance & founder contact:
affine-cli wallet balance
chmod 0600 ~/.config/affine-earth/credentials.json
```

## 3. First Zero-Float Evaluation
```java
import java.math.BigInteger;

// Exact 256-bit+ integer arithmetic with zero JVM float/double instructions:
BigInteger ten16 = BigInteger.TEN.pow(16);
BigInteger exact = ten16.add(BigInteger.ONE).subtract(ten16);
if (!exact.equals(BigInteger.ONE)) throw new AssertionError("Gate -32540");
```

## 4. Verify All 7 Release Gates Locally
```bash
affine wiki verify-release --platform affine-earth-java
```

Next: [BigRat and VQbit Reference](BigRat-And-VQbit-Reference) · [Release Validation Test Suite](Release-Validation-Test-Suite)
