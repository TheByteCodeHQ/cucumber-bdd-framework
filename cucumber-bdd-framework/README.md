# Cucumber BDD Framework

[![Maintained by TheByteCodeHQ](https://img.shields.io/badge/maintained%20by-TheByteCodeHQ-6e40c9)](https://github.com/TheByteCodeHQ) [![License: MIT](https://img.shields.io/badge/license-MIT-green)](LICENSE) [![Java](https://img.shields.io/badge/Java-17%2B-orange)](.)

A Cucumber-Java framework built around a deliberate split between a
**generic, reusable step library** and **feature-specific step libraries** —
the difference between a BDD framework you copy-paste into every new
project and one you can actually reuse.

## Why this exists

Most Cucumber starter repos put every step definition in one bucket, which
means every new project starts from a blank step-def file. This framework
separates steps into two layers on purpose:

- **`stepdefs/common`** — selector-driven, project-agnostic steps
  (`I click on the element with selector "..."`). These never change between
  projects; copy this package as-is into a new framework.
- **`stepdefs/<feature>`** — business-language steps (`I log in as a
  standard user`) backed by page objects. This is the only layer that grows
  per project.

A new feature file can be written entirely against the generic layer with
zero new Java — see `generic_navigation.feature` — which matters for teams
where BDD scenarios are authored by non-engineers.

## Architecture

```
config.properties ──► ConfigReader
                            │
                            ▼
                          Hooks (@Before/@After)
              creates WebDriver, injects into TestContext
                            │
                            ▼
                       TestContext
        (PicoContainer: one fresh instance per scenario)
                            │
                  ┌─────────┴─────────┐
                  ▼                   ▼
          CommonWebSteps         LoginSteps
        (generic, selector-    (business language,
         driven, reusable)      backed by LoginPage)
                  │                   │
                  └─────────┬─────────┘
                            ▼
                     *.feature files
                            │
                            ▼
                     CucumberRunner
          (JUnit Platform Suite engine, parallel scenarios)
```

**Key design decisions:**

- **PicoContainer dependency injection**, not static state. `TestContext` is
  constructor-injected into `Hooks` and every step-def class Cucumber
  discovers in a scenario's call graph. Cucumber's PicoContainer factory
  creates one fresh object graph per scenario, so parallel scenarios never
  share a `WebDriver` — no `ThreadLocal` needed, the isolation is structural.
- **JUnit Platform Suite engine (`cucumber-junit-platform-engine`)**, not the
  older `cucumber-junit` runner — it's the only way to get
  `cucumber.execution.parallel.*` to parallelize individual *scenarios*
  rather than whole feature files.
- **Two-layer step libraries** (above) — the actual point of this repo.
  Generic steps take CSS selectors as Gherkin parameters; feature steps take
  business terms and translate them into page object calls.
- **Config-driven tag filtering.** `mvn test -Dcucumber.filter.tags="@smoke"`
  runs only tagged scenarios without touching the runner class.

## Project structure

```
src/main/java/com/qautils/context/          ConfigReader
src/test/java/com/qautils/context/          TestContext
src/test/java/com/qautils/hooks/            Hooks
src/test/java/com/qautils/stepdefs/common/  CommonWebSteps (generic library)
src/test/java/com/qautils/stepdefs/login/   LoginSteps (feature-specific)
src/test/java/com/qautils/pages/            LoginPage
src/test/java/com/qautils/runners/          CucumberRunner
src/test/resources/features/                login.feature, generic_navigation.feature
src/test/resources/junit-platform.properties
```

## Getting started

```bash
git clone https://github.com/<you>/cucumber-bdd-framework.git
cd cucumber-bdd-framework
mvn clean test
```

Reports land in `target/cucumber-report/report.html`.

Run only smoke-tagged scenarios:

```bash
mvn clean test -Dcucumber.filter.tags="@smoke"
```

## Sample scenarios

Runs against the public [saucedemo.com](https://www.saucedemo.com) demo site:
- `login.feature` — business-language login scenarios (valid user, three
  invalid-credential variants via `Scenario Outline`)
- `generic_navigation.feature` — a search flow written entirely with the
  generic step library, demonstrating zero-Java feature authoring

## Extending it for your own project

1. Copy `stepdefs/common` unchanged into the new project.
2. Add a page object under `pages/` for your app's screen.
3. Add a new package under `stepdefs/<feature>` with business-language steps
   backed by that page object.
4. Write feature files mixing both layers as needed.

## Requirements

- Java 17+, Maven 3.8+
- Chrome installed locally (WebDriverManager handles the driver binary)

## License

MIT — see [LICENSE](LICENSE).

---

Built and maintained by [**TheByteCodeHQ**](https://github.com/TheByteCodeHQ) — part of the [TheByteCodeHQ QA Engineering Toolkit](https://github.com/TheByteCodeHQ), a collection of reusable QA/SDET frameworks and utilities.
