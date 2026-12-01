# Core developer guide — historical Java and modern supervisor

Historical Maven Java 8 + Drools/KIE 7.20.0.Final, source `legacy/src/`, `legacy/resources/`, `legacy/pom.xml`. The archived `assembly.sh`, serial examples and compiled classes are historical only; never execute/connect before reviewed isolated build. Pin and audit dependency ranges; Maven build/test in disposable legacy copy at STF-00-A after compatibility analysis. Do not start Main on real networks. Historical Main -> ExpertSystemHandler + ModulesHandler -> REST mock -> VgerSamplingPack -> StufaSamplingStream -> ClimatizationEventStack -> StufaClimatizationStream -> actuation.drl diagnostic rule. Preserve ETL versus domain rules, correct completeness check against all required modules/devices/types, quality/time coherence, bounded fact/session lifecycle, explicit pseudo-clock vs real clock and deterministic replay. Raw network commands not currently integrated. Preserve Java long representation for unsigned 32-bit IDs with explicit bounds. Local device safety remains AVR authority; Core does not send arbitrary GPIO/memory commands. Implement action intent, correlation, durable result reconciliation and offline recovery with module journal state. Crop rules must be versioned and reviewed; historical thresholds are experimental. Web integration and new versions pending acceptance. No actual Java compile or rules run claimed.

## 01/12/2026 — STF-00-A1

Initial import publication independently verified at `a03755f57357d02b1f3fbcefe540549f047888a4`. This overlay updates only project knowledge and documentation; no Java/PHP/runtime/schema implementation. Read [roadmap](roadmap.md), [database authority](integration/database-authority.md), [IHM](integration/web-ihm-design.md) and [compatibility](integration/compatibility-20261201.md). Old legacy guidance remains archival; no historical execution.

## H01
See [H01 validation](validation/stf-00-a1-h01.md) and updated [serial bench](integration/serial-bench-v0.md), [database authority](integration/database-authority.md) and [roadmap](roadmap.md). Earlier pending-hardware status is historical.

## A2-A evidence collection
Read docs/validation/stf-00-a2-a.md and local historical inventory. AVR: run `make avr-resource-report` at AVR root; two builds without USB, evidence ZIP under runtime/avr-resource. Review reference match and provide ZIP to Web. Core/Web: no legacy application execution. Follow synchronized acceptance and publication gates.

## A2-B compiled evidence review
Read [validation](validation/stf-00-a2-b.md), revision 5 integration and roadmap. Knowledge only; no legacy application execution. Runtime watermark and historical reproduction gaps retained.

## STF-01-A
Run `make protocol-check` at repository root. AVR requires g++ with ASan/UBSan; Core requires javac/java; Web requires 64-bit PHP CLI. All offline, no device, database or dependency downloads. See protocol/4bcp/README.md and docs/validation/stf-01-a.md.

## STF-01-B
Run `make protocol-check` then `make protocol-compatibility` in each repository. No device, service, dependency download or SQL. See docs/validation/stf-01-b.md.

## STF-02-A
Read `docs/validation/stf-02-a.md` and integration revision 8; older continuation gates are historical. Use `make protected-check`; AVR additionally `make avr-protected-core` (objects only).

## STF-02-B1
Read `docs/validation/stf-02-b1.md` and integration revision 9. Use `make scheduled-check`; AVR additionally `make avr-scheduled-evidence` (fresh target build, no upload). Log-first doctrine applies. Older NEXT sections historical.

## STF-02-B2A
Read `docs/validation/stf-02-b2a.md` and integration revision 10. Run `make watermark-check`; AVR replay exact B1 evidence and compile fresh diagnostic image, no upload. Log-first doctrine applies.

## STF-02-B2B
Run `make qualification-check` offline. AVR only: `make avr-b2b-review DIAGNOSTIC=... SCHEDULED=...`; use separate explicit bare-board bench per validation and reviewed external helper. Do not stage before independent physical evidence review.

## STF-03-A
B2B physical and publication gates closed. Read revision 14 and docs/validation/stf-03-a.md. Run `make transport-check`; no firmware/network/DB changes. Use reviewed helper through generate-evidence (two logical ZIPs, multipart <40MB).
