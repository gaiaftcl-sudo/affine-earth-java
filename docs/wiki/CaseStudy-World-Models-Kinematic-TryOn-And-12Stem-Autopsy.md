# Case Study: World Models, Kinematic Try-On and 12-Stem Autopsy (affine-earth-java)

> Reproducible 3,600-frame (`60s @ 60 Hz`) audit (`M8CleanRoomShowcaseAndWorldModelAutopsyCourt` + `M8LoxiEditLocusIsolationCourt`) exposing float/splat/latent drift against conserved `M8 = S4 x C4` closure.

| Autopsy Test (3,600 Frames) | Float / Splat / Latent Failure | Affine `M8 = S4 x C4` Exact Closure |
|---|---|---|
| **360-Deg Camera Closure** | Unmeasured Gaussian splats invent conflicting rear walls across runs | Exact `C^4` quarter-turn rotor returns with **`0 um`** closure error |
| **60s Off-Frustum Permanence** | Pixel-diffusion latents forget off-camera counts & decay 30s->60s | Integer `SE(3, Q)` momentum & object counts conserved with **`0`** residual |
| **1-Micron Grazing Contact** | Smooth `L2` float JEPA embeddings blur discontinuous impulse onset | Exact integer sign `R^2 - d^2 > 0` resolves hit vs. miss at **`1 um`** |
| **Loxi-Class Locus Isolation** | Float VAE re-encoding leaks background noise across unmasked pixels | Integer `LocusID` stencil proves **`complementCollateralDriftBytes == 0`** |
| **Prompt-Free Kinematic Try-On** | Float video VTON melts occluded seams and fabric area | Conserved rest-edge quadrance `Q_ij` holds isometric cloth topology at `60 fps` |

See also: [PoCoRA GVRM Skeletal Splats and JiT-World Spaces](PoCoRA-GVRM-Skeletal-Splats-And-JiT-World-Spaces) · [Y2K Float-Shear Remediation Playbook](Y2K-Float-Shear-Remediation-Playbook)
