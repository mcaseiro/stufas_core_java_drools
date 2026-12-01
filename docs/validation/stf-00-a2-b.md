# A2-A accepted; A2-B review delivery

01/12/2026: all four uploaded archives independently verified CRC/SHA, three HEAD=origin/main (local refs, no live fetch), clean worktrees, fsck and counts. Developer reports 69/53/53 tests 0.965/0.937/0.930 s, 27 documents/events per repo, native sanitizer and double build PASS. SQLite fixture ResourceWarning nonfatal.

| Module | Accepted HEAD | Files | ZIP SHA256 |
|---|---|---:|---|
| AVR | 89bb62edafd8444bfe25ca5f09c5d2c370fca806 | 910 | d5c162d616e76da51f31767a9141ee26822474391bac6a6fd6c7803a611d9e0d |
| Core | 64c99ba57f24e4966bcdb778f9ea4c47951069a7 | 170 | 6cf75e2d4eafa697100f688e1a8aa0b7301ba5c22bfc23ce65275b2ea23861a9 |
| Web | 297fc8797640846056bc4cfcd5e967ad82474fe1 | 3036 | f3e83291d05790042ec3007b7c2ff5e725ee4e7b292fc3be0b54da4a3aa89726 |

A2-o53ou7qh.zip SHA 48e675c1d4e464e63372abcd8f3b2890eb5faa91049ab6df942663ff142f1957. Two fresh local builds match accepted physical H01 HEX; same ELF, normalized disassembly identical; map paths differ. All nine collected source hashes match A2-A. 3582 flash, 262 static SRAM, release decoder object 1128 text, max .su frame 78. Reviewed decoder foreground 147 B (Reader::id tail jump reuses PC), timer conservative +10 = 157 B, not measured peak or proven global bound. No C++ or wire changes. A2-B offline evidence replay, compiled path review, watermark design; historical build gap explicitly deferred, watermark implementation/physical measurement in STF-02. Developer must accept scoped gaps before STF-01. No production waiver. Legacy GitHub warnings Core 9 (1 critical), Web 63 (5 critical); no exact advisories/clearance. Preserve old sources/locks; no legacy execution, network, DB, real devices. No actual Codex CLI invocation; direct Web review. Missing timing scopes unknown.

# Core compatibility review

Historical Java 8 / Drools 7.20.0.Final / jSerialComm range, no complete locked transitive graph or current advisory IDs; no legacy execution. Nine alerts (1 critical, 4 high, 4 moderate) unresolved, supported pinned dependency set and SBOM/security review at STF-05-APP. STF-01 consumer uses AVR canonical registry; Java long for unsigned uint32 IDs, display uppercase 0xFFFF.... Unknown ID/version rejected; type vs module instance distinct, do not invent v0 module ID. Test explicit CE marker, boolean/map/order/duplicate/trailing rejection, bench duration ms distinct from unresolved historical unit. Actual gateway STF-03, not old mock REST. Normalize measurement quality, units, timestamps, monotonic sequence and coherent sampling rounds; no mock data asserted as real. Desired/observed/confirmed/uncertain and durable ack distinct. Review Drools pseudo-clock advance, fact expiry/retraction, event dedupe, bounded queues and restart. Core owns authenticated gateway/policy/operational SQL; Web no direct AVR command. No Java/SQL changes.

## NEXT
Developer: apply exact A2-B overlays on accepted A2-A bases, verify tests/KB/shared hashes and run make avr-evidence-review EVIDENCE=/absolute/path/A2-o53ou7qh.zip at AVR root. Accept scoped historical-build and watermark gaps, review license/secret publication gate. Conditional on GREEN exact stage, commit/push all three, verify clean HEAD=origin/main/fsck and upload three full Git snapshots. Web verifies and prepares STF-01-A formal registry/grammar/golden vectors; Codex only authorized disposable candidate; Web review/coordinated overlays; developer acceptance/publication. No upload or DB/legacy execution in A2-B.
