# Study 135: OpenAI Arithmetic Tensor Geometry (ATG) vs Affine.Earth UUM-8D (affine-earth-java)

> **Priority Anchor:** January 27, 2026 US Non-Provisional Utility Patent Filing Priority Date (**319 days / ~10.5 months prior** to OpenAI's December 11–14, 2026 `github.com/openai/math` preprints) · `FLOAT_OPCODES == 0` · Core `.m8wasm` `168,987 B` (`32/32` exports, `ca810c32314bab96ab3e1567a95740bfb04d071809a1fdf22c24b886e9e8e472`) · 10 SDKs · 4 SQL Engines · 11 AArch64 Production Cells.

- **Exact Integer Unit Right-Triangle Proof (`S = {(0,0), (1,0), (0,1)}`):** OpenAI ATG's planar convex-hull half-perimeter yields `w(S) = 1 + 1/sqrt(2) not-in Q` (`2*(p-q)^2 == q^2` has ZERO integer solutions because `v_2(LHS)` is always odd while `v_2(RHS)` is always even). Affine `M8 = S4 x C4` closes identically via exact Wildberger integer Quadrances `Q01 = 1, Q02 = 1, Q12 = 2` (`Q01 + Q02 - Q12 == 0`, `0` `sqrt`, `0` `log2` over `C`, `0` dual approximation error).
- **Runnable Local Verification:** Execute `affine wiki verify-study-135` or `GET /v1/studies/135` or Wasm export `m8_cartridge_study135_atg_quadrance_proof`.
- **IP Hygiene (`Gate -32750`):** Public proof establishes priority date and reproducible disassembly/algebraic closure with zero disclosure of confidential unpublished serial numbers or claim text.

See also: [Home](Home) · [Y2K Float-Shear Remediation Playbook](Y2K-Float-Shear-Remediation-Playbook) · [Release Validation Test Suite](Release-Validation-Test-Suite)
