# Live System Backup and Bare-Metal Recovery (affine-earth-java)

> Deterministic 2-tier **Git State Tree (`VQZ1`/`VQZ2`) + `4 MiB` Content-Addressed CAS (`VQZ2`)** live backup and bare-metal recovery for Debian 13 Linux cells (`hel1`/`nbg1`) and Apple Silicon macOS Data-plane (`Mac16,6`, Apple SSV-safe `Gate -32666`).

## 2-Tier Sovereign Architecture (`M8GitVQZipLiveSystemRecoveryCourt`)
- **Tier-0 Inline Git (`<= 256 KiB`):** Public configs (`/etc/nftables.conf`, systemd units, manifests) commit via `VQZ1`; sensitive `0600` vaults and keys commit via `VQZ2` (**0 plaintext bytes** in `.git/objects`, enforced by `Gate -32609`).
- **Tier-1 Content-Addressed CAS (`> 256 KiB`):** Large databases, Lima VM disks, and worktrees split into deduplicated `4 MiB` `VQZ2` chunks streamed in `O(1)` RAM to local NVMe or Hetzner S3 (`affine-earth-blob-transit`), keeping Git lightweight.
- **Fail-Closed Atomic Live Swap:** Every chunk's `AMB-128` seal is verified before atomic `.tmp -> live` rename + `chmod` + `chflags uchg` / `chattr +i` restoration; 1 flipped bit aborts cleanly at `Gate -32625` without touching the live filesystem.

## Quick Commands
- **Pre-Wave-A Rollback Snapshot:** `scripts/git_affine_sysbackup_recovery.zsh sysbackup --profile linux-cell --source-root /etc --repo /var/lib/affine-vault --cas-dir /var/lib/affine-cas`
- **2-Phase Live Restore:** `scripts/git_affine_sysbackup_recovery.zsh sysrestore --live --repo /var/lib/affine-vault --cas-dir /var/lib/affine-cas --target-root / --approval CHAIRMAN-APPROVE-...`
- **Stolen Node Kill-Switch (`Gate -32632`):** Revoking host locus approval from `@iphone.affy_pa_cobot` or `@mac.affy_cobot` renders all `.vqz2` backup envelopes unrecoverable ciphertext immediately.

See also: [VQZ2 Sovereign Vault and git-affine](VQZ2-Sovereign-Vault-And-Git-Affine) · [Fault Gate Troubleshooting](Fault-Gate-Troubleshooting)
