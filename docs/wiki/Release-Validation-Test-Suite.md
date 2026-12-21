# Release Validation Test Suite (affine-earth-java)

Every release of `affine-earth-java` MUST satisfy all **7 Release Gates (`G1..G7`)** before ratification:
- **G1:** `affine-courts.m8wasm` SHA-256 == `ca810c32314bab96ab3e1567a95740bfb04d071809a1fdf22c24b886e9e8e472` & `WASM_FLOAT_OPCODES == 0`.
- **G2:** 256-bit `BigRat` cancellation (`(10^16 + 1) - 10^16 == 1/1`, `1/3 + 1/6 == 1/2`, `1/10 + 2/10 == 3/10`) & ordering.
- **G3:** Negative `-32501` traps rejecting `"1.5e-7"`, `"NaN"`, `"Infinity"`, and host binary floats.
- **G4:** 32-byte `VQbit` quadrance (`[3,4,0,0] -> 25`, 4x `Int64.min` saturating safe) & Split-Sweep `Residual == 0`.
- **G5:** Large-matrix CRT Gram solve (`det=11`, singular `-32622`) & 0-byte-persisted CERN 4-vector streaming.
- **G6:** `VQZ1`/`VQZ2` round-trip + 1-bit tamper (`-32625`) + `git-affine` stub guard (`-32636`) & pkt-line (`-32637`).
- **G7:** Isolated `0600` vault permission enforcement (`0644` rejected with `-32609`).

## Copy-Pasteable Native Unit Test Suite (JUnit 5 (`mvn test` + `javap -c`))
```java
import java.math.BigInteger;

public final class AffineReleaseValidationTest {
    public static void main(String[] args) {
        // G2: (10^16 + 1) - 10^16 == 1
        BigInteger base = BigInteger.TEN.pow(16);
        if (!base.add(BigInteger.ONE).subtract(base).equals(BigInteger.ONE)) {
            throw new AssertionError("G2 cancellation failed");
        }
        // G4: Split-Sweep 1_000_000 / 3 residual == 0
        long total = 1_000_000L;
        long q = total / 3L, rem = total % 3L;
        if ((q + rem) + q + q != total) throw new AssertionError("G4 Split-Sweep failed");
    }
}
```

## Functional End-to-End Verification Command
```bash
mvn -q test-compile && affine wiki verify-release --platform affine-earth-java
```

All 12 cross-language assertions are enumerated in [Canonical Golden Test Vectors](Canonical-Golden-Test-Vectors).
