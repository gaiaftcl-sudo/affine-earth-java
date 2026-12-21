# Zero-Persist Data Science Streaming (affine-earth-java)

## `DATA_SCIENCE_MOE_V1` Guarantees
- **`O(1)` RAM Ring Accumulator:** Streams arbitrary multi-gigabyte raw binary records (`raw_int64`, `cern_4vec`, `arrow_ipc`, `ndjson`) in 64 KB chunks.
- **`0` Persisted Bytes on Disk:** Temporary staging files are forbidden (Gate `-32638`).
- **Projective Pole `(p:0)` `NaN` Immunity:** Zero-denominator divisions are captured as exact projective poles rather than IEEE-754 `NaN` poison.
- **CERN 4-Vector Invariant Mass `M^2 = E^2 - |p|^2`:**
  - Healthy event `(100, 60, 0, 0)` -> `M^2 = 6400`.
  - Calibration/tachyonic anomaly `(50, 100, 0, 0)` -> `M^2 = -7500` isolated at exact record offset with `AMB-128` stream seal.

## HTTP Streaming Endpoint
```bash
curl -X POST "https://affine.earth/v1/ds/stream/ingest?encoding=cern_4vec&session_id=50" \
  --data-binary @cern_events.bin
```

See also: [Large-Matrix CRT and Causal Reasoning](Large-Matrix-CRT-And-Causal-Reasoning) · [Release Validation Test Suite](Release-Validation-Test-Suite)
