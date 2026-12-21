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

## Why Drop-In `.m8wasm` SDKs Beat `x86-64` Monorepo Proof Languages & Probabilistic Ledger Plugins

| Architectural Axis | Research `x86-64` Monorepo Proof Languages (e.g. Rattle / AnTT) | Probabilistic Float-LLM Ledger Plugins (QuickBooks / Sheets) | **Affine.Earth Sovereign `.m8wasm` + `VQZ2` Airlock** |
|---|---|---|---|
| **Target Architectures & Registries** | `x86-64` Linux only (no glibc, no Apple Silicon `arm64`, no iOS/Wasm); Bazel monorepo with 0 package registries. | Cloud SaaS wrappers locked to floating-point inference endpoints. | **Native `arm64` + `x86_64` + `.m8wasm`** across **10 public registries** (PyPI, npm, Maven, NuGet, Cargo, CRAN, Go, Excel, PGXS, CI). |
| **Native Interop & Binary Proof** | External C calls are trusted blindly as unverified axioms; unmaintained research release. | No binary disassembly proof; IEEE-754 floats leak `F1` conservation drift into live general ledgers. | **Compiled binary disassembly** (`otool`/`objdump`/`javap`/`wasm-objdump`) enforces **`FLOAT_OPCODES == 0`** end-to-end. |
| **Timing & Constant-Time Bounds** | Cannot prove timing, liveness, or side-channel cadence. | Variable cloud latency; no deterministic timebase. | **Exact `705,600,000 Hz` Flicks** integer timebase (`11,760,000 f` @ 60 Hz; `14,700 f` @ 48 kHz; `<5 ms` BG-02 preemption). |
| **Ledger Authority & Write Governance** | No enterprise signer-locus or live ledger write gate. | Probabilistic LLM writes directly into general ledgers and spreadsheets (`F1` audit risk). | **`C^4 Residual == 0` + `VQZ2` signer-locus consent + Gate `-32231`** counter-signature before any irreversible write. |

See also: [Corporate Entropy and Licensing Tiers](Corporate-Entropy-And-Licensing-Tiers) · [Release Validation Test Suite](Release-Validation-Test-Suite)
