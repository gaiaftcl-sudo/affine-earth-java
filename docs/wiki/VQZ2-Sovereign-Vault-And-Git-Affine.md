# VQZ2 Sovereign Vault and git-affine (affine-earth-java)

## `VQZ1` Unsigned Bijective Compression
- Bit-exact SHA-256 round-trip compression backed by `m8_vqbit_zip` / `m8_vqbit_unzip`.
- Any 1-bit tamper in the compressed frame fails with Gate `-32625`.

## `VQZ2` Signer-Controlled Live Sharing Queue
1. **Seal:** Original Signer Locus A seals payload to `VQZ2` magic (`0x56515a32`).
2. **Pre-Approval Block (`-32631`):** Recipient Locus B cannot unzip or hydrate until Signer A approves.
3. **Approve `--once`:** Signer A approves via `git affine queue-approve <envelope_id>`; Recipient B hydrates bit-identical plaintext.
4. **Replay Prevention (`-32634`):** Reusing a consumed `--once` capsule or expired TTL is rejected.
5. **Global Kill-Switch (`-32632`):** Signer A runs `git affine queue-revoke <envelope_id>`, permanently locking future unlocks.

## `git-affine` Clean / Smudge / Textconv Drivers
```bash
git affine init --unsigned "*.csv" --signed "*.secret"
git add -A && git commit -m "Commit VQZ1 and VQZ2 artifacts"
# Guard -32635 checks git index blobs carry VQZ2 magic.
# Guard -32636 blocks overwriting sealed VQZ2 objects with AFFINE-VQZ2-LOCKED-STUB-V1.
# Guard -32637 enforces valid pkt-line framing and 0000 flush.
```

See also: [Fault Gate Troubleshooting](Fault-Gate-Troubleshooting) · [Release Validation Test Suite](Release-Validation-Test-Suite)
