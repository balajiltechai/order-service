# order-service

Sample order microservice used to demonstrate **AI-agent-driven CVE remediation**.

> **Baseline (intentional):** ships with four known-vulnerable dependencies so the
> Vulnerability Remediation Agent has real CVEs to fix.

| Dependency | Baseline | CVE |
|------------|----------|-----|
| `log4j-core` | 2.14.1 | **CVE-2021-44228** (Log4Shell) |
| `spring-web` | 5.3.14 | **CVE-2022-22965** (Spring4Shell) |
| `snakeyaml` | 1.30 | **CVE-2022-1471** |
| `jackson-databind` | 2.13.1 | **CVE-2020-36518** |

## Build
```bash
mvn clean verify
```
CI (GitHub Actions) builds and tests every push and pull request on JDK 17.

## The agentic remediation
The **Vulnerability Remediation Agent** clones this repo and raises a pull request that
bumps each vulnerable dependency to a safe, compatible version:

- `log4j` 2.14.1 → 2.17.1
- `spring-web` 5.3.14 → 5.3.39
- `snakeyaml` 1.30 → 2.2
- `jackson-databind` 2.13.1 → 2.15.4

CI then proves the upgrade builds and all tests pass — before a human merges.
