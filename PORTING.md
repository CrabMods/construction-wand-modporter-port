# Porting Record (`26.1.2`)

Construction Wand candidate `26.1.2-2.12-modporter.1` was generated with ModPorter `0.5.0` along the `neoforge@1.21.1 -> neoforge@26.1.2` route and validated as its exact packaged JAR (`constructionwand-26.1.2-2.12.jar`).

## Provenance

| Field | Recorded Value |
| --- | --- |
| Upstream repository | https://github.com/Theta-Dev/ConstructionWand.git |
| Upstream commit | `bc64f11a7d799e921995821878a031bcfde4e22a` |
| Upstream license | MIT; original copyright preserved in `LICENSE` |
| Generator | [ModPorter v0.5.0 Developer Preview](https://github.com/CrabMods/modporter/releases/tag/v0.5.0) |
| Generator source commit | `e21c7233c1e607dc48a1f534fae3248b3d86113e` |
| Producer JAR | `modporter-0.5.0-all.jar` (`sha256: 0e032289249f1246c31a2c723b74ed24b136bf23559c771280d79bbade16ea94`) |
| Candidate JAR | `constructionwand-26.1.2-2.12.jar` (`357,372` bytes) |
| Candidate JAR SHA-256 | `f37c5a8af20d13563ccd61f43785200956d5abff3858564580036f39b008c650` |
| Acceptance receipt SHA-256 | `e93752143b79a3bbc4e217092e811fb8a7225925826110189f380e7e2c42b98b` |
| Route & stack | `neoforge@1.21.1 -> neoforge@26.1.2` (`NeoForge 26.1.2.126`, Java `25`, Gradle `9.2.1`, ModDevGradle `2.0.148`) |

## Recorded Validation (`cw-fe21c723`)

| Lane | Process Starts | World Loads | Scenarios | Unknown Log Findings | Run Receipt SHA-256 |
| --- | --- | --- | --- | --- | --- |
| `server` | 1 | 1 | 2 | 0 | `c7668849d38f684c98458dc9ca9de6f9f1922c4bebc08003c303422d4fefd095` |
| `gametest` | 1 | 1 | 2 | 0 | `7d6d6b51ba8511c6b607f4aa682b19461a46ddf5617fbe229d7e73616c6dd415` |
| `client` | 1 | 1 | 4 | 0 | `635ce8ffdff6132a886e3a403dedeabd1704218e35961f77e8a9f5eebd4a0e01` |

- `upstreamJavaFilesUnchanged`: `61`, `compiledClassEntries`: `134`, `packagedResourceEntries`: `54`, `generatedJsonCount`: `33` (`datagen-log-audit` allowed conditions: `0`).
- Sequential two-hop migration (`forge@1.20.1 -> neoforge@1.21.1 -> neoforge@26.1.2`) also passed (`chain-cw-e21c723`, receipt `sha256: d2207de5be29f65872d3254357b8b0be96a97cfbcc6fc6fc61cdb2acbbebaed2`).

## Reproduce Generation

1. Ensure JDK 21 (`MODPORTER_JAVA_21_HOME`) and JDK 25 are installed.
2. Check out the [`1.21.1`](https://github.com/CrabMods/construction-wand-modporter-port/tree/1.21.1) baseline (or generate `1.21.1` from upstream `bc64f11a7d799e921995821878a031bcfde4e22a` via `--from forge@1.20.1 --to neoforge@1.21.1`).
3. Run ModPorter `0.5.0`:

```sh
java -jar modporter-0.5.0-all.jar port \
  --src ./constructionwand-1.21.1 \
  --out ./constructionwand-26.1.2 \
  --from neoforge@1.21.1 \
  --to neoforge@26.1.2 \
  --experimental \
  --add-tool-credit
```

Repository sanitization removed only the benchmark-runner `clientWorld` run configuration in `build.gradle` and internal `.modporter/` probe caches before publishing this branch.
