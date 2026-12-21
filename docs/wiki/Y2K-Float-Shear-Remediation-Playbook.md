# Y2K Float-Shear Remediation Playbook (affine-earth-java)

> Treat IEEE-754 floating-point contamination in financial, actuarial, scientific, and engineering pipelines like a deterministic Y2K remediation program with cryptographic proof of closure.

## The 5 Float-Hazard Classes (`F1..F5`)

| Class | Hazard Name | Failure Mechanism | Zero-Float Affine.Earth Replacement |
|---|---|---|---|
| `F1` | **Conservation Leak** | Penny/basis-point rounding causes `sum(parts) != total` across accruals, splits, and settlements. | Exact integer Split-Sweep & 256-bit `BigRat` (`Residual == 0`). |
| `F2` | **`NaN` Singularity** | Unchecked division by zero or domain discontinuity poisons downstream tensors with `NaN`/`Inf`. | Exact projective pole capture `(p:0)` inside `DATA_SCIENCE_MOE_V1`. |
| `F3` | **Matrix Inversion Shear** | Floating-point LU/Cholesky amplifies condition-number error and fabricates solutions on singular systems. | Exact multi-modulus CRT Gram solver & deterministic IIS causal blame (`-32622`). |
| `F4` | **Non-Associative Reduction Drift** | Parallel float sums depend on thread/GPU reduction order (`(a + b) + c != a + (b + c)`). | Associative exact integer / 256-bit rational `O(1)` ring folding. |
| `F5` | **Epsilon Band-Aids** | Ad-hoc tolerances (`abs(a - b) < 1e-9`) hide real audit divergence and break deterministic replay. | Exact equality and cross-multiplication ordering (`a*d < c*b`, zero epsilons). |

## Automated Remediation Workflow (`affine remediate <repo>`)

```bash
# 1. Scan repository and classify F1..F5 float-hazard hotspots:
affine remediate ./target-repo

# 2. Replace float pipelines with verified affine-courts.m8wasm primitives (affine-earth-java):
mvn dependency:get -Dartifact=earth.affine:affine-earth-java:1.0.0

# 3. Lock CI permanently against float regressions:
#    uses: affine-earth/affine-drift-gate-action@v1
affine wiki verify-release --platform affine-earth-java
```

## 10-Language Public GitHub Remediation Path
Affine.Earth provides drop-in zero-float remediation across all 10 external public ecosystems — Python (`affine-earth-py`), R (`affine-earth-r`), Excel (`affine-earth-excel`), JavaScript/TypeScript/MCP (`affine-earth-js`), Java 21 (`affine-earth-java`), .NET 9/C# with Roslyn `AFF32501` (`affine-earth-dotnet`), Go (`affine-earth-go`), Rust `#![no_std]` (`affine-earth-rs`), PostgreSQL PGXS (`pg-affine-courts`), and GitHub/GitLab CI (`affine-drift-gate-action`) — all locked to `affine-courts.m8wasm` SHA-256 `ca810c32314bab96ab3e1567a95740bfb04d071809a1fdf22c24b886e9e8e472`.

See also: [Corporate Entropy and Licensing Tiers](Corporate-Entropy-And-Licensing-Tiers) · [Release Validation Test Suite](Release-Validation-Test-Suite)
