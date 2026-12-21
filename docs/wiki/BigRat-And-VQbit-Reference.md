# BigRat and VQbit Reference (affine-earth-java)

## 256-Bit Exact `BigRat`
- Always reduced to lowest terms with strictly positive denominator (`den > 0`).
- Catastrophic cancellation eliminated: `(10^16 + 1) - 10^16 == 1/1`.
- Decimal sums exact: `1/3 + 1/6 == 1/2` and `1/10 + 2/10 == 3/10`.
- Ordering via exact 256-bit cross-multiplication (`a*d < c*b`).
- **Gate `-32501`:** Rejects host binary floats, `"1.5e-7"`, `"NaN"`, `"Infinity"`, and implicit float coercion.
- **Gate `-32586`:** Rejects zero denominators outside projective pole `(p:0)` capture.

## 32-Byte `VQbit` Quadrance & Saturating Bounds
- Layout: 4 signed 64-bit integer coordinates `(s0, s1, s2, s3_c4_phase)`.
- Quadrance `Q([3, 4, 0, 0]) == 25`.
- 4x `Int64.min` saturates safely without undefined overflow (Gate `-32587`).

## Idiomatic `affine-earth-java` Example
```java
import java.math.BigInteger;

// Exact 256-bit+ integer arithmetic with zero JVM float/double instructions:
BigInteger ten16 = BigInteger.TEN.pow(16);
BigInteger exact = ten16.add(BigInteger.ONE).subtract(ten16);
if (!exact.equals(BigInteger.ONE)) throw new AssertionError("Gate -32540");
```

See also: [Canonical Golden Test Vectors](Canonical-Golden-Test-Vectors) · [Fault Gate Troubleshooting](Fault-Gate-Troubleshooting)
