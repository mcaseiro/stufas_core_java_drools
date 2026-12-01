---
protocol: CC-KEP
protocol_version: 0.1.0
document_id: STUFAS-CORE-REPOSITORY_REQUIREMENTS
category: requirements
context_label: stufas
subject: REPOSITORY_REQUIREMENTS
revision: 1
status: draft
created_at: "2026-11-30T23:36:19-03:00"
source: "author observations and archived source review; initial import precommit"
relations: [STUFAS-INTEGRATION-THREE-REPOSITORY-CONTRACT]
---

# Core developer guide — historical Java and modern supervisor

Historical Maven Java 8 + Drools/KIE 7.20.0.Final, source `legacy/src/`, `legacy/resources/`, `legacy/pom.xml`. The archived `assembly.sh`, serial examples and compiled classes are historical only; never execute/connect before reviewed isolated build. Pin and audit dependency ranges; Maven build/test in disposable legacy copy at STF-00-A after compatibility analysis. Do not start Main on real networks. Historical Main -> ExpertSystemHandler + ModulesHandler -> REST mock -> VgerSamplingPack -> StufaSamplingStream -> ClimatizationEventStack -> StufaClimatizationStream -> actuation.drl diagnostic rule. Preserve ETL versus domain rules, correct completeness check against all required modules/devices/types, quality/time coherence, bounded fact/session lifecycle, explicit pseudo-clock vs real clock and deterministic replay. Raw network commands not currently integrated. Preserve Java long representation for unsigned 32-bit IDs with explicit bounds. Local device safety remains AVR authority; Core does not send arbitrary GPIO/memory commands. Implement action intent, correlation, durable result reconciliation and offline recovery with module journal state. Crop rules must be versioned and reviewed; historical thresholds are experimental. Web integration and new versions pending acceptance. No actual Java compile or rules run claimed.


All application implementations prohibited at STF-00-I; docs, original archive and local Codex infrastructure only.
