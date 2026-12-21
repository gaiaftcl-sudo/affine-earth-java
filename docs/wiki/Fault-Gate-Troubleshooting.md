# Fault Gate Troubleshooting (affine-earth-java)

Use `affine wiki gate <code>` (for example `affine wiki gate -32501`) to print an instant local coaching card.

| Gate Code | Symbol | Root Cause | Actionable Fix |
|---|---|---|---|
| `-32501` | `IEEE754_FLOAT_CONTAMINATION` | Host float, scientific notation, `NaN`/`Infinity`, or FP opcode | Replace with exact `BigRat("num/den")` or `BigInt` and run `affine wiki verify-release` |
| `-32520` | `LLM_VIRUS_CONTAMINATION_DETECTED` | External or on-device float LLM invocation blocked | Route strictly in-process through `M8WeightArena` + Study 51 synthesizer |
| `-32530` | `WASM_SHA256_LOCK_MISMATCH` | `affine-courts.m8wasm` SHA-256 mismatch | Re-sync to verified SHA-256 `ca810c32314bab96ab3e1567a95740bfb04d071809a1fdf22c24b886e9e8e472` |
| `-32540` | `CONSERVATION_RESIDUAL_NONZERO` | Integer conservation check residual != 0 | Use exact Split-Sweep allocation ([Canonical Golden Test Vectors](Canonical-Golden-Test-Vectors)) |
| `-32586` | `ZERO_DENOMINATOR_BIGRAT` | Denominator 0 in finite `BigRat` | Validate denominator != 0 or capture projective pole `(p:0)` |
| `-32587` | `OVERFLOW_OR_SATURATION_BREACH` | Fixed-width integer overflow | Widen to 256-bit `BigRat` or saturating `VQbit` quadrance |
| `-32609` | `INSECURE_VAULT_PERMISSIONS` | Credentials vault POSIX mode != `0600` | Run `chmod 0600 ~/.config/affine-earth/credentials.json` |
| `-32625` | `VQZ_AMB128_TAMPER_DETECTED` | 1-bit tamper or corrupted VQZ1/VQZ2 frame | Discard tampered packet and re-fetch original sealed envelope |
| `-32631` | `VQZ2_SIGNER_APPROVAL_REQUIRED` | Recipient unzip/hydrate before signer live approval | Signer runs `git affine queue-approve <envelope_id>` |
| `-32632` | `VQZ2_GLOBAL_KILL_SWITCH_REVOKED` | Signer triggered global kill-switch | Permanently revoked; seal a new VQZ2 envelope |
| `-32634` | `VQZ2_ONE_TIME_CAPSULE_REPLAY_OR_EXPIRED` | Consumed `--once` capsule replay or expired TTL | Submit a fresh unlock request to signer queue |
| `-32635` | `GIT_INDEX_UNENCRYPTED_SECRET_LEAK` | `filter=affine-vqz2` git blob missing `VQZ2` magic | Run `git affine init --signed '<pattern>' && git add --renormalize .` |
| `-32636` | `GIT_AFFINE_STUB_OVERWRITE_BLOCKED` | Clean filter refused to overwrite sealed VQZ2 object with locked stub | Keep locked stub or hydrate via `git affine hydrate` |
| `-32637` | `GIT_PKT_LINE_FLUSH_PROTOCOL_FAULT` | Malformed long-running filter pkt-line / missing `0000` flush | Upgrade `git-affine` and run `git affine init` |
| `-32638` | `DATA_SCIENCE_PERSISTENCE_VIOLATION` | Disk write detected in zero-persist streaming court | Stream via `foldRawStreamViaWasm` with 0 disk writes |
| `-32642` | `WIKI_INTERNAL_LINK_MD_EXTENSION_FORBIDDEN` | GitHub Gollum internal link ended in `.md` | Strip `.md` from internal wiki links: `[Page](Home)` |
| `-32643` | `WIKI_FILENAME_SPACES_FORBIDDEN` | Wiki filename contains ASCII spaces | Rename to Pascal-Hyphen format |
| `-32644` | `WIKI_MISSING_CONTROL_OR_SIDEBAR_PAGE` | Missing `Home.md`/`_Sidebar.md`/`_Footer.md`/`.order` or broken link | Restore missing page or update `_Sidebar` |
| `-32645` | `INCOMPLETE_RELEASE_GATE_MASK` | `gatePassMask != 0x7F` (< 7/7 gates) | Satisfy all 7 gates `G1..G7` via `affine wiki verify-release` |
| `-32646` | `INVALID_WASM_SHA256_HEX` | SHA-256 lock string is not 64 lowercase hex chars | Supply canonical 64-lowercase-hex SHA-256 |

See also: [Five-Minute Quickstart](Five-Minute-Quickstart) · [Release Validation Test Suite](Release-Validation-Test-Suite)
