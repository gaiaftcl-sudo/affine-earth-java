# Canonical Golden Test Vectors (affine-earth-java)

All 11 Affine.Earth platforms MUST produce bit-identical outputs and fault codes across these 12 cross-language golden vectors (`G1..G7`):

| Vector | Gate | Description | Input Expression | Expected Output | Fault Code | AMB-128 Digest |
|---|---|---|---|---|---|---|
| `GV-01` | `G1` | Wasm SHA-256 Lock & Zero FP Opcodes Disassembly | `wasm-objdump -d affine-courts.m8wasm | grep -Ec '(f32\.|f64\.)'` | `WASM_FLOAT_OPCODES=0` | `0` | `amb128:1de5eedcce812c2e3ddc0211ca4e2c4d` |
| `GV-02` | `G2` | 256-Bit BigRat Catastrophic Cancellation Elimination | `(10^16 + 1) - 10^16` | `1/1` | `0` | `amb128:c8e16f6db67c22688d93dbcd89f53a50` |
| `GV-03` | `G2` | 256-Bit BigRat Exact Sums & Cross-Multiplication Ordering | `add(1/3,1/6);add(1/10,2/10);cmp(1/3,1/2)` | `1/2;3/10;LT` | `0` | `amb128:61105b124c3bf85b88701829a635cb43` |
| `GV-04` | `G3` | Negative Gate -32501 Scientific-Notation Float Trap | `BigRat("1.5e-7")` | `FAULT:-32501` | `-32501` | `amb128:3e09de95c6b60f94fe6f8e7dd9c0c165` |
| `GV-05` | `G3` | Negative Gate -32501 Non-Finite NaN and Infinity Trap | `BigRat("NaN") | BigRat("Infinity")` | `FAULT:-32501` | `-32501` | `amb128:6e91bc1a292d7df775264a349450a85c` |
| `GV-06` | `G4` | 32-Byte VQbit Quadrance & 4x Int64.min Saturating Bound | `VQbit(3,4,0,0).quadrance(); VQbit(Int64.min,Int64.min,Int64.min,Int64.min)` | `Q=25;SATURATING_SAFE` | `0` | `amb128:61fd4c3d05c9800ae1bd7b4ffa739c61` |
| `GV-07` | `G4` | Split-Sweep Exact Conservation Residual == 0 | `affine_split_sweep(1000000, 3)` | `333334+333333+333333=1000000;RESIDUAL=0` | `0` | `amb128:21387766daa0c5122aeaa8a5d199a3cd` |
| `GV-08` | `G5` | Large-Matrix CRT 2x2 Gram Exact Solve & Singular IIS Causal Blame | `solve2x2Gram(4,1,3,9,8); solve2x2Gram(2,4,8,1,2)` | `DET=11;X0=19/11;X1=23/11;SINGULAR=-32622` | `0` | `amb128:bf6f2753b576bf9492a6ee5bb5ff38cd` |
| `GV-09` | `G5` | Zero-Byte-Persisted CERN 4-Vector Streaming (E^2 - |p|^2) | `cern4Vec(100,60,0,0) & cern4Vec(50,100,0,0) -> O(1) RAM ring` | `M2=6400;ANOMALY=-7500;PERSISTED_BYTES=0` | `0` | `amb128:f0c1975a90c24da927604b9f9d53f799` |
| `GV-10` | `G6` | VQZ1/VQZ2 Bijective Lossless Round-Trip & 1-Bit Tamper Gate -32625 | `vQbitUnzip(vQbitZip(raw)) == raw; flipLastBit -> FAULT` | `SHA256_EXACT;TAMPER=-32625` | `-32625` | `amb128:fa73ab758632e95bc8177c6a3c704caa` |
| `GV-11` | `G6` | git-affine Stub Overwrite Guard (-32636) & Pkt-Line Flush (-32637) | `git-affine filter-clean(AFFINE-VQZ2-LOCKED-STUB-V1); malformed pkt-line` | `STUB_GUARD=-32636;PKT_FLUSH=-32637` | `-32636` | `amb128:cca79696b0e90569a941146f1197463f` |
| `GV-12` | `G7` | Isolated 0600 Vault Permission Gate (-32609 on World-Readable 0644) | `stat(~/.config/affine-earth/credentials.json) == 0600; 0644 -> FAULT` | `MODE=0600;WORLD_READABLE=-32609` | `-32609` | `amb128:6eaa164c62483652e78f7d189103136c` |

Run the executable verifier: `affine wiki verify-release --platform affine-earth-java`.
Return to [Home](Home) or [Release Validation Test Suite](Release-Validation-Test-Suite).
