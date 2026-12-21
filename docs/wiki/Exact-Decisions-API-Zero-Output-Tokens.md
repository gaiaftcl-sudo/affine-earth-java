# Exact Decisions API Zero Output Tokens (affine-earth-java)

> Wire-compatible drop-in replacement for floating-point Decisions APIs (`M8ExactDecisionsAPICourt`, `/v1/decisions`, `/v1/decisions/batch`, `/v1beta/models/affine-decision-2-s4:decide`, `FLOAT_OPCODES == 0`).

- **1..4,096 Parallel Heterogeneous Questions (`0` Output Tokens):** Evaluates `noul` (Yes/No), `choice` (`2..255` options), and `score` (`2..255` ordered rubric levels with exact rational expected score & spread-aware confidence) against one shared multimodal context (Text/JSON, multi-PDF stream, RGBA8 visual anomaly features, and direct `48 kHz Int16` vocal stress without separate STT).
- **Exact Probability Simplex Conservation:** `Split-Sweep` guarantees `sum(perOptionProbBps) == 10,000` (`simplexConservationResidualBps == 0`, zero float softmax drift) paired with deterministic causal `witnessTokenOrModalityTag` + `AMB-128` batch receipts.
- **Unbounded Zero-Persist Batch Streaming:** Couples to `DATA_SCIENCE_MOE_V1` (`persistedBytesOnDisk == 0`), eliminating the `262,144`-token hard cap and missing Batch API limitation while running locally inside lazy RISC cartridge `affine-world-studio.m8wasm`.

See also: [Zero-Persist Data Science Streaming](Zero-Persist-Data-Science-Streaming) · [Release Validation Test Suite](Release-Validation-Test-Suite)
