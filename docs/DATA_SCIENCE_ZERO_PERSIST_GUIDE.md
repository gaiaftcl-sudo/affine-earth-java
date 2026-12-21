# Affine.Earth Zero-Persist Data Science Workflow Guide (`DATA_SCIENCE_MOE_V1`)

**Locked Core Binary:** `affine-courts.m8wasm` (`SHA-256: ca810c32314bab96ab3e1567a95740bfb04d071809a1fdf22c24b886e9e8e472` · `FLOAT_OPCODES == 0` · `27/27` exports)
**Owner & Licensing Contact:** `rick_gillespie@affine.earth` · Shared `0600` CLI wallet vault

## 1. The Ephemeral Zero-Persist Law (`persistedBytesOnDisk == 0`)
Traditional data science pipelines (ROOT `RAW -> RECO -> AOD`, Spark, Pandas/SciPy) materialize terabytes of intermediate Parquet/disk tiers and immediately cast integer ADC/TDC counts into drifting IEEE-754 floats.

Under `DATA_SCIENCE_MOE_V1`, raw bytes stream through a constant **128-byte ring-buffer state** (`m8_ds_stream_open`, `m8_ds_stream_push_chunk`, `m8_ds_stream_seal`):
- **Seat 1 (`DS_INGEST_TRANSDUCER`):** Reads raw LE Int64 pairs, Study-50 CERN 25ns 4-vectors (`E, px, py, pz` Int32 MeV), Apache Arrow C Stream / IPC integer & Decimal128 batches, and UTF-8 exact rational NDJSON directly in `O(1)` RAM with **0 bytes written to disk**.
- **Seat 2 (`DS_NAAN_SHEAR_IMMUNITY`):** Maps 0-denominator singularities onto exact projective poles `(p : 0)` instead of emitting `NaN` or dropping rows via `dropna()`.
- **Seat 3 (`DS_EPHEMERAL_ACCUMULATOR`):** Accumulates exact `Int128`/`UInt128` moments and streaming 2×2 Gram matrices `X^T X` without retaining raw rows.
- **Seat 4 (`DS_SPECTRAL_KINEMATICS`):** Computes exact integer Minkowski invariant mass quadrance `M^2 = E^2 - (px^2 + py^2 + pz^2)` (zero `sqrt` `NaN` explosions).
- **Seat 5 (`DS_CAUSAL_REASONER`):** Pinpoints exact 0-based stream record offsets for tachyonic detector hits, collinear rank-deficient matrix channels (`-32622`), and Gate `-32501` float contamination.
- **Seat 6 (`DS_PROVENANCE_NOTARY`):** Emits a 32-hex `amb128:` rolling cryptographic commitment proving the computation over raw bytes without storing the raw dataset.

## 2. The `NaN`-Elimination Translation Table
| Legacy Brittle Float Pattern | Failure Mode | Affine.Earth Zero-Float Replacement |
|---|---|---|
| `math.sqrt(E*E - p*p)` / `math.acos(dot)` | 1-ULP overshoot produces `sqrt(-1e-16) == NaN` | `M^2 = E^2 - \|p\|^2` integer Minkowski quadrance & Wildberger spread |
| `df.dropna()` after `x / y` | Drops boundary events & biases tail statistics | Homogeneous projective pole `(x : 0)` counted cleanly in `projectivePolesCaptured` |
| Welford / naive `sum(x^2) - sum(x)^2/N` | Catastrophic cancellation yields negative variance | Exact `Int128`/`UInt128` single-pass moments & irreducible `BigRat` mean |
| `np.linalg.solve(X.T @ X, X.T @ y)` | Silent ill-conditioned float garbage | `m8_ds_matrix_solve_and_reason` exact Bareiss/Cramer `Int128` det + `-32622` rank blame |

## 3. Quick-Start Across Workflows
- **HTTP Chunked Zero-Persist Stream (`:8081`):**
  `curl -X POST --data-binary @cern_25ns.bin "http://127.0.0.1:8081/v1/ds/stream/ingest?encoding=cern_4vec"`
- **Python (`AffineStreamSession` & CLI pipe):**
  `cat cern_25ns.bin | affine-earth ds stream --encoding cern-4vec`
- **Node/JS/Wasm Direct 1M-Event Fold:**
  `import { foldStreamViaWasm } from "@affine-earth/courts/ds";`
- **Excel `@streaming` Custom Function:**
  `=AFFINE.DS_STREAM("wss://affine.earth/v1/ds/feed/treasury")`
- **PostgreSQL In-Database Bytea Fold:**
  `SELECT affine_ds_fold_bytea(raw_payload_bytea, 2) FROM detector_chunks;`
