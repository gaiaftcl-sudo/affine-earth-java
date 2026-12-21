# Large-Matrix CRT and Causal Reasoning (affine-earth-java)

## Why Exact Chinese Remainder Theorem (CRT) Beats Floating-Point LU/Cholesky
Floating-point Gaussian elimination amplifies rounding error by the condition number and silently fabricates solutions for near-singular matrices. Affine.Earth executes exact multi-modulus CRT integer solves over `M8 = S4 x C4`:

- **Full-Rank `2x2` Gram Solve:** `[[4, 1], [1, 3]] x = [9, 8]` -> `det = 11`, `x0 = 19/11`, `x1 = 23/11`.
- **Singular Irreducible Inconsistent Subsystem (IIS) Causal Blame:** `[[2, 4], [4, 8]] x = [1, 2]` -> exact `det = 0` returning deterministic blame diagnostic `-32622` instead of `NaN`/`Inf`.
- **Conservation Residual == 0:** Every Split-Sweep allocation (e.g., `affine_split_sweep(1000000, 3)` -> `[333334, 333333, 333333]`) preserves `sum == total` identically.

See also: [BigRat and VQbit Reference](BigRat-And-VQbit-Reference) · [Canonical Golden Test Vectors](Canonical-Golden-Test-Vectors)
