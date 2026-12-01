# Historical CORE inventory — STF-00-A2-A

Accepted source commit `1b24962041c21fcab0d5b5693420b932d039d893`; 66 tracked legacy paths. Read-only source inspection; no dependency resolution, build or application execution. Hashes below bind inspected inputs, not license clearance.

## Direct Maven declarations

`legacy/pom.xml` SHA256 `a3b2a5d13f13dc783e87d4f83696cd33185fca174a91b81754b7168112371a76`. Java 8 source/target; no locked transitive graph, jSerialComm version range, Maven plugin versions incomplete. Archived `arduino.jar` not executed; no reproducible historical build established.

| Group | Artifact | Declared version |
|---|---|---|
| commons-io | commons-io | 2.5 |
| com.google.code.gson | gson | 2.8.5 |
| com.fazecast | jSerialComm | [2.0.0,3.0.0) |
| org.apache.httpcomponents | httpclient | 4.5.8 |
| org.drools | drools-core | 7.20.0.Final |
| org.drools | drools-compiler | 7.20.0.Final |
| org.kie | kie-api | 7.20.0.Final |
| org.kie | kie-internal | 7.20.0.Final |
| org.slf4j | slf4j-api | 1.7.25 |
| org.slf4j | slf4j-log4j12 | 1.7.25 |
| org.json | json | 20180813 |

## Rule resources

Stateful KIE, pseudo clock, stream mode, equality; legacy logger target is not to be accessed. Actual flow uses mock REST sampling, not real Java 4BCP gateway; actuation incomplete. Rule lifecycle and completeness checks pending.
- `legacy/lib/arduino.jar` — `1cf9b04a21e4139b10b24ab71845fbbc87e0fb28eb5d7d8defbc22ca8c0d463b`
- `legacy/resources/META-INF/kmodule.xml` — `1dc093b44c77dc5ff079a022c84fdec6823c10e6540808e1a7be0721bc19956a`
- `legacy/resources/resources/rules/boards/arduino_climatizaion_boards/actuation.drl` — `7bda4a035f144d91e509a49aebb0f21f1cdcd6445a5607208b452825b170fbc6`
- `legacy/resources/resources/rules/boards/arduino_climatizaion_boards/climatization.drl` — `151ce72ba2cb83af5905db6849c609072ce21c9a0d8ddf7916fd6cfffb986aa3`
- `legacy/resources/resources/rules/boards/test_leo/regra1.drl` — `1fdf792f68f4152562921df508adda8ba748c45a29c6f20c547fd74a29bd349b`
- `legacy/resources/resources/rules/handlers/event_handler.drl` — `12483d220467987d5f9d8c84710ee884039b1026b47b53f11656690b980a1191`

Developer GitHub warning: 9 vulnerabilities, including 1 critical. Detailed advisory IDs not supplied; verify offline manifests and later separately authorized advisory inventory; no blind legacy upgrade.
