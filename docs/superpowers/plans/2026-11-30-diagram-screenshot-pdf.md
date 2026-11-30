# Diagram & Screenshot PDF Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Insert the 9 existing Mermaid diagrams and selected application screenshots into `01_Laporan_Project.pdf` so the report satisfies the UAS diagram and tampilan-aplikasi requirements.

**Architecture:** Extract Mermaid blocks from `OOA_OOD_Rancangan.md`, render them to PNG with temporary `mermaid-cli`, then patch the ReportLab generator with a `figure()` helper that scales every image to the A4 frame and adds numbered captions. Existing screenshots from `bukti-pengujian/` are embedded in a new BAB IV subsection.

**Tech Stack:** Python 3, pypdf (verification only), ReportLab, Node `npx @mermaid-js/mermaid-cli` (temporary, no project dependency), Git.

**Spec:** `docs/superpowers/specs/2026-11-30-diagram-screenshot-pdf-design.md`

## Global Constraints

- A4, margins 2.5 cm; image max width 16 cm, max height 9 cm.
- No new dependency in `pom.xml` or any project `package.json`.
- Do not change theme D08, group identity, app source, PPTX, or `03_Link_Video.txt`.
- Output paths: `C:\Users\Boy\Downloads\Uas PBO\01_Laporan_Project.pdf` and `C:\Users\Boy\Downloads\01_Laporan_Project.pdf`.
- Archive name unchanged: `UASPBO_KelasG_TemaD08_257006111221_257006111204_257006111194.rar`.

## Review Focus

- Mermaid CLI unavailable or syntax error → Task 1 Step 4 must show 9 non-empty PNGs.
- Oversized image causes `LayoutError` → Task 2 Step 3 scales by both width and height; Step 4 must exit 0.
- Missing caption text → Task 3 Step 1 must find `Gambar 2.1`, `Gambar 3.1`, `Gambar 4.1`.
- Wrong screenshot path → Task 2 Step 2 must verify all referenced files exist before build.
- Wrong PDF copy updated → Task 3 Step 2 must compare hashes of both PDF paths.

---

### Task 1: Render 9 Mermaid diagrams to PNG

**Files:**
- Create: `AppData/Local/Temp/opencode/extract_mermaid.py`
- Create: `AppData/Local/Temp/opencode/render_mermaid.ps1`
- Create: `AppData/Local/Temp/opencode/diagrams/*.png`

**Interfaces:**
- Consumes: `C:\Users\Boy\Downloads\Uas PBO\OOA_OOD_Rancangan.md`
- Produces: 9 PNG files named `01-use-case.png` … `09-erd.png` in `diagrams/`, in source order.

- [x] **Step 1: Write extractor**

`extract_mermaid.py` reads the markdown, finds every ```mermaid ... ``` block, writes each block to `diagrams/<NN>-<slug>.mmd` with a hardcoded slug list: `use-case`, `conceptual-class`, `design-class`, `sd-01`, `sd-02`, `sd-03`, `ad-01`, `ad-02`, `erd`.

- [x] **Step 2: Run extractor and assert count**

Run: `python extract_mermaid.py`
Expected: stdout contains `blocks=9`; directory contains 9 `.mmd` files.

- [x] **Step 3: Write render script**

`render_mermaid.ps1` loops over `diagrams/*.mmd` and runs `npx --yes @mermaid-js/mermaid-cli -i <file>.mmd -o <file>.png -b white -s 2` for each. If `npx` fails, stop with non-zero exit; do not silently skip.

- [x] **Step 4: Run renderer and verify**

Run: `powershell -File render_mermaid.ps1`
Expected: 9 PNG files exist, each larger than 10 KB.

### Task 2: Patch PDF generator with figures and screenshots

**Files:**
- Modify: `AppData/Local/Temp/opencode/gen_laporan_template.py`
- Read: `AppData/Local/Temp/opencode/diagrams/*.png`
- Read: `C:\Users\Boy\Downloads\Uas PBO\bukti-pengujian\*.png`

**Interfaces:**
- Consumes: diagram PNG paths from Task 1 and screenshot filenames: `TC-03-login-valid.png`, `dashboard-member-modern.png`, `dashboard-admin-modern.png`, `TC-05-lost-report-form.png`, `TC-08-matching-lost-detail.png`, `TC-09-claim-form.png`, `TC-11-admin-claims.png`.
- Produces: regenerated `01_Laporan_Project.pdf` containing `figure()` flowables and captions.

- [x] **Step 1: Add `figure()` helper**

Define `figure(path, caption)` in the generator: compute `scale = min(16*cm/w, 9*cm/h)`, append `Image(path, width=w*scale, height=h*scale)` with `hAlign='CENTER'`, then append a `Caption` paragraph. It must raise `FileNotFoundError` if `path` does not exist.

- [x] **Step 2: Verify screenshot files exist**

Run a script that checks the 7 screenshot paths above.
Expected: all `True`; abort before build if any `False`.

- [x] **Step 3: Insert figures**

Add in BAB II: `Gambar 2.1` after `2.6 Use Case Diagram`, `Gambar 2.2` after `2.8`. Add in BAB III: `Gambar 3.1` after `3.1`, `Gambar 3.2`–`3.4` after `3.3`, `Gambar 3.5`–`3.6` after `3.4`, `Gambar 3.7` after `3.6`. Rename current `4.5 Kendala Implementasi` to `4.6`, and add new `4.5 Tampilan Aplikasi` containing `Gambar 4.1`–`4.7`.

- [x] **Step 4: Build PDF**

Run: `python gen_laporan_template.py`
Expected: exit 0, no `LayoutError`, stdout ends with the output path.

### Task 3: Verify, copy, rebuild archive, commit

**Files:**
- Modify: `C:\Users\Boy\Downloads\01_Laporan_Project.pdf`
- Modify: `C:\Users\Boy\Downloads\Uas PBO\UASPBO_KelasG_TemaD08_257006111221_257006111204_257006111194.rar`
- Commit: spec, plan, PDF, archive.

**Interfaces:**
- Consumes: PDF from Task 2, `pack.py`, verification script.
- Produces: committed UAS report with diagrams and screenshots.

- [x] **Step 1: Verify PDF content**

Run: `python verify_uas.py`
Expected: `pdf.total_images >= 17` (1 logo + 9 diagrams + 7 screenshots), `headings` all true, and text contains `Gambar 2.1`, `Gambar 3.1`, `Gambar 4.1`.

- [x] **Step 2: Copy and compare**

Run: `Copy-Item <repo PDF> <Downloads PDF> -Force`, then compare SHA256 of both paths.
Expected: hashes identical.

- [x] **Step 3: Rebuild archive and commit**

Run: `python pack.py`, then `git add <spec> <plan> 01_Laporan_Project.pdf <rar>` and commit with message `docs: embed diagrams and screenshots in UAS report`.
Expected: commit succeeds; archive contains 3 required files.

## Self-Review

Spec coverage: all 9 diagrams, screenshot subsection, scaling constraint, no-dependency constraint, output copies, and archive rebuild are mapped to tasks. Uncovered items intentionally deferred: real RAR format and video link, per spec Non-goals.
